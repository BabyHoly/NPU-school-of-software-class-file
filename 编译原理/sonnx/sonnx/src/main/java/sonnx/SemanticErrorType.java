package sonnx;

/**
 * Types of semantic errors in S-ONNX
 */
public enum SemanticErrorType {
    /** 命名冲突 */
    NAME_CONFLICT,
    
    /** 未定义引用 */
    UNDEFINED_USAGE,
    
    /** 类型不匹配 */
    TYPE_MISMATCH
} 