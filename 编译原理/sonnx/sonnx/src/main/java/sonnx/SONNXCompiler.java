package sonnx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Main compiler class for S-ONNX language
 */
public class SONNXCompiler {
    private Lexer lexer;
    private Parser parser;
    private SemanticAnalyzer semanticAnalyzer;
    private CodeGenerator codeGenerator;

    /**
     * Creates a new S-ONNX compiler
     */
    public SONNXCompiler() {
        this.semanticAnalyzer = new SemanticAnalyzer();
        this.codeGenerator = new CodeGenerator();
    }

    /**
     * Compiles an S-ONNX model file
     * 
     * @param filePath The path to the S-ONNX file
     * @return A tuple containing the AST, semantic errors, and three-address code
     */
    public CompilationResult compile(String filePath) {
        ASTNode ast = null;
        List<SemanticError> semanticErrors = new ArrayList<>();
        List<String> tacCodes = new ArrayList<>();

        try {
            // Read the input file
            String inputText = readFile(filePath);
            System.out.println("File read successfully: " + filePath);

            // Lexical analysis
            lexer = new Lexer();
            lexer.setInput(inputText);
            System.out.println("Lexer initialized");
            
            // For debugging: print the first few tokens
            try {
                System.out.println("First few tokens:");
                for (int i = 0; i < 5; i++) {
                    Token token = lexer.nextToken();
                    System.out.println(token.getType() + ": " + token.getValue());
                    if (token.getType() == TokenType.EOF) break;
                }
                // Reset lexer for parser
                lexer = new Lexer();
                lexer.setInput(inputText);
            } catch (Exception e) {
                System.out.println("Error during token preview: " + e.getMessage());
            }
            
            // Syntax analysis
            parser = new Parser(lexer);
            System.out.println("Parser initialized");
            ast = parser.parse();
            System.out.println("Parsing completed, AST: " + (ast != null ? "generated" : "null"));
            
            // If we successfully generated a syntax tree, print it
            if (ast != null) {
                System.out.println("\n===== Abstract Syntax Tree =====");
                System.out.println(ast.formatTree());
                System.out.println("=====================\n");
            }

            // Semantic analysis
            if (ast != null) {
                semanticErrors = semanticAnalyzer.analyze(ast, filePath);
                
                // If there are no semantic errors, generate three-address code
                if (semanticErrors.isEmpty()) {
                    tacCodes = codeGenerator.generate(ast);
                }
            }

        } catch (Exception e) {
            // Try to get position information from the exception
            Position position = new Position(1, 1);
            
            // Get error message
            String errorMessage = e.getMessage();
            
            // Print detailed error information
            System.out.println("\n===== Error Details =====");
            System.out.println("Error message: " + errorMessage);
            System.out.println("Stack trace:");
            e.printStackTrace();
            
            // Check error type
            if (errorMessage != null && errorMessage.contains("Syntax error")) {
                // Don't add syntax errors to semantic errors list
                System.out.println("\n===== Syntax Error =====");
                System.out.println(errorMessage);
                
                // Add a flag to indicate a syntax error occurred
                semanticErrors.add(new SemanticError(
                    SemanticErrorType.UNDEFINED_USAGE,
                    "Syntax error",
                    position
                ));
            } else {
                // Other types of errors are added to semantic errors list
                semanticErrors.add(new SemanticError(
                    SemanticErrorType.UNDEFINED_USAGE,
                    "Compilation error: " + errorMessage,
                    position
                ));
            }
        }

        return new CompilationResult(ast, semanticErrors, tacCodes);
    }

    /**
     * Reads a file into a string
     * 
     * @param filePath The path to the file
     * @return The file contents as a string
     * @throws IOException If an I/O error occurs
     */
    private String readFile(String filePath) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }

    /**
     * Main method for testing
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // 使用相对路径指向src/main/java/sonnx/test2.txt
        String filePath = "E:\\课程\\编译原理\\sonnx\\sonnx\\src\\main\\java\\sonnx\\test.txt";
        
        System.out.println("Compiling file: " + filePath);
        SONNXCompiler compiler = new SONNXCompiler();
        CompilationResult result = compiler.compile(filePath);
        
        // Check for syntax errors or semantic errors
        if (result.getErrors().isEmpty() && result.getAst() != null) {
            System.out.println("\n===== Compilation Successful =====");
            System.out.println("Generated Three-Address Code:");
            for (String code : result.getTacCodes()) {
                System.out.println(code);
            }
        } else {
            if (result.getAst() == null) {
                System.out.println("\n===== Compilation Failed =====");
            } else if (!result.getErrors().isEmpty()) {
                System.out.println("\n===== Semantic Errors =====");
                for (SemanticError error : result.getErrors()) {
                    System.out.println(error);
                    System.out.println("---------------------");
                }
            }
        }
    }

    /**
     * Class to hold compilation results
     */
    public static class CompilationResult {
        private ASTNode ast;
        private List<SemanticError> errors;
        private List<String> tacCodes;

        /**
         * Creates a new compilation result
         * 
         * @param ast The abstract syntax tree
         * @param errors The list of semantic errors
         * @param tacCodes The list of three-address codes
         */
        public CompilationResult(ASTNode ast, List<SemanticError> errors, List<String> tacCodes) {
            this.ast = ast;
            this.errors = errors;
            this.tacCodes = tacCodes;
        }

        /**
         * Gets the abstract syntax tree
         * 
         * @return The AST
         */
        public ASTNode getAst() {
            return ast;
        }

        /**
         * Gets the semantic errors
         * 
         * @return The list of semantic errors
         */
        public List<SemanticError> getErrors() {
            return errors;
        }

        /**
         * Gets the three-address codes
         * 
         * @return The list of three-address codes
         */
        public List<String> getTacCodes() {
            return tacCodes;
        }
    }
} 