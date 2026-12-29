# S-ONNX编译器错误处理模块

## 1. 错误分类

### 1.1 词法错误 (LexicalError)
- **非法字符**: 在输入中出现了不属于S-ONNX语言词法规则的字符
- **字符串未闭合**: 字符串字面量没有正确的结束引号
- **非法数字**: 数字格式不正确，如浮点数格式错误或数字后有非法后缀
- **未知标记**: 无法识别的词法单元

### 1.2 语法错误 (SyntaxError)
- **意外的标记**: 在语法分析过程中遇到了不符合语法规则的标记
- **缺少标记**: 缺少必要的语法元素，如括号、分号等
- **无效的结构**: 语法结构不符合S-ONNX语言规范
- **括号不匹配**: 括号、花括号等配对符号不匹配

### 1.3 语义错误 (SemanticError)
- **命名冲突**: 同一作用域内出现重复的标识符定义
- **未定义引用**: 使用了未定义的标识符
- **类型不匹配**: 操作数类型与操作符要求不匹配

## 2. 错误报告机制

### 2.1 错误定位
- **文件名**: 指明错误发生的文件
- **行号和列号**: 精确定位到错误发生的位置
- **代码片段**: 显示错误周围的代码上下文

### 2.2 错误描述
- **错误类型**: 明确指出是词法、语法还是语义错误
- **错误原因**: 详细说明错误的具体原因
- **期望与实际**: 对于语法错误，说明期望的标记和实际遇到的标记

## 3. 错误处理流程

1. **词法分析阶段**:
   - 检测非法字符、未闭合字符串等词法错误
   - 错误发生时记录位置信息并继续分析

2. **语法分析阶段**:
   - 检测不符合语法规则的结构
   - 尝试从错误中恢复以继续分析

3. **语义分析阶段**:
   - 检测名称冲突、未定义引用和类型不匹配等语义错误
   - 收集所有语义错误而不是在第一个错误处停止

4. **错误报告生成**:
   - 汇总所有阶段的错误
   - 生成格式化的错误报告，包括位置和代码片段
   - 提供错误摘要，显示各类错误的数量

## 4. 使用方法

```python
from ErrorHandler import ErrorHandler
from SemanticAnalyze import SemanticAnalyzer
from WordsAnalyse import Lexer, Parser

# 创建错误处理器
error_handler = ErrorHandler()

# 加载源文件
with open("test.sonnx", "r") as f:
    source_code = f.read()
error_handler.load_file("test.sonnx", source_code)

# 词法分析
lexer = Lexer(source_code, error_handler)

# 语法分析
parser = Parser(lexer, error_handler)
ast = parser.parse()

# 语义分析
semantic_analyzer = SemanticAnalyzer()
semantic_errors = semantic_analyzer.analyze(ast)
for error in semantic_errors:
    error_handler.add_semantic_error(error)

# 生成错误报告
error_reports = error_handler.report_errors()
for report in error_reports:
    print(report)

# 获取错误摘要
summary = error_handler.get_error_summary()
print(summary)
```

## 5. 错误报告示例

### 词法错误示例
```
词法错误 [非法字符]: 无法识别的字符: '@'
位置: 文件: test.sonnx, 第10行, 第15列
代码片段:
   9    name = "test"
-> 10    value = @123
   11    }
```

### 语法错误示例
```
语法错误 [意外的标记]: 语法错误: 期望 EQUAL, 得到 LBRACE
期望: EQUAL, 实际: LBRACE
位置: 文件: test.sonnx, 第5行, 第12列
代码片段:
   4    graph {
-> 5    name { "main"
   6    }
```

### 语义错误示例
```
语义错误 [命名冲突]: 重复的节点名称: add1
位置: 文件: test.sonnx, 第15行, 第10列
代码片段:
   14    node {
-> 15    name = "add1"
   16    op_type = "Add"
``` 