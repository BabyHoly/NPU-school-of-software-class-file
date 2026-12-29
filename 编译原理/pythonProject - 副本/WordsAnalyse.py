import re
from enum import Enum, auto
from typing import List, Tuple, Optional, Union


# 定义Token类型
class TokenType(Enum):
    # 关键字
    DIM_PARAM = auto()
    MODEL_PROTO = auto()
    GRAPH = auto()
    NAME = auto()
    NODE = auto()
    INPUT = auto()
    OUTPUT = auto()
    OP_TYPE = auto()
    ATTRIBUTE = auto()
    INITIALIZER = auto()
    DOC_STRING = auto()
    DOMAIN = auto()
    MODEL_VERSION = auto()
    PRODUCER_NAME = auto()
    PRODUCER_VERSION = auto()
    TYPE = auto()
    TENSOR_TYPE = auto()
    IR_VERSION = auto()
    ELEM_TYPE = auto()
    SHAPE = auto()
    DIM = auto()
    DIMS = auto()
    RAW_DATA = auto()
    OPSET_IMPORT = auto()
    DIM_VALUE = auto()
    DATA_TYPE = auto()
    VERSION = auto()
    VALUE = auto()
    INT = auto()
    FLOAT = auto()
    STRING_TYPE = auto()  # 避免与STRING token冲突
    BOOL = auto()

    # 专用符号
    LBRACKET = auto()  # [
    RBRACKET = auto()  # ]
    LBRACE = auto()  # {
    RBRACE = auto()  # }
    COMMA = auto()  # ,
    EQUAL = auto()  # =

    # 常量
    INTEGER = auto()
    STRING = auto()
    BYTES = auto()
    
    # 文件结束
    EOF = auto()


# Token类表示一个词法单元
class Token:
    def __init__(self, type: TokenType, value: str, position: Tuple[int, int]):
        self.type = type
        self.value = value
        self.position = position  # (行号, 列号)

    def __str__(self):
        return f"Token({self.type}, '{self.value}', pos={self.position})"

    def __repr__(self):
        return self.__str__()


# 词法分析器
class Lexer:
    def __init__(self, input_text: str):
        self.input = input_text
        self.position = 0
        self.line = 1
        self.column = 1
        self.tokens = []
        self.keywords = {
            'modelproto': TokenType.MODEL_PROTO,
            'graph': TokenType.GRAPH,
            'name': TokenType.NAME,
            'node': TokenType.NODE,
            'input': TokenType.INPUT,
            'output': TokenType.OUTPUT,
            'op_type': TokenType.OP_TYPE,
            'attribute': TokenType.ATTRIBUTE,
            'initializer': TokenType.INITIALIZER,
            'doc_string': TokenType.DOC_STRING,
            'domain': TokenType.DOMAIN,
            'model_version': TokenType.MODEL_VERSION,
            'producer_name': TokenType.PRODUCER_NAME,
            'producer_version': TokenType.PRODUCER_VERSION,
            'type': TokenType.TYPE,
            'tensor_type': TokenType.TENSOR_TYPE,
            'ir_version': TokenType.IR_VERSION,
            'elem_type': TokenType.ELEM_TYPE,
            'shape': TokenType.SHAPE,
            'dim': TokenType.DIM,
            'dims': TokenType.DIMS,
            'raw_data': TokenType.RAW_DATA,
            'opset_import': TokenType.OPSET_IMPORT,
            'dim_value': TokenType.DIM_VALUE,
            'data_type': TokenType.DATA_TYPE,
            'version': TokenType.VERSION,
            'value': TokenType.VALUE,
            'int': TokenType.INT,
            'float': TokenType.FLOAT,
            'string': TokenType.STRING_TYPE,
            'bool': TokenType.BOOL,
        }
        
        # 编译正则表达式模式
        self.patterns = [
            (TokenType.LBRACKET, r'\['),
            (TokenType.RBRACKET, r'\]'),
            (TokenType.LBRACE, r'\{'),
            (TokenType.RBRACE, r'\}'),
            (TokenType.COMMA, r','),
            (TokenType.EQUAL, r'='),
            (TokenType.BYTES, r'[0-9A-Fa-f]+b'),
            (TokenType.INTEGER, r'(0|[1-9][0-9]*)(l|L)?'),
            (TokenType.STRING, r'"(\\(b|t|n|f|r|"|\'|\\)|[^"\\])*"'),
        ]

        # 预编译正则表达式
        self.regex_patterns = [(token_type, re.compile(pattern)) for token_type, pattern in self.patterns]

    def get_next_token(self) -> Token:
        # 如果已经分析过token，直接返回
        if self.tokens:
            return self.tokens.pop(0)

        # 跳过空白字符
        self._skip_whitespace()

        # 检查是否到达文件末尾
        if self.position >= len(self.input):
            return Token(TokenType.EOF, '', (self.line, self.column))

        # 记录当前位置用于生成token位置信息
        current_line = self.line
        current_column = self.column
        
        # 尝试匹配各种token类型
        current_text = self.input[self.position:]

        # 首先检查关键字和标识符
        match = re.match(r'[a-zA-Z_][a-zA-Z0-9_]*', current_text)
        if match:
            value = match.group(0).lower()
            start_pos = self.position
            self.position += len(value)
            self.column += len(value)

            # 检查是否是关键字
            if value in self.keywords:
                token_type = self.keywords[value]
                return Token(token_type, value, (current_line, current_column))
            else:
                # 这里应该报错，因为S-ONNX没有普通标识符
                raise Exception(f"Unexpected identifier '{value}' at position {current_line}:{current_column}")

        # 尝试匹配其他token类型
        for token_type, pattern in self.regex_patterns:
            match = pattern.match(current_text)
            if match:
                value = match.group(0)
                self.position += len(value)
                self.column += len(value)
                return Token(token_type, value, (current_line, current_column))

        # 如果没有匹配到任何token，报错
        raise Exception(f"Invalid character '{current_text[0]}' at position {current_line}:{current_column}")

    def _skip_whitespace(self):
        """跳过空白字符"""
        while self.position < len(self.input):
            char = self.input[self.position]
            if char.isspace():
                if char == '\n':
                    self.line += 1
                    self.column = 1
                else:
                    self.column += 1
                self.position += 1
            else:
                break

    def tokenize(self) -> List[Token]:
        tokens = []
        while True:
            token = self.get_next_token()
            tokens.append(token)
            if token.type == TokenType.EOF:
                break
        return tokens


# 抽象语法树节点基类
class ASTNode:
    def __init__(self, node_type: str, position: Tuple[int, int] = (1, 1)):
        self.node_type = node_type
        self.children = []
        self.attributes = {}
        self.position = position  # 添加位置信息

    def add_child(self, child: 'ASTNode'):
        self.children.append(child)

    def set_attribute(self, key: str, value: any):
        self.attributes[key] = value

    def __str__(self):
        return f"{self.node_type}: {self.attributes}"

    def __repr__(self):
        return self.__str__()

    def format_tree(self, level: int = 0, is_last: bool = True) -> str:
        """
        生成结构化的树状图，使用ASCII字符表示连接线
        """
        # 计算前缀：根据层级和是否为最后一个子节点生成连接线
        prefix = ""
        for i in range(level - 1):
            prefix += "│  "
        if level > 0:
            prefix += "└── " if is_last else "├── "

        # 节点表示
        node_repr = f"{self.node_type}"
        if self.attributes:
            # 简化属性显示，避免过长
            attrs = ", ".join([f"{k}={v}" for k, v in self.attributes.items()])
            if len(attrs) > 50:
                attrs = attrs[:47] + "..."
            node_repr += f": {attrs}"

        result = f"{prefix}{node_repr}\n"

        # 处理子节点
        for i, child in enumerate(self.children):
            is_last_child = (i == len(self.children) - 1)
            result += child.format_tree(level + 1, is_last_child)

        return result


# 语法分析器
class Parser:
    def __init__(self, lexer: Lexer):
        self.lexer = lexer
        self.current_token = self.lexer.get_next_token()

    def eat(self, token_type: TokenType):
        if self.current_token.type == token_type:
            self.current_token = self.lexer.get_next_token()
        else:
            raise Exception(
                f"Syntax error: expected {token_type}, got {self.current_token.type} at position {self.current_token.position}")

    def parse(self) -> ASTNode:
        return self.model()

    def model(self) -> ASTNode:
        """
        model -> "ModelProto" "{" model_body_def "}"
        """
        position = self.current_token.position
        node = ASTNode("Model", position)
        self.eat(TokenType.MODEL_PROTO)
        self.eat(TokenType.LBRACE)
        node.add_child(self.model_body_def())
        self.eat(TokenType.RBRACE)
        return node

    def model_body_def(self) -> ASTNode:
        """
        model_body_def -> ir_version_def producer_name_def producer_version_def domain_def
                          model_version_def doc_string_def graph_def opset_import_def
        """
        position = self.current_token.position
        node = ASTNode("ModelBody", position)
        node.add_child(self.ir_version_def())
        node.add_child(self.producer_name_def())
        node.add_child(self.producer_version_def())
        node.add_child(self.domain_def())
        node.add_child(self.model_version_def())
        node.add_child(self.doc_string_def())
        node.add_child(self.graph_def())
        node.add_child(self.opset_import_def())
        return node

    def ir_version_def(self) -> ASTNode:
        """
        ir_version_def -> "ir_version" "=" INTEGER
        """
        position = self.current_token.position
        node = ASTNode("IRVersion", position)
        self.eat(TokenType.IR_VERSION)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.INTEGER)
        node.set_attribute("value", value)
        return node

    def producer_name_def(self) -> ASTNode:
        """
        producer_name_def -> "producer_name" "=" STRING
        """
        position = self.current_token.position
        node = ASTNode("ProducerName", position)
        self.eat(TokenType.PRODUCER_NAME)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def producer_version_def(self) -> ASTNode:
        """
        producer_version_def -> "producer_version" "=" STRING
        """
        position = self.current_token.position
        node = ASTNode("ProducerVersion", position)
        self.eat(TokenType.PRODUCER_VERSION)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def domain_def(self) -> ASTNode:
        """
        domain_def -> "domain" "=" STRING
        """
        position = self.current_token.position
        node = ASTNode("Domain", position)
        self.eat(TokenType.DOMAIN)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def model_version_def(self) -> ASTNode:
        """
        model_version_def -> "model_version" "=" INTEGER
        """
        position = self.current_token.position
        node = ASTNode("ModelVersion", position)
        self.eat(TokenType.MODEL_VERSION)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.INTEGER)
        node.set_attribute("value", value)
        return node

    def doc_string_def(self) -> ASTNode:
        """
        doc_string_def -> "doc_string" "=" STRING
        """
        position = self.current_token.position
        node = ASTNode("DocString", position)
        self.eat(TokenType.DOC_STRING)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def graph_def(self) -> ASTNode:
        """
        graph_def -> "graph" "{" graph_body_def "}"
        """
        position = self.current_token.position
        node = ASTNode("Graph", position)
        self.eat(TokenType.GRAPH)
        self.eat(TokenType.LBRACE)
        node.add_child(self.graph_body_def())
        self.eat(TokenType.RBRACE)
        return node

    def graph_body_def(self) -> ASTNode:
        """
        graph_body_def -> name_def node_list input_list output_list initializer_list?
        """
        position = self.current_token.position
        node = ASTNode("GraphBody", position)
        node.add_child(self.name_def())
        node.add_child(self.node_list())
        node.add_child(self.input_list())
        node.add_child(self.output_list())

        # initializer_list是可选的
        if self.current_token.type == TokenType.INITIALIZER:
            node.add_child(self.initializer_list())

        return node

    def name_def(self) -> ASTNode:
        """
        name_def -> "name" "=" STRING
        """
        position = self.current_token.position
        node = ASTNode("Name", position)
        self.eat(TokenType.NAME)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def node_list(self) -> ASTNode:
        """
        node_list -> "node" "{" node_def "}" node_repeats
        """
        position = self.current_token.position
        node = ASTNode("NodeList", position)

        while self.current_token.type == TokenType.NODE:
            self.eat(TokenType.NODE)
            self.eat(TokenType.LBRACE)
            node.add_child(self.node_def())
            self.eat(TokenType.RBRACE)

        return node

    def node_def(self) -> ASTNode:
        """
        node_def -> op_type_def name_def (input_list | input_arr) (output_list | output_arr) attribute_list?
        """
        # 保存当前token的位置信息
        position = self.current_token.position
        node = ASTNode("Node", position)
        node.add_child(self.op_type_def())
        node.add_child(self.name_def())

        # 处理input
        if self.current_token.type == TokenType.INPUT:
            input_position = self.current_token.position
            self.eat(TokenType.INPUT)
            if self.current_token.type == TokenType.LBRACE:
                self.eat(TokenType.LBRACE)
                node.add_child(self.input_list())
                self.eat(TokenType.RBRACE)
            else:
                input_node = self.input_arr()
                # 设置位置信息
                input_node.position = input_position
                node.add_child(input_node)

        # 处理output
        if self.current_token.type == TokenType.OUTPUT:
            output_position = self.current_token.position
            self.eat(TokenType.OUTPUT)
            if self.current_token.type == TokenType.LBRACE:
                self.eat(TokenType.LBRACE)
                node.add_child(self.output_list())
                self.eat(TokenType.RBRACE)
            else:
                output_node = self.output_arr()
                # 设置位置信息
                output_node.position = output_position
                node.add_child(output_node)

        # 处理可选的attribute_list
        if self.current_token.type == TokenType.ATTRIBUTE:
            node.add_child(self.attribute_list())

        return node

    def op_type_def(self) -> ASTNode:
        """
        op_type_def -> "op_type" "=" STRING
        """
        node = ASTNode("OpType")
        self.eat(TokenType.OP_TYPE)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def input_arr(self) -> ASTNode:
        """
        input_arr -> "input" "=" "[" STRING id_repeats "]"
        """
        # 保存当前token的位置信息
        position = self.current_token.position
        node = ASTNode("InputArray", position)
        self.eat(TokenType.EQUAL)
        self.eat(TokenType.LBRACKET)

        # 至少有一个STRING
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("values", [value])

        # 处理可能的多个STRING
        while self.current_token.type == TokenType.COMMA:
            self.eat(TokenType.COMMA)
            value = self.current_token.value
            self.eat(TokenType.STRING)
            node.attributes["values"].append(value)

        self.eat(TokenType.RBRACKET)
        return node

    def output_arr(self) -> ASTNode:
        """
        output_arr -> "output" "=" "[" STRING id_repeats "]"
        """
        # 保存当前token的位置信息
        position = self.current_token.position
        node = ASTNode("OutputArray", position)

        self.eat(TokenType.EQUAL)
        self.eat(TokenType.LBRACKET)

        # 至少有一个STRING
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("values", [value])

        # 处理可能的多个STRING
        while self.current_token.type == TokenType.COMMA:
            self.eat(TokenType.COMMA)
            value = self.current_token.value
            self.eat(TokenType.STRING)
            node.attributes["values"].append(value)

        self.eat(TokenType.RBRACKET)
        return node

    def input_list(self) -> ASTNode:
        """
        input_list -> "input" "{" value_info_def "}" input_repeats
        """
        position = self.current_token.position
        node = ASTNode("InputList", position)

        # Ensure there's at least one input
        if self.current_token.type == TokenType.INPUT:
            self.eat(TokenType.INPUT)
            self.eat(TokenType.LBRACE)
            node.add_child(self.value_info_def())
            self.eat(TokenType.RBRACE)
        else:
            raise Exception(f"Syntax error: expected at least one input at position {position}")
        
        # Handle additional inputs
        while self.current_token.type == TokenType.INPUT:
            self.eat(TokenType.INPUT)
            self.eat(TokenType.LBRACE)
            node.add_child(self.value_info_def())
            self.eat(TokenType.RBRACE)

        return node

    def output_list(self) -> ASTNode:
        """
        output_list -> "output" "{" value_info_def "}" output_repeats
        """
        position = self.current_token.position
        node = ASTNode("OutputList", position)

        # Ensure there's at least one output
        if self.current_token.type == TokenType.OUTPUT:
            self.eat(TokenType.OUTPUT)
            self.eat(TokenType.LBRACE)
            node.add_child(self.value_info_def())
            self.eat(TokenType.RBRACE)
        else:
            raise Exception(f"Syntax error: expected at least one output at position {position}")
        
        # Handle additional outputs
        while self.current_token.type == TokenType.OUTPUT:
            self.eat(TokenType.OUTPUT)
            self.eat(TokenType.LBRACE)
            node.add_child(self.value_info_def())
            self.eat(TokenType.RBRACE)

        return node

    def initializer_list(self) -> ASTNode:
        """
        initializer_list -> "initializer" "{" tensor_def "}" initializer_repeats
        """
        position = self.current_token.position
        node = ASTNode("InitializerList", position)

        while self.current_token.type == TokenType.INITIALIZER:
            self.eat(TokenType.INITIALIZER)
            self.eat(TokenType.LBRACE)
            node.add_child(self.tensor_def())
            self.eat(TokenType.RBRACE)

        return node

    def value_info_def(self) -> ASTNode:
        """
        value_info_def -> name_def type_def
        """
        position = self.current_token.position
        node = ASTNode("ValueInfo", position)
        node.add_child(self.name_def())
        node.add_child(self.type_def())
        return node

    def type_def(self) -> ASTNode:
        """
        type_def -> "type" "{" tensor_type_def "}"
        """
        position = self.current_token.position
        node = ASTNode("Type", position)
        self.eat(TokenType.TYPE)
        self.eat(TokenType.LBRACE)
        node.add_child(self.tensor_type_def())
        self.eat(TokenType.RBRACE)
        return node

    def tensor_type_def(self) -> ASTNode:
        """
        tensor_type_def -> "tensor_type" "{" elem_type_def shape_def "}"
        """
        position = self.current_token.position
        node = ASTNode("TensorType", position)
        self.eat(TokenType.TENSOR_TYPE)
        self.eat(TokenType.LBRACE)
        node.add_child(self.elem_type_def())
        node.add_child(self.shape_def())
        self.eat(TokenType.RBRACE)
        return node

    def elem_type_def(self) -> ASTNode:
        """
        elem_type_def -> "elem_type" "=" "int" | "float" | "string" | "bool"
        """
        position = self.current_token.position
        node = ASTNode("ElementType", position)
        self.eat(TokenType.ELEM_TYPE)
        self.eat(TokenType.EQUAL)

        if self.current_token.type in [TokenType.INT, TokenType.FLOAT, TokenType.STRING_TYPE, TokenType.BOOL]:
            value = self.current_token.value
            token_type = self.current_token.type
            self.eat(token_type)
            node.set_attribute("value", value)
        else:
            raise Exception(f"Expected int, float, string, or bool, got {self.current_token.type}")

        return node

    def shape_def(self) -> ASTNode:
        """
        shape_def -> "shape" "{" dim_list "}"
        """
        position = self.current_token.position
        node = ASTNode("Shape", position)
        self.eat(TokenType.SHAPE)
        self.eat(TokenType.LBRACE)
        node.add_child(self.dim_list())
        self.eat(TokenType.RBRACE)
        return node

    def dim_list(self) -> ASTNode:
        """
        dim_list -> "dim" "{" dim_def "}" dim_repeats
        """
        position = self.current_token.position
        node = ASTNode("DimList", position)

        # Ensure there's at least one dimension
        if self.current_token.type == TokenType.DIM:
            self.eat(TokenType.DIM)
            self.eat(TokenType.LBRACE)
            node.add_child(self.dim_def())
            self.eat(TokenType.RBRACE)
        else:
            raise Exception(f"Syntax error: expected at least one dimension at position {position}")
        
        # Handle additional dimensions
        while self.current_token.type == TokenType.DIM:
            self.eat(TokenType.DIM)
            self.eat(TokenType.LBRACE)
            node.add_child(self.dim_def())
            self.eat(TokenType.RBRACE)

        return node

    def dim_def(self) -> ASTNode:
        """
        dim_def -> "dim_value" "=" INTEGER | "dim_param" "=" STRING
        """
        position = self.current_token.position
        node = ASTNode("Dim", position)

        if self.current_token.type == TokenType.DIM_VALUE:
            self.eat(TokenType.DIM_VALUE)
            self.eat(TokenType.EQUAL)
            value = self.current_token.value
            self.eat(TokenType.INTEGER)
            node.set_attribute("type", "value")
            node.set_attribute("value", value)
        elif self.current_token.type == TokenType.DIM_PARAM:
            self.eat(TokenType.DIM_PARAM)
            self.eat(TokenType.EQUAL)
            value = self.current_token.value
            self.eat(TokenType.STRING)
            node.set_attribute("type", "param")
            node.set_attribute("value", value)
        else:
            raise Exception(f"Expected dim_value or dim_param, got {self.current_token.type}")

        return node

    def tensor_def(self) -> ASTNode:
        """
        tensor_def -> name_def data_type_def dims_def raw_data_def
        """
        position = self.current_token.position
        node = ASTNode("Tensor", position)
        node.add_child(self.name_def())
        node.add_child(self.data_type_def())
        node.add_child(self.dims_def())
        node.add_child(self.raw_data_def())
        return node

    def data_type_def(self) -> ASTNode:
        """
        data_type_def -> "data_type" "=" "int" | "float" | "string" | "bool"
        """
        position = self.current_token.position
        node = ASTNode("DataType", position)
        self.eat(TokenType.DATA_TYPE)
        self.eat(TokenType.EQUAL)

        if self.current_token.type in [TokenType.INT, TokenType.FLOAT, TokenType.STRING_TYPE, TokenType.BOOL]:
            value = self.current_token.value
            token_type = self.current_token.type
            self.eat(token_type)
            node.set_attribute("value", value)
        else:
            raise Exception(f"Expected int, float, string, or bool, got {self.current_token.type}")

        return node

    def dims_def(self) -> ASTNode:
        """
        dims_def -> "dims" "=" INTEGER dims_repeats
        """
        position = self.current_token.position
        node = ASTNode("Dims", position)
        self.eat(TokenType.DIMS)
        self.eat(TokenType.EQUAL)

        # Ensure there's at least one dimension value
        if self.current_token.type == TokenType.INTEGER:
            value = self.current_token.value
            self.eat(TokenType.INTEGER)
            node.set_attribute("values", [value])
        else:
            raise Exception(f"Syntax error: expected at least one dimension value at position {position}")
        
        # Handle additional dimension values
        while self.current_token.type == TokenType.INTEGER:
            value = self.current_token.value
            self.eat(TokenType.INTEGER)
            node.attributes["values"].append(value)

        return node

    def raw_data_def(self) -> ASTNode:
        """
        raw_data_def -> "raw_data" "=" BYTES
        """
        node = ASTNode("RawData")
        self.eat(TokenType.RAW_DATA)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.BYTES)
        node.set_attribute("value", value)
        return node

    def attribute_list(self) -> ASTNode:
        """
        attribute_list -> "attribute" "{" attribute_def "}" attribute_repeats
        """
        node = ASTNode("AttributeList")

        while self.current_token.type == TokenType.ATTRIBUTE:
            self.eat(TokenType.ATTRIBUTE)
            self.eat(TokenType.LBRACE)
            node.add_child(self.attribute_def())
            self.eat(TokenType.RBRACE)

        return node

    def attribute_def(self) -> ASTNode:
        """
        attribute_def -> name_def value_def
        """
        node = ASTNode("Attribute")
        node.add_child(self.name_def())
        node.add_child(self.value_def())
        return node

    def value_def(self) -> ASTNode:
        """
        value_def -> "value" "=" STRING
        """
        node = ASTNode("Value")
        self.eat(TokenType.VALUE)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.STRING)
        node.set_attribute("value", value)
        return node

    def opset_import_def(self) -> ASTNode:
        """
        opset_import_def -> "opset_import" "{" domain_def version_def "}"
        """
        node = ASTNode("OpsetImport")
        self.eat(TokenType.OPSET_IMPORT)
        self.eat(TokenType.LBRACE)
        node.add_child(self.domain_def())
        node.add_child(self.version_def())
        self.eat(TokenType.RBRACE)
        return node

    def version_def(self) -> ASTNode:
        """
        version_def -> "version" "=" INTEGER
        """
        node = ASTNode("Version")
        self.eat(TokenType.VERSION)
        self.eat(TokenType.EQUAL)
        value = self.current_token.value
        self.eat(TokenType.INTEGER)
        node.set_attribute("value", value)
        return node


# 测试函数
def test_compiler():
    # 这里应该提供一个有效的S-ONNX文件路径
    file_path = "test4.txt"
    lexer = Lexer(file_path)
    parser = Parser(lexer)
    ast = parser.parse()

    if ast:
        print("抽象语法树:")
        print(ast.format_tree())
    else:
        print("编译失败")


if __name__ == "__main__":
    test_compiler()