package sonnx;

import java.util.*;

/**
 * 词法分析器
 */
public class Lexer {
    private String input;
    private int currentPos;
    private int line;
    private int column;
    private Map<String, TokenType> keywords;

    /**
     * 创建一个新的词法分析器
     */
    public Lexer() {
        this.input = "";
        this.currentPos = 0;
        this.line = 1;
        this.column = 1;
        initKeywords();
    }

    /**
     * 初始化关键字映射
     */
    private void initKeywords() {
        keywords = new HashMap<>();
        keywords.put("ModelProto", TokenType.MODEL_PROTO);
        keywords.put("ir_version", TokenType.IR_VERSION);
        keywords.put("producer_name", TokenType.PRODUCER_NAME);
        keywords.put("producer_version", TokenType.PRODUCER_VERSION);
        keywords.put("domain", TokenType.DOMAIN);
        keywords.put("model_version", TokenType.MODEL_VERSION);
        keywords.put("doc_string", TokenType.DOC_STRING);
        keywords.put("graph", TokenType.GRAPH);
        keywords.put("node", TokenType.NODE);
        keywords.put("input", TokenType.INPUT);
        keywords.put("output", TokenType.OUTPUT);
        keywords.put("initializer", TokenType.INITIALIZER);
        keywords.put("name", TokenType.NAME);
        keywords.put("op_type", TokenType.OP_TYPE);
        keywords.put("attribute", TokenType.ATTRIBUTE);
        keywords.put("value", TokenType.VALUE);
        keywords.put("type", TokenType.TYPE);
        keywords.put("tensor_type", TokenType.TENSOR_TYPE);
        keywords.put("elem_type", TokenType.ELEM_TYPE);
        keywords.put("shape", TokenType.SHAPE);
        keywords.put("dim", TokenType.DIM);
        keywords.put("dim_value", TokenType.DIM_VALUE);
        keywords.put("dim_param", TokenType.DIM_PARAM);
        keywords.put("data_type", TokenType.DATA_TYPE);
        keywords.put("dims", TokenType.DIMS);
        keywords.put("raw_data", TokenType.RAW_DATA);
        keywords.put("opset_import", TokenType.OPSET_IMPORT);
        keywords.put("version", TokenType.VERSION);
    }

    /**
     * 设置要分析的输入文本
     * 
     * @param input 输入文本
     */
    public void setInput(String input) {
        this.input = input;
        this.currentPos = 0;
        this.line = 1;
        this.column = 1;
    }

    /**
     * 获取下一个标记
     * 
     * @return 下一个标记
     * @throws Exception 如果遇到无效字符或未终止的字符串
     */
    public Token nextToken() throws Exception {
        while (currentPos < input.length()) {
            char currentChar = input.charAt(currentPos);
            Position pos = new Position(line, column);

            // 跳过空白字符
            if (Character.isWhitespace(currentChar)) {
                skipWhitespace();
                continue;
            }

            // 检查字符有效性
            if (!isValidChar(currentChar)) {
                String charInfo = String.format("0x%04X", (int)currentChar);
                throw new Exception(String.format(
                    "Invalid character (Unicode: %s) at position %d:%d", 
                    charInfo, line, column));
            }

            // 处理标识符和关键字
            if (Character.isLetter(currentChar) || currentChar == '_') {
                return scanIdentifier();
            }

            // 处理数字
            if (Character.isDigit(currentChar)) {
                return scanNumber();
            }

            // 处理字符串
            if (currentChar == '"') {
                return scanString();
            }

            // 处理单字符标记
            Token token = scanSingleCharToken(currentChar, pos);
            if (token != null) {
                advance();
                return token;
            }

            throw new Exception(String.format(
                "Unexpected character '%c' at position %d:%d", 
                currentChar, line, column));
        }

        return new Token(TokenType.EOF, "", new Position(line, column));
    }

    private void skipWhitespace() {
        while (currentPos < input.length()) {
            char c = input.charAt(currentPos);
            // Handle both regular whitespace and full-width space (U+3000)
            if (Character.isWhitespace(c) || c == '　') {
                if (c == '\n') {
                    line++;
                    column = 1;
                } else {
                    column++;
                }
                currentPos++;
            } else {
                break;
            }
        }
    }

    private Token scanIdentifier() {
        Position startPos = new Position(line, column);
        StringBuilder identifier = new StringBuilder();

        while (currentPos < input.length() && 
               (Character.isLetterOrDigit(input.charAt(currentPos)) || 
                input.charAt(currentPos) == '_')) {
            identifier.append(input.charAt(currentPos));
            advance();
        }

        String value = identifier.toString();
        
        // 检查是否是类型字面量
        if (value.equals("int") || value.equals("float") || 
            value.equals("string") || value.equals("bool")) {
            return new Token(TokenType.TYPE_LITERAL, value, startPos);
        }

        // 检查是否是关键字
        TokenType type = keywords.getOrDefault(value, TokenType.IDENTIFIER);
        return new Token(type, value, startPos);
    }

    private Token scanNumber() {
        Position startPos = new Position(line, column);
        StringBuilder number = new StringBuilder();
        boolean isByteData = false;

        // 扫描所有数字
        while (currentPos < input.length() && Character.isDigit(input.charAt(currentPos))) {
            number.append(input.charAt(currentPos));
            advance();
        }

        // 检查是否是字节数据（以b结尾）
        if (currentPos < input.length() && input.charAt(currentPos) == 'b') {
            number.append('b');
            advance();
            isByteData = true;
        }

        return new Token(isByteData ? TokenType.BYTES : TokenType.INTEGER, number.toString(), startPos);
    }

    private Token scanString() {
        Position startPos = new Position(line, column);
        StringBuilder string = new StringBuilder();
        advance(); // 跳过开始的引号

        while (currentPos < input.length() && input.charAt(currentPos) != '"') {
            if (input.charAt(currentPos) == '\\') {
                advance();
                if (currentPos < input.length()) {
                    string.append(input.charAt(currentPos));
                    advance();
                }
            } else {
                string.append(input.charAt(currentPos));
                advance();
            }
        }

        if (currentPos >= input.length()) {
            throw new RuntimeException(String.format(
                "Unterminated string starting at position %d:%d", 
                startPos.getLine(), startPos.getColumn()));
        }

        advance(); // 跳过结束的引号
        return new Token(TokenType.STRING, string.toString(), startPos);
    }

    private Token scanSingleCharToken(char c, Position pos) {
        switch (c) {
            case '{': return new Token(TokenType.LEFT_BRACE, "{", pos);
            case '}': return new Token(TokenType.RIGHT_BRACE, "}", pos);
            case '[': return new Token(TokenType.LEFT_BRACKET, "[", pos);
            case ']': return new Token(TokenType.RIGHT_BRACKET, "]", pos);
            case '=': return new Token(TokenType.EQUALS, "=", pos);
            case ',': return new Token(TokenType.COMMA, ",", pos);
            default: return null;
        }
    }

    private void advance() {
        currentPos++;
        column++;
    }

    /**
     * 检查字符是否是有效的输入字符
     */
    private boolean isValidChar(char c) {
        // Allow all printable Unicode characters, whitespace, and full-width space
        return !Character.isISOControl(c) || Character.isWhitespace(c) || c == '　';
    }
} 