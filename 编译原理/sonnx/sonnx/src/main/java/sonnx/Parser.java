package sonnx;
import java.util.*;

/**
 * Parser for S-ONNX language
 */
public class Parser {
    private Lexer lexer;
    private Token currentToken;

    /**
     * Creates a new parser
     * 
     * @param lexer The lexer to use for token generation
     * @throws Exception If an error occurs during initialization
     */
    public Parser(Lexer lexer) throws Exception {
        this.lexer = lexer;
        this.currentToken = lexer.nextToken();
        System.out.println("Parser initialized with first token: " + currentToken.getType() + " - " + currentToken.getValue());
    }

    /**
     * Consumes the current token if it matches the expected type
     * 
     * @param tokenType The expected token type
     * @throws Exception If the current token doesn't match the expected type
     */
    private void eat(TokenType tokenType) throws Exception {
        if (currentToken.getType() == tokenType) {
            System.out.println("Token matched: " + tokenType + " - " + currentToken.getValue());
            currentToken = lexer.nextToken();
            System.out.println("Next token: " + currentToken.getType() + " - " + currentToken.getValue());
        } else {
            throw new Exception("Syntax error: expected " + tokenType + 
                                ", got " + currentToken.getType() + 
                                " at position " + currentToken.getPosition());
        }
    }

    /**
     * Parses the input and returns the AST
     * 
     * @return The root node of the AST
     * @throws Exception If a parsing error occurs
     */
    public ASTNode parse() throws Exception {
        System.out.println("Starting parsing with token: " + currentToken.getType() + " - " + currentToken.getValue());
        return model();
    }

    /**
     * Parses a model
     * model -> "ModelProto" "{" model_body_def "}"
     * 
     * @return The model node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode model() throws Exception {
        System.out.println("Entering model() with token: " + currentToken.getType() + " - " + currentToken.getValue());
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Model", position);
        eat(TokenType.MODEL_PROTO);
        eat(TokenType.LEFT_BRACE);
        node.addChild(modelBodyDef());
        eat(TokenType.RIGHT_BRACE);
        return node;
    }

    /**
     * Parses a model body
     * model_body_def -> ir_version_def producer_name_def producer_version_def domain_def
     *                   model_version_def doc_string_def graph_def opset_import_def
     * 
     * @return The model body node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode modelBodyDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("ModelBody", position);
        node.addChild(irVersionDef());
        node.addChild(producerNameDef());
        node.addChild(producerVersionDef());
        node.addChild(domainDef());
        node.addChild(modelVersionDef());
        node.addChild(docStringDef());
        node.addChild(graphDef());
        node.addChild(opsetImportDef());
        return node;
    }

    /**
     * Parses an IR version definition
     * ir_version_def -> "ir_version" "=" INTEGER
     * 
     * @return The IR version node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode irVersionDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("IRVersion", position);
        eat(TokenType.IR_VERSION);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.INTEGER);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a producer name definition
     * producer_name_def -> "producer_name" "=" STRING
     * 
     * @return The producer name node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode producerNameDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("ProducerName", position);
        eat(TokenType.PRODUCER_NAME);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a producer version definition
     * producer_version_def -> "producer_version" "=" STRING
     * 
     * @return The producer version node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode producerVersionDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("ProducerVersion", position);
        eat(TokenType.PRODUCER_VERSION);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a domain definition
     * domain_def -> "domain" "=" STRING
     * 
     * @return The domain node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode domainDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Domain", position);
        eat(TokenType.DOMAIN);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a model version definition
     * model_version_def -> "model_version" "=" INTEGER
     * 
     * @return The model version node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode modelVersionDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("ModelVersion", position);
        eat(TokenType.MODEL_VERSION);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.INTEGER);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a doc string definition
     * doc_string_def -> "doc_string" "=" STRING
     * 
     * @return The doc string node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode docStringDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("DocString", position);
        eat(TokenType.DOC_STRING);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a graph definition
     * graph_def -> "graph" "{" graph_body_def "}"
     * 
     * @return The graph node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode graphDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Graph", position);
        eat(TokenType.GRAPH);
        eat(TokenType.LEFT_BRACE);
        node.addChild(graphBodyDef());
        eat(TokenType.RIGHT_BRACE);
        return node;
    }

    /**
     * Parses a graph body definition
     * graph_body_def -> name_def node_list input_list output_list initializer_list?
     * 
     * @return The graph body node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode graphBodyDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("GraphBody", position);
        node.addChild(nameDef());
        node.addChild(nodeList());
        node.addChild(inputList());
        node.addChild(outputList());

        // initializer_list is optional
        if (currentToken.getType() == TokenType.INITIALIZER) {
            node.addChild(initializerList());
        }

        return node;
    }

    /**
     * Parses a name definition
     * name_def -> "name" "=" STRING
     * 
     * @return The name node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode nameDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Name", position);
        eat(TokenType.NAME);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses a node list
     * node_list -> "node" "{" node_def "}" node_repeats
     * 
     * @return The node list node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode nodeList() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("NodeList", position);

        while (currentToken.getType() == TokenType.NODE) {
            eat(TokenType.NODE);
            eat(TokenType.LEFT_BRACE);
            node.addChild(nodeDef());
            eat(TokenType.RIGHT_BRACE);
        }

        return node;
    }

    /**
     * Parses a node definition
     * node_def -> op_type_def name_def (input_list | input_arr) (output_list | output_arr) attribute_list?
     * 
     * @return The node definition node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode nodeDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Node", position);
        node.addChild(opTypeDef());
        node.addChild(nameDef());

        // Handle input
        if (currentToken.getType() == TokenType.INPUT) {
            Position inputPosition = currentToken.getPosition();
            eat(TokenType.INPUT);
            if (currentToken.getType() == TokenType.LEFT_BRACE) {
                eat(TokenType.LEFT_BRACE);
                node.addChild(inputList());
                eat(TokenType.RIGHT_BRACE);
            } else {
                ASTNode inputNode = inputArr();
                inputNode.setPosition(inputPosition);
                node.addChild(inputNode);
            }
        }

        // Handle output
        if (currentToken.getType() == TokenType.OUTPUT) {
            Position outputPosition = currentToken.getPosition();
            eat(TokenType.OUTPUT);
            if (currentToken.getType() == TokenType.LEFT_BRACE) {
                eat(TokenType.LEFT_BRACE);
                node.addChild(outputList());
                eat(TokenType.RIGHT_BRACE);
            } else {
                ASTNode outputNode = outputArr();
                outputNode.setPosition(outputPosition);
                node.addChild(outputNode);
            }
        }

        // Handle optional attribute_list
        if (currentToken.getType() == TokenType.ATTRIBUTE) {
            node.addChild(attributeList());
        }

        return node;
    }

    /**
     * Parses an operation type definition
     * op_type_def -> "op_type" "=" STRING
     * 
     * @return The operation type node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode opTypeDef() throws Exception {
        ASTNode node = new ASTNode("OpType");
        eat(TokenType.OP_TYPE);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses an input array
     * input_arr -> "input" "=" "[" STRING id_repeats "]"
     * 
     * @return The input array node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode inputArr() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("InputArray", position);
        eat(TokenType.EQUALS);
        eat(TokenType.LEFT_BRACKET);

        // At least one STRING
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        List<String> values = new ArrayList<>();
        values.add(value);
        node.setAttribute("values", values);

        // Handle possible multiple STRINGs
        while (currentToken.getType() == TokenType.COMMA) {
            eat(TokenType.COMMA);
            value = currentToken.getValue();
            eat(TokenType.STRING);
            @SuppressWarnings("unchecked")
            List<String> valuesList = (List<String>)node.getAttributes().get("values");
            valuesList.add(value);
        }

        eat(TokenType.RIGHT_BRACKET);
        return node;
    }

    /**
     * Parses an output array
     * output_arr -> "output" "=" "[" STRING id_repeats "]"
     * 
     * @return The output array node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode outputArr() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("OutputArray", position);
        eat(TokenType.EQUALS);
        eat(TokenType.LEFT_BRACKET);

        // At least one STRING
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        List<String> values = new ArrayList<>();
        values.add(value);
        node.setAttribute("values", values);

        // Handle possible multiple STRINGs
        while (currentToken.getType() == TokenType.COMMA) {
            eat(TokenType.COMMA);
            value = currentToken.getValue();
            eat(TokenType.STRING);
            @SuppressWarnings("unchecked")
            List<String> valuesList = (List<String>)node.getAttributes().get("values");
            valuesList.add(value);
        }

        eat(TokenType.RIGHT_BRACKET);
        return node;
    }

    /**
     * Parses an input list
     * input_list -> "input" "{" value_info_def "}" input_repeats
     * 
     * @return The input list node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode inputList() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("InputList", position);

        // Ensure there's at least one input
        if (currentToken.getType() == TokenType.INPUT) {
            eat(TokenType.INPUT);
            eat(TokenType.LEFT_BRACE);
            node.addChild(valueInfoDef());
            eat(TokenType.RIGHT_BRACE);
        } else {
            throw new Exception("Syntax error: expected at least one input at position " + position);
        }

        // Handle additional inputs
        while (currentToken.getType() == TokenType.INPUT) {
            eat(TokenType.INPUT);
            eat(TokenType.LEFT_BRACE);
            node.addChild(valueInfoDef());
            eat(TokenType.RIGHT_BRACE);
        }

        return node;
    }

    /**
     * Parses an output list
     * output_list -> "output" "{" value_info_def "}" output_repeats
     * 
     * @return The output list node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode outputList() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("OutputList", position);

        // Ensure there's at least one output
        if (currentToken.getType() == TokenType.OUTPUT) {
            eat(TokenType.OUTPUT);
            eat(TokenType.LEFT_BRACE);
            node.addChild(valueInfoDef());
            eat(TokenType.RIGHT_BRACE);
        } else {
            throw new Exception("Syntax error: expected at least one output at position " + position);
        }

        // Handle additional outputs
        while (currentToken.getType() == TokenType.OUTPUT) {
            eat(TokenType.OUTPUT);
            eat(TokenType.LEFT_BRACE);
            node.addChild(valueInfoDef());
            eat(TokenType.RIGHT_BRACE);
        }

        return node;
    }

    /**
     * Parses an initializer list
     * initializer_list -> "initializer" "{" tensor_def "}" initializer_repeats
     * 
     * @return The initializer list node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode initializerList() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("InitializerList", position);

        while (currentToken.getType() == TokenType.INITIALIZER) {
            eat(TokenType.INITIALIZER);
            eat(TokenType.LEFT_BRACE);
            node.addChild(tensorDef());
            eat(TokenType.RIGHT_BRACE);
        }

        return node;
    }

    /**
     * Parses a value info definition
     * value_info_def -> name_def type_def
     * 
     * @return The value info node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode valueInfoDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("ValueInfo", position);
        node.addChild(nameDef());
        node.addChild(typeDef());
        return node;
    }

    /**
     * Parses a type definition
     * type_def -> "type" "{" tensor_type_def "}"
     * 
     * @return The type node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode typeDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Type", position);
        eat(TokenType.TYPE);
        eat(TokenType.LEFT_BRACE);
        node.addChild(tensorTypeDef());
        eat(TokenType.RIGHT_BRACE);
        return node;
    }

    /**
     * Parses a tensor type definition
     * tensor_type_def -> "tensor_type" "{" elem_type_def shape_def "}"
     * 
     * @return The tensor type node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode tensorTypeDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("TensorType", position);
        eat(TokenType.TENSOR_TYPE);
        eat(TokenType.LEFT_BRACE);
        node.addChild(elemTypeDef());
        node.addChild(shapeDef());
        eat(TokenType.RIGHT_BRACE);
        return node;
    }

    /**
     * Parses an element type definition
     * elem_type_def -> "elem_type" "=" "int" | "float" | "string" | "bool"
     * 
     * @return The element type node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode elemTypeDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("ElementType", position);
        eat(TokenType.ELEM_TYPE);
        eat(TokenType.EQUALS);

        if (currentToken.getType() == TokenType.TYPE_LITERAL) {
            String value = currentToken.getValue();
            TokenType tokenType = currentToken.getType();
            eat(tokenType);
            node.setAttribute("value", value);
        } else {
            throw new Exception("Expected int, float, string, or bool, got " + currentToken.getType());
        }

        return node;
    }

    /**
     * Parses a shape definition
     * shape_def -> "shape" "{" dim_list "}"
     * 
     * @return The shape node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode shapeDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Shape", position);
        eat(TokenType.SHAPE);
        eat(TokenType.LEFT_BRACE);
        node.addChild(dimList());
        eat(TokenType.RIGHT_BRACE);
        return node;
    }

    /**
     * Parses a dimension list
     * dim_list -> "dim" "{" dim_def "}" dim_repeats
     * 
     * @return The dimension list node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode dimList() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("DimList", position);

        // Ensure there's at least one dimension
        if (currentToken.getType() == TokenType.DIM) {
            eat(TokenType.DIM);
            eat(TokenType.LEFT_BRACE);
            node.addChild(dimDef());
            eat(TokenType.RIGHT_BRACE);
        } else {
            throw new Exception("Syntax error: expected at least one dimension at position " + position);
        }

        // Handle additional dimensions
        while (currentToken.getType() == TokenType.DIM) {
            eat(TokenType.DIM);
            eat(TokenType.LEFT_BRACE);
            node.addChild(dimDef());
            eat(TokenType.RIGHT_BRACE);
        }

        return node;
    }

    /**
     * Parses a dimension definition
     * dim_def -> "dim_value" "=" INTEGER | "dim_param" "=" STRING
     * 
     * @return The dimension node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode dimDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Dim", position);

        if (currentToken.getType() == TokenType.DIM_VALUE) {
            eat(TokenType.DIM_VALUE);
            eat(TokenType.EQUALS);
            String value = currentToken.getValue();
            eat(TokenType.INTEGER);
            node.setAttribute("type", "value");
            node.setAttribute("value", value);
        } else if (currentToken.getType() == TokenType.DIM_PARAM) {
            eat(TokenType.DIM_PARAM);
            eat(TokenType.EQUALS);
            String value = currentToken.getValue();
            eat(TokenType.STRING);
            node.setAttribute("type", "param");
            node.setAttribute("value", value);
        } else {
            throw new Exception("Expected dim_value or dim_param, got " + currentToken.getType());
        }

        return node;
    }

    /**
     * Parses a tensor definition
     * tensor_def -> name_def data_type_def dims_def raw_data_def
     * 
     * @return The tensor node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode tensorDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Tensor", position);
        node.addChild(nameDef());
        node.addChild(dataTypeDef());
        node.addChild(dimsDef());
        node.addChild(rawDataDef());
        return node;
    }

    /**
     * Parses a data type definition
     * data_type_def -> "data_type" "=" "int" | "float" | "string" | "bool"
     * 
     * @return The data type node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode dataTypeDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("DataType", position);
        eat(TokenType.DATA_TYPE);
        eat(TokenType.EQUALS);

        if (currentToken.getType() == TokenType.TYPE_LITERAL) {
            String value = currentToken.getValue();
            TokenType tokenType = currentToken.getType();
            eat(tokenType);
            node.setAttribute("value", value);
        } else {
            throw new Exception("Expected int, float, string, or bool, got " + currentToken.getType());
        }

        return node;
    }

    /**
     * Parses a dimensions definition
     * dims_def -> "dims" "=" INTEGER dims_repeats
     * 
     * @return The dimensions node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode dimsDef() throws Exception {
        Position position = currentToken.getPosition();
        ASTNode node = new ASTNode("Dims", position);
        eat(TokenType.DIMS);
        eat(TokenType.EQUALS);

        // Ensure there's at least one dimension value
        if (currentToken.getType() == TokenType.INTEGER) {
            String value = currentToken.getValue();
            eat(TokenType.INTEGER);
            List<String> values = new ArrayList<>();
            values.add(value);
            node.setAttribute("values", values);
        } else {
            throw new Exception("Syntax error: expected at least one dimension value at position " + position);
        }

        // Handle additional dimension values
        while (currentToken.getType() == TokenType.INTEGER) {
            String value = currentToken.getValue();
            eat(TokenType.INTEGER);
            @SuppressWarnings("unchecked")
            List<String> valuesList = (List<String>)node.getAttributes().get("values");
            valuesList.add(value);        }

        return node;
    }

    /**
     * Parses a raw data definition
     * raw_data_def -> "raw_data" "=" BYTES
     * 
     * @return The raw data node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode rawDataDef() throws Exception {
        ASTNode node = new ASTNode("RawData");
        eat(TokenType.RAW_DATA);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.BYTES);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses an attribute list
     * attribute_list -> "attribute" "{" attribute_def "}" attribute_repeats
     * 
     * @return The attribute list node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode attributeList() throws Exception {
        ASTNode node = new ASTNode("AttributeList");

        while (currentToken.getType() == TokenType.ATTRIBUTE) {
            eat(TokenType.ATTRIBUTE);
            eat(TokenType.LEFT_BRACE);
            node.addChild(attributeDef());
            eat(TokenType.RIGHT_BRACE);
        }

        return node;
    }

    /**
     * Parses an attribute definition
     * attribute_def -> name_def value_def
     * 
     * @return The attribute node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode attributeDef() throws Exception {
        ASTNode node = new ASTNode("Attribute");
        node.addChild(nameDef());
        node.addChild(valueDef());
        return node;
    }

    /**
     * Parses a value definition
     * value_def -> "value" "=" STRING
     * 
     * @return The value node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode valueDef() throws Exception {
        ASTNode node = new ASTNode("Value");
        eat(TokenType.VALUE);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.STRING);
        node.setAttribute("value", value);
        return node;
    }

    /**
     * Parses an opset import definition
     * opset_import_def -> "opset_import" "{" domain_def version_def "}"
     * 
     * @return The opset import node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode opsetImportDef() throws Exception {
        ASTNode node = new ASTNode("OpsetImport");
        eat(TokenType.OPSET_IMPORT);
        eat(TokenType.LEFT_BRACE);
        node.addChild(domainDef());
        node.addChild(versionDef());
        eat(TokenType.RIGHT_BRACE);
        return node;
    }

    /**
     * Parses a version definition
     * version_def -> "version" "=" INTEGER
     * 
     * @return The version node
     * @throws Exception If a parsing error occurs
     */
    private ASTNode versionDef() throws Exception {
        ASTNode node = new ASTNode("Version");
        eat(TokenType.VERSION);
        eat(TokenType.EQUALS);
        String value = currentToken.getValue();
        eat(TokenType.INTEGER);
        node.setAttribute("value", value);
        return node;
    }
} 