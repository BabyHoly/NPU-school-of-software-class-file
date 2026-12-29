package sonnx;

import java.util.*;

/**
 * Three-address code generator for S-ONNX
 */
public class CodeGenerator {
    private List<String> code;
    private Map<String, String> symbolTable;
    private int tempCounter;

    /**
     * Creates a new code generator
     */
    public CodeGenerator() {
        this.code = new ArrayList<>();
        this.symbolTable = new HashMap<>();
        this.tempCounter = 0;
    }

    /**
     * Generate three-address code for the AST
     * 
     * @param ast The abstract syntax tree
     * @return The generated code
     */
    public List<String> generate(ASTNode ast) {
        code.clear();
        symbolTable.clear();
        tempCounter = 0;

        if (ast != null) {
            generateCode(ast);
        }

        return new ArrayList<>(code);
    }

    private String generateCode(ASTNode node) {
        if (node == null) return "";

        String temp = "";
        switch (node.getNodeType()) {
            case "Model":
                temp = generateModel(node);
                break;
            case "ModelBody":
                temp = generateModelBody(node);
                break;
            case "IRVersion":
                temp = generateIRVersion(node);
                break;
            case "ProducerName":
                temp = generateProducerName(node);
                break;
            case "ProducerVersion":
                temp = generateProducerVersion(node);
                break;
            case "Domain":
                temp = generateDomain(node);
                break;
            case "ModelVersion":
                temp = generateModelVersion(node);
                break;
            case "DocString":
                temp = generateDocString(node);
                break;
            case "Graph":
                temp = generateGraph(node);
                break;
            case "GraphBody":
                temp = generateGraphBody(node);
                break;
            case "Name":
                temp = generateName(node);
                break;
            case "NodeList":
                temp = generateNodeList(node);
                break;
            case "Node":
                temp = generateNode(node);
                break;
            case "InputList":
                temp = generateInputList(node);
                break;
            case "OutputList":
                temp = generateOutputList(node);
                break;
            case "InitializerList":
                temp = generateInitializerList(node);
                break;
            case "OpType":
                temp = generateOpType(node);
                break;
            case "InputArray":
                temp = generateInputArray(node);
                break;
            case "OutputArray":
                temp = generateOutputArray(node);
                break;
            case "AttributeList":
                temp = generateAttributeList(node);
                break;
            case "Attribute":
                temp = generateAttribute(node);
                break;
            case "Value":
                temp = generateValue(node);
                break;
            case "ValueInfo":
                temp = generateValueInfo(node);
                break;
            case "Type":
                temp = generateType(node);
                break;
            case "TensorType":
                temp = generateTensorType(node);
                break;
            case "ElementType":
                temp = generateElementType(node);
                break;
            case "Shape":
                temp = generateShape(node);
                break;
            case "DimList":
                temp = generateDimList(node);
                break;
            case "Dim":
                temp = generateDim(node);
                break;
            case "Tensor":
                temp = generateTensor(node);
                break;
            case "DataType":
                temp = generateDataType(node);
                break;
            case "Dims":
                temp = generateDims(node);
                break;
            case "RawData":
                temp = generateRawData(node);
                break;
            case "OpsetImport":
                temp = generateOpsetImport(node);
                break;
            case "Version":
                temp = generateVersion(node);
                break;
            default:
                // 处理未知节点类型
                List<String> childTemps = new ArrayList<>();
                for (ASTNode child : node.getChildren()) {
                    String childTemp = generateCode(child);
                    if (!childTemp.isEmpty()) {
                        childTemps.add(childTemp);
                    }
                }
                if (!childTemps.isEmpty()) {
                    temp = getNextTemp();
                    code.add(String.format("%s = %s(%s)", temp, node.getNodeType(), String.join(", ", childTemps)));
                }
        }
        return temp;
    }

    private String generateModel(ASTNode node) {
        // model -> "ModelProto" "{" model_body_def "}"
        String bodyTemp = "";
        for (ASTNode child : node.getChildren()) {
            if ("ModelBody".equals(child.getNodeType())) {
                bodyTemp = generateCode(child);
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = Model(%s)", temp, bodyTemp));
        return temp;
    }

    private String generateModelBody(ASTNode node) {
        // model_body_def -> ir_version_def producer_name_def producer_version_def domain_def model_version_def doc_string_def graph_def opset_import_def
        String irVersionTemp = "";
        String producerNameTemp = "";
        String producerVersionTemp = "";
        String domainTemp = "";
        String modelVersionTemp = "";
        String docStringTemp = "";
        String graphTemp = "";
        String opsetImportTemp = "";

        for (ASTNode child : node.getChildren()) {
            switch (child.getNodeType()) {
                case "IRVersion":
                    irVersionTemp = generateCode(child);
                    break;
                case "ProducerName":
                    producerNameTemp = generateCode(child);
                    break;
                case "ProducerVersion":
                    producerVersionTemp = generateCode(child);
                    break;
                case "Domain":
                    domainTemp = generateCode(child);
                    break;
                case "ModelVersion":
                    modelVersionTemp = generateCode(child);
                    break;
                case "DocString":
                    docStringTemp = generateCode(child);
                    break;
                case "Graph":
                    graphTemp = generateCode(child);
                    break;
                case "OpsetImport":
                    opsetImportTemp = generateCode(child);
                    break;
            }
        }

        String temp = getNextTemp();
        code.add(String.format("%s = ModelBody(%s, %s, %s, %s, %s, %s, %s, %s)",
            temp, irVersionTemp, producerNameTemp, producerVersionTemp, domainTemp,
            modelVersionTemp, docStringTemp, graphTemp, opsetImportTemp));
        return temp;
    }

    private String generateIRVersion(ASTNode node) {
        // ir_version_def -> "ir_version" "=" INTEGER
        String value = node.getAttributes().get("value").toString();
        String temp = getNextTemp();
        code.add(String.format("%s = IRVersion(%s)", temp, value));
        return temp;
    }

    private String generateProducerName(ASTNode node) {
        // producer_name_def -> "producer_name" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = ProducerName(\"%s\")", temp, value));
        return temp;
    }

    private String generateProducerVersion(ASTNode node) {
        // producer_version_def -> "producer_version" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = ProducerVersion(\"%s\")", temp, value));
        return temp;
    }

    private String generateDomain(ASTNode node) {
        // domain_def -> "domain" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = Domain(\"%s\")", temp, value));
        return temp;
    }

    private String generateModelVersion(ASTNode node) {
        // model_version_def -> "model_version" "=" INTEGER
        String value = node.getAttributes().get("value").toString();
        String temp = getNextTemp();
        code.add(String.format("%s = ModelVersion(%s)", temp, value));
        return temp;
    }

    private String generateDocString(ASTNode node) {
        // doc_string_def -> "doc_string" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = DocString(\"%s\")", temp, value));
        return temp;
    }

    private String generateGraph(ASTNode node) {
        // graph_def -> "graph" "{" graph_body_def "}"
        String bodyTemp = "";
        for (ASTNode child : node.getChildren()) {
            if ("GraphBody".equals(child.getNodeType())) {
                bodyTemp = generateCode(child);
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = Graph(%s)", temp, bodyTemp));
        return temp;
    }

    private String generateGraphBody(ASTNode node) {
        // graph_body_def -> name_def node_list input_list output_list initializer_list?
        String nameTemp = "";
        String nodeListTemp = "";
        String inputListTemp = "";
        String outputListTemp = "";
        String initializerListTemp = "";

        for (ASTNode child : node.getChildren()) {
            switch (child.getNodeType()) {
                case "Name":
                    nameTemp = generateCode(child);
                    break;
                case "NodeList":
                    nodeListTemp = generateCode(child);
                    break;
                case "InputList":
                    inputListTemp = generateCode(child);
                    break;
                case "OutputList":
                    outputListTemp = generateCode(child);
                    break;
                case "InitializerList":
                    initializerListTemp = generateCode(child);
                    break;
            }
        }

        String temp = getNextTemp();
        List<String> params = new ArrayList<>();
        params.add(nameTemp);
        params.add(nodeListTemp);
        params.add(inputListTemp);
        params.add(outputListTemp);
        if (!initializerListTemp.isEmpty()) {
            params.add(initializerListTemp);
        }

        code.add(String.format("%s = GraphBody(%s)", temp, String.join(", ", params)));
        return temp;
    }

    private String generateNodeList(ASTNode node) {
        // node_list -> "node" "{" node_def "}" node_repeats
        List<String> nodeTemps = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("Node".equals(child.getNodeType())) {
                nodeTemps.add(generateCode(child));
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = NodeList(%s)", temp, String.join(", ", nodeTemps)));
        return temp;
    }

    private String generateNode(ASTNode node) {
        // node_def -> op_type_def name_def (input_list | input_arr) (output_list | output_arr) attribute_list?
        String opTypeTemp = "";
        String nameTemp = "";
        String inputTemp = "";
        String outputTemp = "";
        String attributeTemp = "";

        for (ASTNode child : node.getChildren()) {
            switch (child.getNodeType()) {
                case "OpType":
                    opTypeTemp = generateCode(child);
                    break;
                case "Name":
                    nameTemp = generateCode(child);
                    break;
                case "InputArray":
                case "InputList":
                    inputTemp = generateCode(child);
                    break;
                case "OutputArray":
                case "OutputList":
                    outputTemp = generateCode(child);
                    break;
                case "AttributeList":
                    attributeTemp = generateCode(child);
                    break;
            }
        }

        String temp = getNextTemp();
        List<String> params = new ArrayList<>();
        params.add(opTypeTemp);
        params.add(nameTemp);
        params.add(inputTemp);
        params.add(outputTemp);
        if (!attributeTemp.isEmpty()) {
            params.add(attributeTemp);
        }

        code.add(String.format("%s = Node(%s)", temp, String.join(", ", params)));
        return temp;
    }

    private String generateInputArray(ASTNode node) {
        // input_arr -> "input" "=" "[" STRING id_repeats "]"
        @SuppressWarnings("unchecked")
        List<String> values = (List<String>) node.getAttributes().get("values");
        String temp = getNextTemp();
        String valuesStr = values.stream()
            .map(v -> String.format("\"%s\"", v.replaceAll("^\"|\"$", "")))
            .reduce((a, b) -> a + ", " + b)
            .orElse("");
        code.add(String.format("%s = InputArray([%s])", temp, valuesStr));
        return temp;
    }

    private String generateOutputArray(ASTNode node) {
        // output_arr -> "output" "=" "[" STRING id_repeats "]"
        @SuppressWarnings("unchecked")
        List<String> values = (List<String>) node.getAttributes().get("values");
        String temp = getNextTemp();
        String valuesStr = values.stream()
            .map(v -> String.format("\"%s\"", v.replaceAll("^\"|\"$", "")))
            .reduce((a, b) -> a + ", " + b)
            .orElse("");
        code.add(String.format("%s = OutputArray([%s])", temp, valuesStr));
        return temp;
    }

    private String generateValueInfo(ASTNode node) {
        // value_info_def -> name_def type_def
        String nameTemp = "";
        String typeTemp = "";

        for (ASTNode child : node.getChildren()) {
            if ("Name".equals(child.getNodeType())) {
                nameTemp = generateCode(child);
            } else if ("Type".equals(child.getNodeType())) {
                typeTemp = generateCode(child);
            }
        }

        String temp = getNextTemp();
        code.add(String.format("%s = ValueInfo(%s, %s)", temp, nameTemp, typeTemp));
        return temp;
    }

    private String generateName(ASTNode node) {
        // name_def -> "name" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = Name(\"%s\")", temp, value));
        return temp;
    }

    private String generateInputList(ASTNode node) {
        // input_list -> "input" "{" value_info_def "}" input_repeats
        List<String> inputTemps = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("ValueInfo".equals(child.getNodeType())) {
                inputTemps.add(generateCode(child));
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = InputList(%s)", temp, String.join(", ", inputTemps)));
        return temp;
    }

    private String generateOutputList(ASTNode node) {
        // output_list -> "output" "{" value_info_def "}" output_repeats
        List<String> outputTemps = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("ValueInfo".equals(child.getNodeType())) {
                outputTemps.add(generateCode(child));
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = OutputList(%s)", temp, String.join(", ", outputTemps)));
        return temp;
    }

    private String generateInitializerList(ASTNode node) {
        // initializer_list -> "initializer" "{" tensor_def "}" initializer_repeats
        List<String> initializerTemps = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("Tensor".equals(child.getNodeType())) {
                initializerTemps.add(generateCode(child));
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = InitializerList(%s)", temp, String.join(", ", initializerTemps)));
        return temp;
    }

    private String generateOpType(ASTNode node) {
        // op_type_def -> "op_type" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = OpType(\"%s\")", temp, value));
        return temp;
    }

    private String generateAttributeList(ASTNode node) {
        // attribute_list -> "attribute" "{" attribute_def "}" attribute_repeats
        List<String> attributeTemps = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("Attribute".equals(child.getNodeType())) {
                attributeTemps.add(generateCode(child));
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = AttributeList(%s)", temp, String.join(", ", attributeTemps)));
        return temp;
    }

    private String generateAttribute(ASTNode node) {
        // attribute_def -> name_def value_def
        String nameTemp = "";
        String valueTemp = "";
        for (ASTNode child : node.getChildren()) {
            if ("Name".equals(child.getNodeType())) {
                nameTemp = generateCode(child);
            } else if ("Value".equals(child.getNodeType())) {
                valueTemp = generateCode(child);
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = Attribute(%s, %s)", temp, nameTemp, valueTemp));
        return temp;
    }

    private String generateValue(ASTNode node) {
        // value_def -> "value" "=" STRING
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = Value(\"%s\")", temp, value));
        return temp;
    }

    private String generateType(ASTNode node) {
        // type_def -> "type" "{" tensor_type_def "}"
        String tensorTypeTemp = "";
        for (ASTNode child : node.getChildren()) {
            if ("TensorType".equals(child.getNodeType())) {
                tensorTypeTemp = generateCode(child);
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = Type(%s)", temp, tensorTypeTemp));
        return temp;
    }

    private String generateTensorType(ASTNode node) {
        // tensor_type_def -> "tensor_type" "{" elem_type_def shape_def "}"
        String elemTypeTemp = "";
        String shapeTemp = "";
        for (ASTNode child : node.getChildren()) {
            if ("ElementType".equals(child.getNodeType())) {
                elemTypeTemp = generateCode(child);
            } else if ("Shape".equals(child.getNodeType())) {
                shapeTemp = generateCode(child);
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = TensorType(%s, %s)", temp, elemTypeTemp, shapeTemp));
        return temp;
    }

    private String generateElementType(ASTNode node) {
        // elem_type_def -> "elem_type" "=" "int" | "float" | "string" | "bool"
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = ElementType(\"%s\")", temp, value));
        return temp;
    }

    private String generateShape(ASTNode node) {
        // shape_def -> "shape" "{" dim_list "}"
        String dimListTemp = "";
        for (ASTNode child : node.getChildren()) {
            if ("DimList".equals(child.getNodeType())) {
                dimListTemp = generateCode(child);
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = Shape(%s)", temp, dimListTemp));
        return temp;
    }

    private String generateDimList(ASTNode node) {
        // dim_list -> "dim" "{" dim_def "}" dim_repeats
        List<String> dimTemps = new ArrayList<>();
        for (ASTNode child : node.getChildren()) {
            if ("Dim".equals(child.getNodeType())) {
                dimTemps.add(generateCode(child));
            }
        }
        String temp = getNextTemp();
        code.add(String.format("%s = DimList(%s)", temp, String.join(", ", dimTemps)));
        return temp;
    }

    private String generateDim(ASTNode node) {
        // dim_def -> "dim_value" "=" INTEGER | "dim_param" "=" STRING
        String temp = getNextTemp();
        if (node.getAttributes().containsKey("dim_value")) {
            String value = node.getAttributes().get("dim_value").toString();
            code.add(String.format("%s = DimValue(%s)", temp, value));
        } else if (node.getAttributes().containsKey("dim_param")) {
            String value = (String) node.getAttributes().get("dim_param");
            code.add(String.format("%s = DimParam(\"%s\")", temp, value));
        }
        return temp;
    }

    private String generateTensor(ASTNode node) {
        // tensor_def -> name_def data_type_def dims_def raw_data_def
        String nameTemp = "";
        String dataTypeTemp = "";
        String dimsTemp = "";
        String rawDataTemp = "";

        for (ASTNode child : node.getChildren()) {
            switch (child.getNodeType()) {
                case "Name":
                    nameTemp = generateCode(child);
                    break;
                case "DataType":
                    dataTypeTemp = generateCode(child);
                    break;
                case "Dims":
                    dimsTemp = generateCode(child);
                    break;
                case "RawData":
                    rawDataTemp = generateCode(child);
                    break;
            }
        }

        String temp = getNextTemp();
        code.add(String.format("%s = Tensor(%s, %s, %s, %s)", temp, nameTemp, dataTypeTemp, dimsTemp, rawDataTemp));
        return temp;
    }

    private String generateDataType(ASTNode node) {
        // data_type_def -> "data_type" "=" "int" | "float" | "string" | "bool"
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        code.add(String.format("%s = DataType(\"%s\")", temp, value));
        return temp;
    }

    private String generateDims(ASTNode node) {
        // dims_def -> "dims" "=" INTEGER dims_repeats
        @SuppressWarnings("unchecked")
        List<String> values = (List<String>) node.getAttributes().get("values");
        String temp = getNextTemp();
        String dimsStr = values.stream()
            .map(v -> v.replaceAll("^\"|\"$", ""))  // 移除引号
            .reduce((a, b) -> a + ", " + b)
            .orElse("");
        code.add(String.format("%s = Dims([%s])", temp, dimsStr));
        return temp;
    }

    private String generateRawData(ASTNode node) {
        // raw_data_def -> "raw_data" "=" BYTES
        String value = (String) node.getAttributes().get("value");
        String temp = getNextTemp();
        // 移除可能的引号，并确保字节数据格式正确
        value = value.replaceAll("^\"|\"$", "").trim();
        code.add(String.format("%s = RawData(\"%s\")", temp, value));
        return temp;
    }

    private String generateVersion(ASTNode node) {
        // version_def -> "version" "=" INTEGER
        String value = node.getAttributes().get("value").toString();
        String temp = getNextTemp();
        code.add(String.format("%s = Version(%s)", temp, value));
        return temp;
    }

    private String generateOpsetImport(ASTNode node) {
        // opset_import_def -> "opset_import" "{" domain_def version_def "}"
        String domainTemp = "";
        String versionTemp = "";

        for (ASTNode child : node.getChildren()) {
            if ("Domain".equals(child.getNodeType())) {
                domainTemp = generateCode(child);
            } else if ("Version".equals(child.getNodeType())) {
                versionTemp = generateCode(child);
            }
        }

        String temp = getNextTemp();
        code.add(String.format("%s = OpsetImport(%s, %s)", temp, domainTemp, versionTemp));
        return temp;
    }

    /**
     * Gets the next temporary variable name
     * 
     * @return A new temporary variable name
     */
    private String getNextTemp() {
        return "T" + (tempCounter++);
    }
} 