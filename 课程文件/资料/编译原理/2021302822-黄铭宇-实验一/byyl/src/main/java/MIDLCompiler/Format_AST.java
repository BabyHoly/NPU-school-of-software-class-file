package MIDLCompiler;

import MIDL.*;
import java.util.Objects;

/**
 *  AST formatter 进行抽象语法树的格式化输出
 */
public class Format_AST extends MIDL1BaseVisitor<String> {

    public String astParseTree = "";
    public StringBuilder ast = new StringBuilder("");

    private void appendIndent(StringBuilder sb, int level) {
        for (int i = 0; i < level; i++) {
            sb.append("    "); // 每个级别添加四个空格，这可以根据需要调整
        }
    }
    /**
     * specification -> definition { definition }
     * @param ct
     */
    public String visitSpecification(MIDL1Parser.SpecificationContext ct, int level) {
        appendIndent(ast, level); // 使用自定义方法添加缩进
        ast.append("specification( \n");
        for (int i = 0; i < ct.getChildCount(); i++) {
            visit(ct.getChild(i)); // 确保visit方法能够接收并处理不同类型的节点
        }
        appendIndent(ast, level); // 再次添加缩进
        ast.append(" ) ");
        return null;
    }

    /**
     * definiton -> type_decl“;”| module “;”
     * @param ct
     */
    public String visitDefinition(MIDL1Parser.DefinitionContext ct) {
        visit(ct.getChild(0));
        return null;
    }

    /***
     * module -> “module”ID “{” definition { definition } “}”
     * @param ct
     */
    public String visitModule(MIDL1Parser.ModuleContext ct, int level) {
        System.out.println("LINE:" + ct.getStart().getLine());  // 输出行号以便调试

        // 添加缩进并开始模块声明
        appendIndent(ast, level);
        ast.append("module(");

        // 输出模块ID
        appendIndent(ast, level + 1); // 更深层次的缩进用于内容
        ast.append("ID:").append(ct.getChild(1).getText()).append("\n");

        // 遍历并访问模块内的子节点
        for (int i = 3; i < ct.getChildCount() - 1; i++) {
            visit(ct.getChild(i));
        }

        // 闭合模块声明
        appendIndent(ast, level);
        ast.append(")\n");

        return null;
    }
    /**
     * type_decl -> struct_type | “struct” ID
     * @param ct
     */
    public String visitType_decl(MIDL1Parser.Type_declContext ct, int level) {
        if (ct.getChildCount() == 1) {
            // 仅有一个子节点时，直接访问这个子节点
            visit(ct.getChild(0));
        } else {
            // 添加缩进，然后添加结构声明
            appendIndent(ast, level);
            ast.append("struct(\n");

            // 输出结构的ID，增加一个缩进级别用于ID
            appendIndent(ast, level + 1);
            ast.append("ID:").append(ct.ID().getText()).append("\n");

            // 闭合结构声明
            appendIndent(ast, level);
            ast.append(")\n");
        }
        return null;
    }


    /***
     * struct_type->“struct” ID “{”   member_list “}”
     * @param ct
     */
    public String visitStruct_type(MIDL1Parser.Struct_typeContext ct, int level) {
        // Adding the initial indentation and starting the struct declaration
        appendIndent(ast, level);
        ast.append("struct(\n");

        // Increasing the indentation level for the content inside the struct
        appendIndent(ast, level + 1);
        ast.append("ID:").append(ct.getChild(1).getText()).append("\n");

        // Visiting the children of the struct (assuming child index 3 is the content of the struct)
        visit(ct.getChild(3));

        // Closing the struct declaration
        appendIndent(ast, level);
        ast.append(")\n");

        return null;
    }

    /**
     * member_list{ type_spec declarators “;” }
     * @param ct
     */
    public String visitMember_list(MIDL1Parser.Member_listContext ct, int level) {
        int n = ct.getChildCount();
        if (n == 0)
            return null;
        else {
            for (int i = 0; i < n / 3; i++) {
                // Adding indentation before the 'member(' start
                appendIndent(ast, level);
                ast.append("member(\n");

                // Visiting the first child of the member (type specification)
                visit(ct.getChild(3 * i));

                // Visiting the second child of the member (declarators)
                visit(ct.getChild(3 * i + 1));

                // Closing the 'member' element with proper indentation
                appendIndent(ast, level);
                ast.append(")\n");
            }
        }
        return null;
    }

    /**
     * type_spec -> scoped_name | base_type_spec | struct_type
     * @param ct
     */
    public String visitType_spec(MIDL1Parser.Type_specContext ct, int level) {
        visit(ct.getChild(0));
        return null;
    }

    /**
     * scoped_name -> [“::”] ID {“::” ID }
     * @param ct
     */
    public String visitScoped_name(MIDL1Parser.Scoped_nameContext ct, int level) {
        // 使用辅助方法添加缩进
        appendIndent(ast, level);
        ast.append("namespace(\n");

        // 判断是否以全局命名空间符号 "::" 开始
        int i;
        if (Objects.equals(ct.getChild(0).getText(), "::")) {
            i = 1;  // 跳过全局命名空间符号
        } else {
            i = 0;  // 从第一个标识符开始
        }

        // 遍历所有子节点（间隔为2，因为命名空间部分可能由多个部分组成，例如MyNamespace::SubNamespace）
        for (; i < ct.getChildCount(); i += 2) {
            appendIndent(ast, level + 1); // 增加缩进层级
            ast.append(ct.getChild(i).getText()).append("\n");
        }

        // 添加缩进并闭合namespace声明
        appendIndent(ast, level);
        ast.append(")\n");

        return null;
    }

    /**
     * base_type_spec->floating_pt_type|integer_type|“char”|“string”|“boolean”
     * @param ct
     */
    public String visitBase_type_spec(MIDL1Parser.Base_type_specContext ct, int level) {
        // 使用辅助方法添加缩进
        appendIndent(ast, level);

        // 检查当前节点是否为终结符（没有子节点）
        if (ct.getChild(0).getChildCount() == 0) {
            // 直接追加节点文本和换行符
            ast.append(ct.getChild(0).getText()).append("\n");
        } else {
            // 如果不是终结符，递归访问该子节点
            visit(ct.getChild(0));
        }
        return null;
    }

    /**
     * floating_pt_type -> “float” | “double” | “long double”
     * @param ct
     */
    public String visitFloating_pt_type(MIDL1Parser.Floating_pt_typeContext ct, int level) {
        // Using the helper method to add indentation
        appendIndent(ast, level);

        // Appending the text of the child node which represents the floating-point type
        ast.append(ct.getChild(0).getText()).append("\n");

        return null;
    }

    /**
     * integer_type -> signed_int | unsigned_int
     * @param ct
     */
    public String visitInteger_type(MIDL1Parser.Integer_typeContext ct, int level) {
        visit(ct.getChild(0));
        return null;
    }

    /**
     * signed_int->(“short”|“int16”)|(“long”|“int32”)|(“long long”|“int64”)|“int8”
     * @param ct
     */
    public String visitSigned_int(MIDL1Parser.Signed_intContext ct, int level) {
        // 使用辅助方法添加缩进
        appendIndent(ast, level);

        // 追加当前节点的文本，通常是表示整型数的关键字，例如 "int", "short"
        ast.append(ct.getChild(0).getText()).append("\n");

        return null;
    }

    /**
     * unsigned_int -> (“unsigned short”| “uint16”)| (“unsigned long”| “uint32”)| (“unsigned long long” | “uint64”)| “uint8”
     * @param ct
     */
    public String visitUnsigned_int(MIDL1Parser.Unsigned_intContext ct, int level) {
        // 使用辅助方法添加缩进
        appendIndent(ast, level);

        // 追加当前节点的文本，通常是表示无符号整型数的关键字，例如 "unsigned int", "unsigned short"
        ast.append(ct.getChild(0).getText()).append("\n");

        return null;
    }

    /**
     * declarators -> declarator {“,” declarator }
     * @param ct
     */
    public String visitDeclarators(MIDL1Parser.DeclaratorsContext ct, int level) {
        int n = ct.getChildCount();
        for(int i = 0;i < n;i++)
            if(ct.getChild(i).getChildCount()!=0)
                visit(ct.getChild(i));
        return null;
    }

    /**
     * declarator -> simple_declarator | array_declarator
     * @param ct
     */
    public String visitDeclarator(MIDL1Parser.DeclaratorContext ct, int level) {
        visit(ct.getChild(0));
        return null;
    }

    /**
     * simple_declarator -> ID [“=” or_expr]
     * @param ct
     */
    public String visitSimple_declarator(MIDL1Parser.Simple_declaratorContext ct, int level) {
        if (ct.getChildCount() != 1) {
            // Add indentation and start the assignment
            appendIndent(ast, level);
            ast.append("=(\n");

            // Add indentation before the identifier
            appendIndent(ast, level + 1);
            ast.append("ID:").append(ct.getChild(0).getText()).append("\n");

            // Visit the expression part of the declarator
            visit(ct.or_expr());

            // Close the assignment with proper indentation
            appendIndent(ast, level);
            ast.append(")\n");
        } else {
            // Simple declaration without an assignment, only add indentation and ID
            appendIndent(ast, level);
            ast.append("ID:").append(ct.getChild(0).getText()).append("\n");
        }
        return null;
    }

    /**
     * array_declarator -> ID “[” or_expr “]” [“=” exp_list ]
     * @param ct
     */
    public String visitArray_declarator(MIDL1Parser.Array_declaratorContext ct, int level) {
        // Use appendIndent to add indentation before starting the array declaration
        appendIndent(ast, level);
        ast.append("array(\n");

        // Add indentation before appending the array's ID
        appendIndent(ast, level + 1);
        ast.append("ID:").append(ct.getChild(0).getText()).append("\n");

        // Visit the child node for the array size or type expression
        visit(ct.getChild(2));

        // If there is an expression list (more than basic array declaration), visit it
        if (ct.getChildCount() != 4) {
            visit(ct.exp_list());
        }

        // Closing the array declaration with proper indentation
        appendIndent(ast, level);
        ast.append(")\n");

        return null;
    }

    /**
     * exp_list -> “[” or_expr { “,”or_expr } “]”
     * @param ct
     */
    public String visitExp_list(MIDL1Parser.Exp_listContext ct, int level) {
        // Using the helper method to add indentation
        appendIndent(ast, level);
        ast.append("arrayValues(\n");

        // Iterate over each child, visiting if it has sub-children
        int n = ct.getChildCount();
        for (int i = 0; i < n; i++) {
            if (ct.getChild(i).getChildCount() > 0) {
                visit(ct.getChild(i));
            }
        }

        // Closing the array values with proper indentation
        appendIndent(ast, level);
        ast.append(")\n");

        return null;
    }

    /**
     * or_expr -> xor_expr {“|” xor_expr }
     * @param ct
     */
    public String visitOr_expr(MIDL1Parser.Or_exprContext ct, int level) {
        int n = ct.getChildCount();
        if (n > 1) {
            for (int i = 1; i < n; i += 2) {
                // Use appendIndent to add indentation before each logical OR operation
                appendIndent(ast, level);
                ast.append("|(\n");
                // Visit the child preceding the OR operator
                visit(ct.getChild(i - 1));
                // If this is the last operation, visit the final operand
                if (i == n - 2) {
                    visit(ct.getChild(i + 1));
                }
            }
            // Append closing parentheses for each OR operation
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(")\n");
            }
        } else {
            // If there's only one operand, simply visit it
            visit(ct.getChild(0));
        }
        return null;
    }

    /**
     * xor_expr -> and_expr {“^” and_expr }
     * @param ct
     */
    public String visitXor_expr(MIDL1Parser.Xor_exprContext ct, int level) {
        int n = ct.getChildCount();
        if (n > 1) {
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append("^(\n");
                visit(ct.getChild(i - 1));
                if (i == n - 2)
                    visit(ct.getChild(i + 1));
            }
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(")\n");
            }
        } else {
            visit(ct.getChild(0));
        }
        return null;
    }

    /**
     * and_expr -> shift_expr {“&”shift_expr }
     * @param ct
     */
    public String visitAnd_expr(MIDL1Parser.And_exprContext ct, int level) {
        int n = ct.getChildCount();
        if (n > 1) {
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append("&(\n");
                visit(ct.getChild(i - 1));
                if (i == n - 2)
                    visit(ct.getChild(i + 1));
            }
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(")\n");
            }
        } else {
            visit(ct.getChild(0));
        }
        return null;
    }

    /**
     * shift_expr -> add_expr { (“>>” | “<<”) add_expr }
     * @param ct
     */
    public String visitShift_expr(MIDL1Parser.Shift_exprContext ct, int level) {
        int n = ct.getChildCount();
        if (n > 1) {
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(ct.getChild(i).getText()).append("(\n");
                visit(ct.getChild(i - 1));
                if (i == n - 2)
                    visit(ct.getChild(i + 1));
            }
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(")\n");
            }
        }
        else {
            visit(ct.getChild(0));
        }
        return null;
    }

    /**
     * add_expr -> mult_expr {(“+” | “-”)  mult_expr }
     * @param ct
     */
    public String visitAdd_expr(MIDL1Parser.Add_exprContext ct, int level) {
        int n = ct.getChildCount();
        if (n > 1) {
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(ct.getChild(i).getText()).append("(\n");
                visit(ct.getChild(i - 1));
                if (i == n - 2)
                    visit(ct.getChild(i + 1));
            }
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(")\n");
            }
        }
        else {
            visit(ct.getChild(0));
        }
        return null;
    }

    /**
     * mult_expr -> unary_expr { (“*” |“/”|“%”) unary_expr }
     * @param ct
     */
    public String visitMult_expr(MIDL1Parser.Mult_exprContext ct, int level) {
        int n = ct.getChildCount();
        if (n > 1) {
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(ct.getChild(i).getText()).append("(\n");
                visit(ct.getChild(i - 1));
                if (i == n - 2)
                    visit(ct.getChild(i + 1));
            }
            for (int i = 1; i < n; i += 2) {
                appendIndent(ast, level);
                ast.append(")\n");
            }
        } else {
            visit(ct.getChild(0));
        }
        return null;
    }
    /**
     * unary_expr -> [“-”| “+” | “~”] literal
     * @param ct
     */
    public String visitUnary_expr(MIDL1Parser.Unary_exprContext ct, int level) {
        if (ct.getChildCount() != 1) {
            appendIndent(ast, level);
            ast.append(ct.getChild(0).getText()).append("(\n");
        }
        visit(ct.literal());
        if (ct.getChildCount() != 1) {
            appendIndent(ast, level);
            ast.append(")\n");
        }
        return null;
    }

    /**
     * literal -> INTEGER | FLOATING_PT | CHAR | STRING | BOOLEAN
     * @param ct
     */
    public String visitLiteral(MIDL1Parser.LiteralContext ct, int level) {
        // Using the helper method to add indentation
        appendIndent(ast, level);

        // Appending the text of the child node which represents the literal value
        ast.append(ct.getChild(0).getText()).append("\n");

        return null;
    }
}