from WordsAnalyse import *
from typing import List, Dict, Tuple, Set, Optional
from enum import Enum, auto
import os

# Define SemanticErrorType enum
class SemanticErrorType(Enum):
    NAME_CONFLICT = auto()    # 命名冲突
    UNDEFINED_USAGE = auto()  # 未定义引用
    TYPE_MISMATCH = auto()    # 类型不匹配

# Define SemanticError class
class SemanticError(Exception):
    """语义分析错误"""
    def __init__(self, error_type: SemanticErrorType, message: str, position: Tuple[int, int] = (0, 0), 
                 file_name: str = "", code_snippet: str = ""):
        self.error_type = error_type
        self.message = message
        self.position = position  # (行号, 列号)
        self.file_name = file_name
        self.code_snippet = code_snippet
        super().__init__(self.message)
    
    def __str__(self) -> str:
        """格式化错误信息"""
        error_type_str = {
            SemanticErrorType.NAME_CONFLICT: "命名冲突",
            SemanticErrorType.UNDEFINED_USAGE: "未定义引用",
            SemanticErrorType.TYPE_MISMATCH: "类型不匹配"
        }.get(self.error_type, "语义错误")
        
        location = ""
        if self.file_name:
            location += f"文件: {self.file_name}"
        if self.position != (0, 0):
            location += f", 第{self.position[0]}行, 第{self.position[1]}列"
        
        result = f"{self.message}"
        if location:
            result += f"\n{location}"
        if self.code_snippet:
            result += f"\n {self.code_snippet}"
        
        return result

# Semantic analyzer
class SemanticAnalyzer:
    def __init__(self):
        self.defined_symbols: Dict[str, Dict] = {}
        self.used_symbols: Dict[str, List[Tuple[int, int]]] = {}
        self.errors: List[SemanticError] = []
        self.source_code = None
        self.source_file = None
    
    def analyze(self, ast: ASTNode, source_file: str = None) -> List[SemanticError]:
        """Analyze AST for semantic errors"""
        self.defined_symbols = {}
        self.used_symbols = {}
        self.errors = []
        self.source_file = source_file
        
        # 如果提供了源文件，读取源代码
        if source_file and os.path.exists(source_file):
            try:
                with open(source_file, 'r', encoding='utf-8') as f:
                    self.source_code = f.readlines()
            except Exception:
                self.source_code = None
        
        # First pass: collect all defined symbols
        self._collect_defined_symbols(ast)
        
        # Second pass: check for undefined usages and type mismatches
        self._check_references(ast)
        
        return self.errors
    
    def _collect_defined_symbols(self, node: ASTNode):
        """Collect all defined symbols (node names, tensor names, etc.)"""
        if node.node_type == "Node":
            # Collect node name
            name = self._get_node_name(node)
            if name:
                if name in self.defined_symbols and self.defined_symbols[name]['type'] == 'node':
                    # Get accurate position from the Name child node
                    name_node = next((child for child in node.children if child.node_type == "Name"), None)
                    position = name_node.position if name_node and hasattr(name_node, 'position') else node.position if hasattr(node, 'position') else (0, 0)
                    
                    # 获取之前定义的位置
                    prev_node = self.defined_symbols[name]['node']
                    prev_position = (0, 0)
                    if hasattr(prev_node, 'position'):
                        prev_position = prev_node.position
                    prev_name_node = next((child for child in prev_node.children if child.node_type == "Name"), None)
                    if prev_name_node and hasattr(prev_name_node, 'position'):
                        prev_position = prev_name_node.position
                    
                    self.errors.append(SemanticError(
                        SemanticErrorType.NAME_CONFLICT,
                        f"Duplicate node name: {name} (previously defined at line {prev_position[0]}, column {prev_position[1]})",
                        position,
                        self.source_file if self.source_file else "",
                        self._get_code_snippet(position)
                    ))
                else:
                    self.defined_symbols[name] = {
                        'type': 'node',
                        'node': node,
                        'outputs': self._get_node_outputs(node)
                    }
                
                # Collect output tensors
                outputs = self._get_node_outputs(node)
                for output in outputs:
                    # 只有当输出张量名已经被定义为张量时才报错，并且不是由同一个节点定义的
                    if output in self.defined_symbols and self.defined_symbols[output]['type'] == 'tensor':
                        # 检查是否是不同节点定义的相同输出名
                        defining_node = self.defined_symbols[output]['node']
                        if defining_node != node:
                            # Get accurate position from the OutputArray child node
                            output_array_node = next((child for child in node.children if child.node_type == "OutputArray"), None)
                            position = output_array_node.position if output_array_node and hasattr(output_array_node, 'position') else node.position if hasattr(node, 'position') else (0, 0)
                            
                            # 获取之前定义的位置
                            prev_position = (0, 0)
                            if hasattr(defining_node, 'position'):
                                prev_position = defining_node.position
                            # 尝试获取更精确的位置
                            if defining_node.node_type == "Node":
                                prev_output_array = next((child for child in defining_node.children if child.node_type == "OutputArray"), None)
                                if prev_output_array and hasattr(prev_output_array, 'position'):
                                    prev_position = prev_output_array.position
                            elif defining_node.node_type == "ValueInfo" or defining_node.node_type == "Tensor":
                                prev_name_node = next((child for child in defining_node.children if child.node_type == "Name"), None)
                                if prev_name_node and hasattr(prev_name_node, 'position'):
                                    prev_position = prev_name_node.position
                            
                            self.errors.append(SemanticError(
                                SemanticErrorType.NAME_CONFLICT,
                                f"Duplicate tensor name: {output} (previously defined at line {prev_position[0]}, column {prev_position[1]})",
                                position,
                                self.source_file if self.source_file else "",
                                self._get_code_snippet(position)
                            ))
                    else:
                        self.defined_symbols[output] = {
                            'type': 'tensor',
                            'node': node,
                            'data_type': self._infer_output_type(node, output)
                        }
        
        elif node.node_type == "ValueInfo":
            # Collect input/output tensor info
            name = self._get_value_info_name(node)
            if name:
                # 检查是否已经由节点定义了这个张量
                if name in self.defined_symbols:
                    # 如果已经被定义为张量，并且不是由ValueInfo定义的，则不报错
                    # 因为这可能是正常的情况（一个节点的输出被声明为图的输出）
                    if self.defined_symbols[name]['type'] == 'tensor' and self.defined_symbols[name]['node'].node_type != "ValueInfo":
                        # 这是正常的，不需要报错
                        pass
                    else:
                        # Get accurate position from the Name child node
                        name_node = next((child for child in node.children if child.node_type == "Name"), None)
                        position = name_node.position if name_node and hasattr(name_node, 'position') else node.position if hasattr(node, 'position') else (0, 0)
                        
                        # 获取之前定义的位置
                        prev_node = self.defined_symbols[name]['node']
                        prev_position = (0, 0)
                        if hasattr(prev_node, 'position'):
                            prev_position = prev_node.position
                        prev_name_node = next((child for child in prev_node.children if child.node_type == "Name"), None)
                        if prev_name_node and hasattr(prev_name_node, 'position'):
                            prev_position = prev_name_node.position
                        
                        self.errors.append(SemanticError(
                            SemanticErrorType.NAME_CONFLICT,
                            f"Duplicate tensor name: {name} (previously defined at line {prev_position[0]}, column {prev_position[1]})",
                            position,
                            self.source_file if self.source_file else "",
                            self._get_code_snippet(position)
                        ))
                else:
                    self.defined_symbols[name] = {
                        'type': 'tensor',
                        'node': node,
                        'data_type': self._get_value_info_type(node)
                    }
        
        elif node.node_type == "Tensor":
            # Collect initializer info
            name = self._get_tensor_name(node)
            if name:
                if name in self.defined_symbols:
                    # Get accurate position from the Name child node
                    name_node = next((child for child in node.children if child.node_type == "Name"), None)
                    position = name_node.position if name_node and hasattr(name_node, 'position') else node.position if hasattr(node, 'position') else (0, 0)
                    
                    # 获取之前定义的位置
                    prev_node = self.defined_symbols[name]['node']
                    prev_position = (0, 0)
                    if hasattr(prev_node, 'position'):
                        prev_position = prev_node.position
                    prev_name_node = next((child for child in prev_node.children if child.node_type == "Name"), None)
                    if prev_name_node and hasattr(prev_name_node, 'position'):
                        prev_position = prev_name_node.position
                    
                    self.errors.append(SemanticError(
                        SemanticErrorType.NAME_CONFLICT,
                        f"Duplicate tensor name: {name} (previously defined at line {prev_position[0]}, column {prev_position[1]})",
                        position,
                        self.source_file if self.source_file else "",
                        self._get_code_snippet(position)
                    ))
                else:
                    self.defined_symbols[name] = {
                        'type': 'initializer',
                        'node': node,
                        'data_type': self._get_tensor_data_type(node)
                    }
        
        # Recursively process children
        for child in node.children:
            self._collect_defined_symbols(child)
    
    def _check_references(self, node: ASTNode):
        """Check for undefined references and type mismatches"""
        if node.node_type == "Node":
            # Check input tensors
            inputs = self._get_node_inputs(node)
            for input_name in inputs:
                if input_name not in self.defined_symbols:
                    # 获取更精确的输入引用位置
                    position = (0, 0)
                    input_array_node = next((child for child in node.children if child.node_type == "InputArray"), None)
                    
                    if input_array_node and hasattr(input_array_node, 'position'):
                        position = input_array_node.position
                    elif hasattr(node, 'position'):
                        position = node.position
                    
                    # 尝试获取更具体的位置，如果可能的话
                    if input_array_node:
                        # 尝试找到具体的值在输入数组中的位置
                        values = input_array_node.attributes.get("values", [])
                        if hasattr(input_array_node, 'value_positions') and input_name in [v.strip('"') for v in values]:
                            # 如果有value_positions属性，使用它来获取更精确的位置
                            idx = [v.strip('"') for v in values].index(input_name)
                            if idx < len(input_array_node.value_positions):
                                position = input_array_node.value_positions[idx]
                    
                    self.errors.append(SemanticError(
                        SemanticErrorType.UNDEFINED_USAGE,
                        f"Undefined tensor: {input_name}",
                        position,
                        self.source_file if self.source_file else "",
                        self._get_code_snippet(position)
                    ))
                else:
                    pass
        
        # Recursively process children
        for child in node.children:
            self._check_references(child)
    
    def _get_node_name(self, node: ASTNode) -> str:
        """Get the name of a node"""
        for child in node.children:
            if child.node_type == "Name":
                return child.attributes.get("value", "").strip('"')
        return ""
    
    def _get_node_inputs(self, node: ASTNode) -> List[str]:
        """Get input tensor names of a node"""
        inputs = []
        for child in node.children:
            if child.node_type == "InputArray":
                values = child.attributes.get("values", [])
                inputs.extend([v.strip('"') for v in values])
        return inputs
    
    def _get_node_outputs(self, node: ASTNode) -> List[str]:
        """Get output tensor names of a node"""
        outputs = []
        for child in node.children:
            if child.node_type == "OutputArray":
                values = child.attributes.get("values", [])
                outputs.extend([v.strip('"') for v in values])
        return outputs
    
    def _get_value_info_name(self, node: ASTNode) -> str:
        """Get the name from a ValueInfo node"""
        for child in node.children:
            if child.node_type == "Name":
                return child.attributes.get("value", "").strip('"')
        return ""
    
    def _get_value_info_type(self, node: ASTNode) -> str:
        """Get the data type from a ValueInfo node"""
        for child in node.children:
            if child.node_type == "Type":
                for type_child in child.children:
                    if type_child.node_type == "TensorType":
                        for tensor_type_child in type_child.children:
                            if tensor_type_child.node_type == "ElementType":
                                return tensor_type_child.attributes.get("value", "unknown")
        return "unknown"
    
    def _get_tensor_name(self, node: ASTNode) -> str:
        """Get the name from a Tensor node"""
        for child in node.children:
            if child.node_type == "Name":
                return child.attributes.get("value", "").strip('"')
        return ""
    
    def _get_tensor_data_type(self, node: ASTNode) -> str:
        """Get the data type from a Tensor node"""
        for child in node.children:
            if child.node_type == "DataType":
                return child.attributes.get("value", "unknown")
        return "unknown"
    
    def _infer_output_type(self, node: ASTNode, output_name: str) -> str:
        """Infer the output type of a node based on its operation type"""
        # This is a simplified implementation
        # In a real compiler, this would use operation-specific type inference rules
        op_type = self._get_op_type(node)
        if op_type in ["Add", "Sub", "Mul", "Div"]:
            # Binary ops typically preserve input type
            inputs = self._get_node_inputs(node)
            if inputs and inputs[0] in self.defined_symbols:
                return self.defined_symbols[inputs[0]].get('data_type', 'unknown')
        return "unknown"
    
    def _get_expected_input_type(self, node: ASTNode, input_name: str) -> str:
        """Get the expected type for an input based on operation constraints"""
        # This is a simplified implementation
        # In a real compiler, this would check operation-specific type constraints
        return "unknown"
    
    def _get_op_type(self, node: ASTNode) -> str:
        """Get the operation type of a node"""
        for child in node.children:
            if child.node_type == "OpType":
                return child.attributes.get("value", "").strip('"')
        return ""

    def _get_code_snippet(self, position: Tuple[int, int]) -> str:
        """Get code snippet from source code at the given position"""
        if self.source_code and position[0] > 0 and position[0] <= len(self.source_code):
            line_idx = position[0] - 1
            return self.source_code[line_idx].strip()
        return ""

# 三地址码生成器


class CodeGenerator:
    def __init__(self):
        self.temp_counter = 0
        self.codes: List[str] = []
        self.name_to_temp: Dict[str, str] = {}

    def generate(self, ast: ASTNode) -> List[str]:
        """生成三地址码"""
        self.codes = []
        self.name_to_temp = {}
        self.temp_counter = 0

        if ast:
            self._generate_code(ast)

        return self.codes

    def _generate_code(self, node: ASTNode) -> str:
        """根据节点类型生成三地址码，返回临时变量名"""
        if node.node_type == "Model":
            return self._generate_model(node)
        elif node.node_type == "ModelBody":
            return self._generate_model_body(node)
        elif node.node_type == "IRVersion":
            return self._generate_ir_version(node)
        elif node.node_type == "ProducerName":
            return self._generate_producer_name(node)
        elif node.node_type == "ProducerVersion":
            return self._generate_producer_version(node)
        elif node.node_type == "Domain":
            return self._generate_domain(node)
        elif node.node_type == "ModelVersion":
            return self._generate_model_version(node)
        elif node.node_type == "DocString":
            return self._generate_doc_string(node)
        elif node.node_type == "Graph":
            return self._generate_graph(node)
        elif node.node_type == "GraphBody":
            return self._generate_graph_body(node)
        elif node.node_type == "Name":
            return self._generate_name(node)
        elif node.node_type == "NodeList":
            return self._generate_node_list(node)
        elif node.node_type == "Node":
            return self._generate_node(node)
        elif node.node_type == "InputList":
            return self._generate_input_list(node)
        elif node.node_type == "OutputList":
            return self._generate_output_list(node)
        elif node.node_type == "InitializerList":
            return self._generate_initializer_list(node)
        elif node.node_type == "OpType":
            return self._generate_op_type(node)
        elif node.node_type == "InputArray":
            return self._generate_input_array(node)
        elif node.node_type == "OutputArray":
            return self._generate_output_array(node)
        elif node.node_type == "AttributeList":
            return self._generate_attribute_list(node)
        elif node.node_type == "Attribute":
            return self._generate_attribute(node)
        elif node.node_type == "Value":
            return self._generate_value(node)
        elif node.node_type == "ValueInfo":
            return self._generate_value_info(node)
        elif node.node_type == "Type":
            return self._generate_type(node)
        elif node.node_type == "TensorType":
            return self._generate_tensor_type(node)
        elif node.node_type == "ElementType":
            return self._generate_element_type(node)
        elif node.node_type == "Shape":
            return self._generate_shape(node)
        elif node.node_type == "DimList":
            return self._generate_dim_list(node)
        elif node.node_type == "Dim":
            return self._generate_dim(node)
        elif node.node_type == "Tensor":
            return self._generate_tensor(node)
        elif node.node_type == "DataType":
            return self._generate_data_type(node)
        elif node.node_type == "Dims":
            return self._generate_dims(node)
        elif node.node_type == "RawData":
            return self._generate_raw_data(node)
        elif node.node_type == "OpsetImport":
            return self._generate_opset_import(node)
        elif node.node_type == "Version":
            return self._generate_version(node)
        else:
            # 对于未知节点类型，递归处理其子节点
            child_temps = []
            for child in node.children:
                child_temp = self._generate_code(child)
                if child_temp:
                    child_temps.append(child_temp)
            
            if child_temps:
                temp = self._get_temp_var()
                self.codes.append(f"{temp} = {node.node_type}({', '.join(child_temps)})")
                return temp
            return ""

    def _generate_model(self, node: ASTNode) -> str:
        """生成Model节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Model({', '.join(child_temps)})")
        return temp

    def _generate_model_body(self, node: ASTNode) -> str:
        """生成ModelBody节点的三地址码"""
        # 收集子节点的临时变量
        ir_version_temp = ""
        producer_name_temp = ""
        producer_version_temp = ""
        domain_temp = ""
        model_version_temp = ""
        doc_string_temp = ""
        graph_temp = ""
        opset_import_temp = ""
        
        for child in node.children:
            if child.node_type == "IRVersion":
                ir_version_temp = self._generate_code(child)
            elif child.node_type == "ProducerName":
                producer_name_temp = self._generate_code(child)
            elif child.node_type == "ProducerVersion":
                producer_version_temp = self._generate_code(child)
            elif child.node_type == "Domain":
                domain_temp = self._generate_code(child)
            elif child.node_type == "ModelVersion":
                model_version_temp = self._generate_code(child)
            elif child.node_type == "DocString":
                doc_string_temp = self._generate_code(child)
            elif child.node_type == "Graph":
                graph_temp = self._generate_code(child)
            elif child.node_type == "OpsetImport":
                opset_import_temp = self._generate_code(child)
        
        # 生成三地址码
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = ModelBody({ir_version_temp}, {producer_name_temp}, {producer_version_temp}, {domain_temp}, {model_version_temp}, {doc_string_temp}, {graph_temp}, {opset_import_temp})")
        return temp

    def _generate_ir_version(self, node: ASTNode) -> str:
        """生成IRVersion节点的三地址码"""
        value = node.attributes.get("value", "0")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = IRVersion({value})")
        return temp

    def _generate_producer_name(self, node: ASTNode) -> str:
        """生成ProducerName节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = ProducerName(\"{value}\")")
        return temp

    def _generate_producer_version(self, node: ASTNode) -> str:
        """生成ProducerVersion节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = ProducerVersion(\"{value}\")")
        return temp

    def _generate_domain(self, node: ASTNode) -> str:
        """生成Domain节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Domain(\"{value}\")")
        return temp

    def _generate_model_version(self, node: ASTNode) -> str:
        """生成ModelVersion节点的三地址码"""
        value = node.attributes.get("value", "0")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = ModelVersion({value})")
        return temp

    def _generate_doc_string(self, node: ASTNode) -> str:
        """生成DocString节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = DocString(\"{value}\")")
        return temp

    def _generate_graph(self, node: ASTNode) -> str:
        """生成Graph节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Graph({', '.join(child_temps)})")
        return temp

    def _generate_graph_body(self, node: ASTNode) -> str:
        """生成GraphBody节点的三地址码"""
        name_temp = ""
        node_list_temp = ""
        input_list_temp = ""
        output_list_temp = ""
        initializer_list_temp = ""
        
        for child in node.children:
            if child.node_type == "Name":
                name_temp = self._generate_code(child)
            elif child.node_type == "NodeList":
                node_list_temp = self._generate_code(child)
            elif child.node_type == "InputList":
                input_list_temp = self._generate_code(child)
            elif child.node_type == "OutputList":
                output_list_temp = self._generate_code(child)
            elif child.node_type == "InitializerList":
                initializer_list_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        params = [p for p in [name_temp, node_list_temp, input_list_temp, output_list_temp, initializer_list_temp] if p]
        self.codes.append(f"{temp} = GraphBody({', '.join(params)})")
        return temp

    def _generate_name(self, node: ASTNode) -> str:
        """生成Name节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Name(\"{value}\")")
        return temp

    def _generate_node_list(self, node: ASTNode) -> str:
        """生成NodeList节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = NodeList({', '.join(child_temps)})")
        return temp

    def _generate_node(self, node: ASTNode) -> str:
        """生成Node节点的三地址码"""
        op_type_temp = ""
        name_temp = ""
        input_temp = ""
        output_temp = ""
        attribute_list_temp = ""
        
        for child in node.children:
            if child.node_type == "OpType":
                op_type_temp = self._generate_code(child)
            elif child.node_type == "Name":
                name_temp = self._generate_code(child)
            elif child.node_type == "InputArray" or child.node_type == "InputList":
                input_temp = self._generate_code(child)
            elif child.node_type == "OutputArray" or child.node_type == "OutputList":
                output_temp = self._generate_code(child)
            elif child.node_type == "AttributeList":
                attribute_list_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        params = [p for p in [op_type_temp, name_temp, input_temp, output_temp, attribute_list_temp] if p]
        self.codes.append(f"{temp} = Node({', '.join(params)})")
        
        # 记录节点名和输出的映射关系
        name_value = self._get_node_name_value(node)
        outputs = self._get_node_outputs(node)
        for output in outputs:
            self.name_to_temp[output] = temp
        
        return temp

    def _generate_input_list(self, node: ASTNode) -> str:
        """生成InputList节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = InputList({', '.join(child_temps)})")
        return temp

    def _generate_output_list(self, node: ASTNode) -> str:
        """生成OutputList节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = OutputList({', '.join(child_temps)})")
        return temp

    def _generate_initializer_list(self, node: ASTNode) -> str:
        """生成InitializerList节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = InitializerList({', '.join(child_temps)})")
        return temp

    def _generate_op_type(self, node: ASTNode) -> str:
        """生成OpType节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = OpType(\"{value}\")")
        return temp

    def _generate_input_array(self, node: ASTNode) -> str:
        """生成InputArray节点的三地址码"""
        values = node.attributes.get("values", [])
        values_str = ", ".join(['"{}"'.format(v.strip('"\'')) for v in values])
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = InputArray([{values_str}])")
        return temp

    def _generate_output_array(self, node: ASTNode) -> str:
        """生成OutputArray节点的三地址码"""
        values = node.attributes.get("values", [])
        values_str = ", ".join(['"{}"'.format(v.strip('"\'')) for v in values])
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = OutputArray([{values_str}])")
        return temp

    def _generate_attribute_list(self, node: ASTNode) -> str:
        """生成AttributeList节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = AttributeList({', '.join(child_temps)})")
        return temp

    def _generate_attribute(self, node: ASTNode) -> str:
        """生成Attribute节点的三地址码"""
        name_temp = ""
        value_temp = ""
        
        for child in node.children:
            if child.node_type == "Name":
                name_temp = self._generate_code(child)
            elif child.node_type == "Value":
                value_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Attribute({name_temp}, {value_temp})")
        return temp

    def _generate_value(self, node: ASTNode) -> str:
        """生成Value节点的三地址码"""
        value = node.attributes.get("value", "").strip('"')
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Value(\"{value}\")")
        return temp

    def _generate_value_info(self, node: ASTNode) -> str:
        """生成ValueInfo节点的三地址码"""
        name_temp = ""
        type_temp = ""
        
        for child in node.children:
            if child.node_type == "Name":
                name_temp = self._generate_code(child)
            elif child.node_type == "Type":
                type_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = ValueInfo({name_temp}, {type_temp})")
        
        # 记录输入/输出名称和临时变量的映射
        name_value = self._get_value_info_name_value(node)
        if name_value:
            self.name_to_temp[name_value] = temp
        
        return temp

    def _generate_type(self, node: ASTNode) -> str:
        """生成Type节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Type({', '.join(child_temps)})")
        return temp

    def _generate_tensor_type(self, node: ASTNode) -> str:
        """生成TensorType节点的三地址码"""
        elem_type_temp = ""
        shape_temp = ""
        
        for child in node.children:
            if child.node_type == "ElementType":
                elem_type_temp = self._generate_code(child)
            elif child.node_type == "Shape":
                shape_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = TensorType({elem_type_temp}, {shape_temp})")
        return temp

    def _generate_element_type(self, node: ASTNode) -> str:
        """生成ElementType节点的三地址码"""
        value = node.attributes.get("value", "unknown")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = ElementType({value})")
        return temp

    def _generate_shape(self, node: ASTNode) -> str:
        """生成Shape节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Shape({', '.join(child_temps)})")
        return temp

    def _generate_dim_list(self, node: ASTNode) -> str:
        """生成DimList节点的三地址码"""
        child_temps = []
        for child in node.children:
            child_temp = self._generate_code(child)
            if child_temp:
                child_temps.append(child_temp)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = DimList({', '.join(child_temps)})")
        return temp

    def _generate_dim(self, node: ASTNode) -> str:
        """生成Dim节点的三地址码"""
        dim_type = node.attributes.get("type", "value")
        value = node.attributes.get("value", "0")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Dim(\"{dim_type}\", {value})")
        return temp

    def _generate_tensor(self, node: ASTNode) -> str:
        """生成Tensor节点的三地址码"""
        name_temp = ""
        data_type_temp = ""
        dims_temp = ""
        raw_data_temp = ""
        
        for child in node.children:
            if child.node_type == "Name":
                name_temp = self._generate_code(child)
            elif child.node_type == "DataType":
                data_type_temp = self._generate_code(child)
            elif child.node_type == "Dims":
                dims_temp = self._generate_code(child)
            elif child.node_type == "RawData":
                raw_data_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Tensor({name_temp}, {data_type_temp}, {dims_temp}, {raw_data_temp})")
        
        # 记录张量名称和临时变量的映射
        name_value = self._get_tensor_name_value(node)
        if name_value:
            self.name_to_temp[name_value] = temp
            
            # 生成实际的初始化器三地址码
            data_type = self._get_tensor_data_type(node)
            shape = self._get_tensor_shape(node)
            raw_data = self._get_tensor_raw_data_value(node)
            
            initializer_temp = self._get_temp_var()
            self.codes.append(f"{initializer_temp} = Initializer(\"{name_value}\", {data_type}, {shape}, raw_data=\"{raw_data}\")")
            self.name_to_temp[name_value] = initializer_temp
        
        return temp

    def _generate_data_type(self, node: ASTNode) -> str:
        """生成DataType节点的三地址码"""
        value = node.attributes.get("value", "unknown")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = DataType({value})")
        return temp

    def _generate_dims(self, node: ASTNode) -> str:
        """生成Dims节点的三地址码"""
        values = node.attributes.get("values", [])
        values_str = ", ".join(values)
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Dims([{values_str}])")
        return temp

    def _generate_raw_data(self, node: ASTNode) -> str:
        """生成RawData节点的三地址码"""
        value = node.attributes.get("value", "")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = RawData(\"{value}\")")
        return temp

    def _generate_opset_import(self, node: ASTNode) -> str:
        """生成OpsetImport节点的三地址码"""
        domain_temp = ""
        version_temp = ""
        
        for child in node.children:
            if child.node_type == "Domain":
                domain_temp = self._generate_code(child)
            elif child.node_type == "Version":
                version_temp = self._generate_code(child)
        
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = OpsetImport({domain_temp}, {version_temp})")
        return temp

    def _generate_version(self, node: ASTNode) -> str:
        """生成Version节点的三地址码"""
        value = node.attributes.get("value", "0")
        temp = self._get_temp_var()
        self.codes.append(f"{temp} = Version({value})")
        return temp

    def _get_temp_var(self) -> str:
        """获取新的临时变量名"""
        temp = f"T{self.temp_counter}"
        self.temp_counter += 1
        return temp

    def _get_node_name_value(self, node: ASTNode) -> str:
        """获取节点的名称值"""
        for child in node.children:
            if child.node_type == "Name":
                return child.attributes.get("value", "").strip('"')
        return ""

    def _get_value_info_name_value(self, node: ASTNode) -> str:
        """获取值信息的名称值"""
        for child in node.children:
            if child.node_type == "Name":
                return child.attributes.get("value", "").strip('"')
        return ""

    def _get_tensor_name_value(self, node: ASTNode) -> str:
        """获取张量的名称值"""
        for child in node.children:
            if child.node_type == "Name":
                return child.attributes.get("value", "").strip('"')
        return ""

    def _get_tensor_data_type(self, node: ASTNode) -> str:
        """获取张量的数据类型"""
        for child in node.children:
            if child.node_type == "DataType":
                return child.attributes.get("value", "unknown")
        return "unknown"

    def _get_tensor_shape(self, node: ASTNode) -> List[int]:
        """获取张量的形状"""
        for child in node.children:
            if child.node_type == "Dims":
                values = child.attributes.get("values", [])
                return [int(v) for v in values if v.isdigit()]
        return []

    def _get_tensor_raw_data_value(self, node: ASTNode) -> str:
        """获取张量的原始数据值"""
        for child in node.children:
            if child.node_type == "RawData":
                return child.attributes.get("value", "")
        return ""

    def _get_node_outputs(self, node: ASTNode) -> List[str]:
        """获取节点的输出列表"""
        outputs = []
        for child in node.children:
            if child.node_type == "OutputArray":
                values = child.attributes.get("values", [])
                outputs.extend([v.strip('"') for v in values])
        return outputs