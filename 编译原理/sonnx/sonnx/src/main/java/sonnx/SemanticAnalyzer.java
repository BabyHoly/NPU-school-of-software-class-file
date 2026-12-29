package sonnx;

import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.util.stream.Collectors;

/**
 * Semantic analyzer for S-ONNX
 */
public class SemanticAnalyzer {
    private Map<String, Map<String, Object>> definedSymbols;  // 存储已定义的符号
    private Map<String, List<Position>> usedSymbols;  // 存储符号使用位置
    private List<SemanticError> errors;
    private String[] sourceCode;  // 存储源代码
    private String sourceFile;    // 源文件路径

    /**
     * Creates a new semantic analyzer
     */
    public SemanticAnalyzer() {
        this.definedSymbols = new HashMap<>();
        this.usedSymbols = new HashMap<>();
        this.errors = new ArrayList<>();
        this.sourceCode = null;
        this.sourceFile = null;
    }

    /**
     * Analyzes an AST for semantic errors
     * 
     * @param ast The AST to analyze
     * @param filePath The path of the source file
     * @return A list of semantic errors
     */
    public List<SemanticError> analyze(ASTNode ast, String filePath) {
        this.definedSymbols.clear();
        this.usedSymbols.clear();
        this.errors.clear();
        this.sourceFile = filePath;

        // 读取源代码文件
        if (filePath != null && Files.exists(Paths.get(filePath))) {
            try {
                this.sourceCode = Files.readAllLines(Paths.get(filePath)).toArray(new String[0]);
            } catch (IOException e) {
                this.sourceCode = null;
            }
        }

        // 第一遍：收集所有定义的符号
        collectDefinedSymbols(ast);

        // 第二遍：检查引用和类型匹配
        checkReferences(ast);

        return new ArrayList<>(errors);
    }

    /**
     * 收集所有定义的符号（节点名称、张量名称等）
     */
    private void collectDefinedSymbols(ASTNode node) {
        if (node == null) return;

        switch (node.getNodeType()) {
            case "Node":
                collectNodeDefinition(node);
                break;
            case "ValueInfo":
                collectValueInfoDefinition(node);
                break;
            case "Tensor":
                collectTensorDefinition(node);
                break;
        }

        // 递归处理子节点
        for (ASTNode child : node.getChildren()) {
            collectDefinedSymbols(child);
        }
    }

    /**
     * 收集节点定义
     */
    private void collectNodeDefinition(ASTNode node) {
        String name = getNodeName(node);
        if (name != null && !name.isEmpty()) {
            if (definedSymbols.containsKey(name) && definedSymbols.get(name).get("type").equals("node")) {
                // 获取更精确的位置信息
                Position position = getNameNodePosition(node);
                Position prevPosition = (Position) definedSymbols.get(name).get("position");
                
                addError(SemanticErrorType.NAME_CONFLICT,
                    String.format("Duplicate node name: %s (previously defined at line %d, column %d)",
                        name, prevPosition.getLine(), prevPosition.getColumn()),
                    position);
            } else {
                Map<String, Object> info = new HashMap<>();
                info.put("type", "node");
                info.put("node", node);
                info.put("position", getNameNodePosition(node));
                info.put("outputs", getNodeOutputs(node));
                definedSymbols.put(name, info);
            }

            // 收集输出张量
            List<String> outputs = getNodeOutputs(node);
            for (String output : outputs) {
                if (definedSymbols.containsKey(output) && 
                    definedSymbols.get(output).get("type").equals("tensor") &&
                    definedSymbols.get(output).get("node") != node) {
                    
                    Position position = getOutputArrayPosition(node);
                    Position prevPosition = (Position) definedSymbols.get(output).get("position");
                    
                    addError(SemanticErrorType.NAME_CONFLICT,
                        String.format("Output tensor already produced by another node: %s (previously defined at line %d, column %d)",
                            output, prevPosition.getLine(), prevPosition.getColumn()),
                        position);
                } else {
                    Map<String, Object> info = new HashMap<>();
                    info.put("type", "tensor");
                    info.put("node", node);
                    info.put("position", getOutputArrayPosition(node));
                    info.put("data_type", inferOutputType(node, output));
                    definedSymbols.put(output, info);
                }
            }
        }
    }

    /**
     * 收集ValueInfo定义（输入/输出张量信息）
     */
    private void collectValueInfoDefinition(ASTNode node) {
        String name = getValueInfoName(node);
        if (name != null && !name.isEmpty()) {
            // 检查是否已经由节点定义了这个张量
            if (definedSymbols.containsKey(name)) {
                // 如果已经被定义为张量，并且不是由ValueInfo定义的，则不报错
                if (definedSymbols.get(name).get("type").equals("tensor") && 
                    ((ASTNode)definedSymbols.get(name).get("node")).getNodeType() != "ValueInfo") {
                    // 这是正常的情况，不需要报错
                    return;
                }
                
                Position position = getNameNodePosition(node);
                Position prevPosition = (Position) definedSymbols.get(name).get("position");
                
                addError(SemanticErrorType.NAME_CONFLICT,
                    String.format("Duplicate tensor name: %s (previously defined at line %d, column %d)",
                        name, prevPosition.getLine(), prevPosition.getColumn()),
                    position);
            } else {
                Map<String, Object> info = new HashMap<>();
                info.put("type", "tensor");
                info.put("node", node);
                info.put("position", getNameNodePosition(node));
                info.put("data_type", getValueInfoType(node));
                definedSymbols.put(name, info);
            }
        }
    }

    /**
     * 收集Tensor定义（初始化器）
     */
    private void collectTensorDefinition(ASTNode node) {
        String name = getTensorName(node);
        if (name != null && !name.isEmpty()) {
            if (definedSymbols.containsKey(name)) {
                Position position = getNameNodePosition(node);
                Position prevPosition = (Position) definedSymbols.get(name).get("position");
                
                addError(SemanticErrorType.NAME_CONFLICT,
                    String.format("Duplicate tensor name: %s (previously defined at line %d, column %d)",
                        name, prevPosition.getLine(), prevPosition.getColumn()),
                    position);
            } else {
                Map<String, Object> info = new HashMap<>();
                info.put("type", "initializer");
                info.put("node", node);
                info.put("position", getNameNodePosition(node));
                info.put("data_type", getTensorDataType(node));
                definedSymbols.put(name, info);
            }
        }
    }

    /**
     * 检查引用和类型匹配
     */
    private void checkReferences(ASTNode node) {
        if (node == null) return;

        if ("Node".equals(node.getNodeType())) {
            // 检查输入张量
            List<String> inputs = getNodeInputs(node);
            for (String input : inputs) {
                if (!definedSymbols.containsKey(input)) {
                    Position position = getInputArrayPosition(node);
                    addError(SemanticErrorType.UNDEFINED_USAGE,
                        "Undefined tensor: " + input,
                        position);
                }
            }
        }

        // 递归检查子节点
        for (ASTNode child : node.getChildren()) {
            checkReferences(child);
        }
    }

    // Helper methods for getting node information
    private String getNodeName(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("Name".equals(child.getNodeType())) {
                String value = (String) child.getAttributes().get("value");
                return value != null ? value.replaceAll("^\"|\"$", "") : null;
            }
        }
        return null;
    }

    private List<String> getNodeInputs(ASTNode node) {
        List<String> inputs = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("InputArray".equals(child.getNodeType())) {
                @SuppressWarnings("unchecked")
                List<String> values = (List<String>) child.getAttributes().get("values");
                if (values != null) {
                    inputs.addAll(values.stream()
                        .map(v -> v.replaceAll("^\"|\"$", ""))
                        .collect(Collectors.toList()));
                }
            }
        }
        return inputs;
    }

    private List<String> getNodeOutputs(ASTNode node) {
        List<String> outputs = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("OutputArray".equals(child.getNodeType())) {
                @SuppressWarnings("unchecked")
                List<String> values = (List<String>) child.getAttributes().get("values");
                if (values != null) {
                    outputs.addAll(values.stream()
                        .map(v -> v.replaceAll("^\"|\"$", ""))
                        .collect(Collectors.toList()));
                }
            }
        }
        return outputs;
    }

    private String getValueInfoName(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("Name".equals(child.getNodeType())) {
                String value = (String) child.getAttributes().get("value");
                return value != null ? value.replaceAll("^\"|\"$", "") : null;
            }
        }
        return null;
    }

    private String getValueInfoType(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("Type".equals(child.getNodeType())) {
                for (ASTNode typeChild : child.getChildren()) {
                    if ("TensorType".equals(typeChild.getNodeType())) {
                        for (ASTNode tensorTypeChild : typeChild.getChildren()) {
                            if ("ElementType".equals(tensorTypeChild.getNodeType())) {
                                return (String) tensorTypeChild.getAttributes().get("value");
                            }
                        }
                    }
                }
            }
        }
        return "unknown";
    }

    private String getTensorName(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("Name".equals(child.getNodeType())) {
                String value = (String) child.getAttributes().get("value");
                return value != null ? value.replaceAll("^\"|\"$", "") : null;
            }
        }
        return null;
    }

    private String getTensorDataType(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("DataType".equals(child.getNodeType())) {
                return (String) child.getAttributes().get("value");
            }
        }
        return "unknown";
    }

    private String inferOutputType(ASTNode node, String outputName) {
        // 这是一个简化的实现
        // 在实际编译器中，这里应该使用特定于操作的类型推断规则
        String opType = getOpType(node);
        if (Arrays.asList("Add", "Sub", "Mul", "Div").contains(opType)) {
            // 二元运算通常保持输入类型
            List<String> inputs = getNodeInputs(node);
            if (!inputs.isEmpty() && definedSymbols.containsKey(inputs.get(0))) {
                Map<String, Object> inputInfo = definedSymbols.get(inputs.get(0));
                return (String) inputInfo.get("data_type");
            }
        }
        return "unknown";
    }

    private String getOpType(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("OpType".equals(child.getNodeType())) {
                String value = (String) child.getAttributes().get("value");
                return value != null ? value.replaceAll("^\"|\"$", "") : null;
            }
        }
        return null;
    }

    // Helper methods for getting positions
    private Position getNameNodePosition(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("Name".equals(child.getNodeType())) {
                return child.getPosition();
            }
        }
        return node.getPosition();
    }

    private Position getInputArrayPosition(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("InputArray".equals(child.getNodeType())) {
                return child.getPosition();
            }
        }
        return node.getPosition();
    }

    private Position getOutputArrayPosition(ASTNode node) {
        for (ASTNode child : node.getChildren()) {
            if ("OutputArray".equals(child.getNodeType())) {
                return child.getPosition();
            }
        }
        return node.getPosition();
    }

    private String getCodeSnippet(Position position) {
        if (sourceCode != null && position.getLine() > 0 && position.getLine() <= sourceCode.length) {
            return sourceCode[position.getLine() - 1].trim();
        }
        return "";
    }

    private void addError(SemanticErrorType type, String message, Position position) {
        String codeSnippet = getCodeSnippet(position);
        errors.add(new SemanticError(type, message, position, sourceFile, codeSnippet));
    }
} 
