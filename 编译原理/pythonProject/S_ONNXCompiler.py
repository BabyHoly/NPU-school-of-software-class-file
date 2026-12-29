from enum import Enum, auto
from typing import List, Dict, Set, Optional, Union, Tuple
import re
from collections import defaultdict
from SemanticAnalyze import *
from WordsAnalyse import *


class S_ONNXCompiler:
    def __init__(self):
        self.lexer = None
        self.parser = None
        self.semantic_analyzer = SemanticAnalyzer()
        self.code_generator = CodeGenerator()

    def compile(self, file_path: str) -> Tuple[Optional['ASTNode'], List[SemanticError], List[str]]:
        """
        编译S-ONNX模型，返回AST、语义错误和三地址码
        """
        ast = None
        semantic_errors = []
        tac_codes = []

        try:
            with open(file_path, 'r', encoding='utf-8') as file:
                input_text = file.read()

            # 词法分析
            self.lexer = Lexer(input_text)
            
            # 语法分析
            self.parser = Parser(self.lexer)
            ast = self.parser.parse()
            
            if ast:
                print("\n===== 抽象语法树 =====")
                print(ast.format_tree())
                print("=====================\n")

            # 语义分析
            if ast:
                semantic_errors = self.semantic_analyzer.analyze(ast, file_path)
                
                if not semantic_errors:
                    tac_codes = self.code_generator.generate(ast)

        except Exception as e:
            position = (1, 1)
            if hasattr(e, 'position'):
                position = e.position
            elif hasattr(self.parser, 'current_token') and hasattr(self.parser.current_token, 'position'):
                position = self.parser.current_token.position
            
            # 判断错误类型
            error_message = str(e)
            if "Syntax error" in error_message:
                print(f"\n===== 语法错误 =====")
                print(f"{error_message}")
                print(f"位置: 第{position[0]}行, 第{position[1]}列")
                return ast, [SemanticError(SemanticErrorType.UNDEFINED_USAGE, "语法错误", position)], tac_codes
            else:
                semantic_errors.append(SemanticError(
                    SemanticErrorType.UNDEFINED_USAGE,
                    f"编译过程中发生错误: {error_message}",
                    position
                ))

        return ast, semantic_errors, tac_codes


if __name__ == "__main__":
   
    file_path = "test1.txt"
        
    print(f"编译文件: {file_path}")
    compiler = S_ONNXCompiler()
    ast, errors, tac_codes = compiler.compile(file_path)
    if not errors and ast is not None:
        print("\n===== 编译成功 =====")
        print("生成的三地址码:")
        for code in tac_codes:
            print(code)
    else:
        if not ast:
            print("\n===== 编译失败 =====")
        elif not errors and ast is not None:
            pass
        else:
            print("\n===== 语义错误 =====")
            for error in errors:
                print(error)
                print("-" * 80)