package sonnx;

/**
 * Represents a semantic error in the S-ONNX code
 */
public class SemanticError {
    private SemanticErrorType type;
    private String message;
    private Position position;
    private String fileName;
    private String codeSnippet;

    /**
     * Creates a new semantic error
     * 
     * @param type The type of error
     * @param message The error message
     * @param position The position where the error occurred
     */
    public SemanticError(SemanticErrorType type, String message, Position position) {
        this(type, message, position, "", "");
    }

    /**
     * Creates a new semantic error with file information and code snippet
     * 
     * @param type The type of error
     * @param message The error message
     * @param position The position where the error occurred
     * @param fileName The name of the file where the error occurred
     * @param codeSnippet The code snippet where the error occurred
     */
    public SemanticError(SemanticErrorType type, String message, Position position, String fileName, String codeSnippet) {
        this.type = type;
        this.message = message;
        this.position = position;
        this.fileName = fileName;
        this.codeSnippet = codeSnippet;
    }

    /**
     * Gets the error type
     * 
     * @return The error type
     */
    public SemanticErrorType getType() {
        return type;
    }

    /**
     * Gets the error message
     * 
     * @return The error message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Gets the position where the error occurred
     * 
     * @return The position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Gets the name of the file where the error occurred
     * 
     * @return The file name
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * Gets the code snippet where the error occurred
     * 
     * @return The code snippet
     */
    public String getCodeSnippet() {
        return codeSnippet;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(message);
        
        if (fileName != null && !fileName.isEmpty()) {
            sb.append("\nFile: ").append(fileName);
        }
        
        if (position != null) {
            sb.append(String.format("\nAt line %d, column %d", position.getLine(), position.getColumn()));
        }
        
        if (codeSnippet != null && !codeSnippet.isEmpty()) {
            sb.append("\nCode: ").append(codeSnippet);
        }
        
        return sb.toString();
    }
} 