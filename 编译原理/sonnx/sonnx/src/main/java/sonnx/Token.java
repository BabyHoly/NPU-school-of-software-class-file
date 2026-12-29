package sonnx;

/**
 * Represents a lexical token in the S-ONNX language
 */
public class Token {
    private TokenType type;
    private String value;
    private Position position;

    /**
     * Creates a new token
     * 
     * @param type The token type
     * @param value The token value as string
     * @param position The position (line, column) in the source
     */
    public Token(TokenType type, String value, Position position) {
        this.type = type;
        this.value = value;
        this.position = position;
    }

    /**
     * Gets the token type
     * 
     * @return The token type
     */
    public TokenType getType() {
        return type;
    }

    /**
     * Gets the token value
     * 
     * @return The token value as string
     */
    public String getValue() {
        return value;
    }

    /**
     * Gets the token position
     * 
     * @return The position in the source
     */
    public Position getPosition() {
        return position;
    }

    @Override
    public String toString() {
        return "Token(" + type + ", '" + value + "', pos=" + position + ")";
    }
}

/**
 * Represents a position in the source code
 */
class Position {
    private int line;
    private int column;

    /**
     * Creates a new position
     * 
     * @param line The line number (1-based)
     * @param column The column number (1-based)
     */
    public Position(int line, int column) {
        this.line = line;
        this.column = column;
    }

    /**
     * Gets the line number
     * 
     * @return The line number
     */
    public int getLine() {
        return line;
    }

    /**
     * Gets the column number
     * 
     * @return The column number
     */
    public int getColumn() {
        return column;
    }

    @Override
    public String toString() {
        return "(" + line + ", " + column + ")";
    }
} 