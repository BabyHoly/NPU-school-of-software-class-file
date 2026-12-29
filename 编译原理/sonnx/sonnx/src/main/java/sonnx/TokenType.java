package sonnx;

/**
 * Token types for S-ONNX language
 */
public enum TokenType {
    // 特殊标记
    EOF,                // 文件结束
    IDENTIFIER,        // 标识符
    TYPE_LITERAL,      // 类型字面量 (int, float, string, bool)

    // 字面量
    INTEGER,           // 整数
    STRING,            // 字符串
    BYTES,            // 字节序列

    // 分隔符
    LEFT_BRACE,        // {
    RIGHT_BRACE,       // }
    LEFT_BRACKET,      // [
    RIGHT_BRACKET,     // ]
    COMMA,            // ,
    EQUALS,           // =

    // 关键字
    MODEL_PROTO,      // ModelProto
    IR_VERSION,       // ir_version
    PRODUCER_NAME,    // producer_name
    PRODUCER_VERSION, // producer_version
    DOMAIN,          // domain
    MODEL_VERSION,    // model_version
    DOC_STRING,      // doc_string
    GRAPH,           // graph
    NODE,            // node
    INPUT,           // input
    OUTPUT,          // output
    INITIALIZER,     // initializer
    NAME,            // name
    OP_TYPE,         // op_type
    ATTRIBUTE,       // attribute
    VALUE,           // value
    TYPE,            // type
    TENSOR_TYPE,     // tensor_type
    ELEM_TYPE,       // elem_type
    SHAPE,           // shape
    DIM,             // dim
    DIM_VALUE,       // dim_value
    DIM_PARAM,       // dim_param
    DATA_TYPE,       // data_type
    DIMS,            // dims
    RAW_DATA,        // raw_data
    OPSET_IMPORT,    // opset_import
    VERSION          // version
} 