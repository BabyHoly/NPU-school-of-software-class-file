package MIDLCompiler;

import MIDL.MIDL1BaseVisitor;
import MIDL.MIDL1Parser;

import java.util.Objects;

public class My_ASTVisitor extends MIDL1BaseVisitor<String> {

    // 用StringBuilder存储AST
    public StringBuilder astParseTree = new StringBuilder();
    // 由于继承了BaseVisitor，覆写函数的时候不能自己加形参，所以设置一个level来记录层数，便于格式化输出
    public int level = 0;

    public String repeat(String str,int k){
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < k; i++) {
            builder.append(str);
        }
        String repeated = builder.toString();
        return repeated;
    }

    @Override
    public String visitSpecification(MIDL1Parser.SpecificationContext ct) {
        astParseTree.append("specification(\n");
        for (int i = 0; i < ct.getChildCount(); i++)
            visit(ct.getChild(i));
        astParseTree.append(" ) ");
        return null;
    }


    @Override
    public String visitDefinition(MIDL1Parser.DefinitionContext ct) {
        level ++;
        visit(ct.getChild(0));
        level --;
        return null;
    }


    @Override
    public String visitModule(MIDL1Parser.ModuleContext ct) {
        System.out.println("LINE:" + ct.getStart().getLine());  //check
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append("module( \n");
        astParseTree.append(repeat("    ", Math.max(0, level + 1)));
        astParseTree.append("ID:").append(ct.getChild(1).getText()).append(" \n");
        astParseTree.append(repeat("    ", Math.max(0, level + 1)));
        astParseTree.append("member:" + " (\n");
        for(int i = 3;i < ct.getChildCount()-1;i++) {
            level ++;
            System.out.println(level);
            visit(ct.getChild(i));
            level --;
        }
        astParseTree.append(repeat("    ", Math.max(0, level + 1)));
        astParseTree.append(")\n");
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(")\n");
        return null;
    }


    @Override
    public String visitType_decl(MIDL1Parser.Type_declContext ct) {
        //struct_type
        if (ct.getChildCount() == 1) {
            level ++;
            visit(ct.getChild(0));
            level --;
        }
        //"struct" ID
        else {
            astParseTree.append(repeat("    ", Math.max(0, level)));
            astParseTree.append("struct( \n");
            System.out.println(level);
            astParseTree.append(repeat("    ", Math.max(0, level + 1)));
            astParseTree.append("ID:").append(ct.ID().getText()).append(" \n");
            astParseTree.append(repeat("    ", Math.max(0, level)));
            astParseTree.append(")\n");
        }
        return null;
    }


    @Override
    public String visitStruct_type(MIDL1Parser.Struct_typeContext ct) {
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append("struct( \n");
        astParseTree.append(repeat("    ", Math.max(0, level + 1)));
        astParseTree.append("ID:").append(ct.getChild(1).getText()).append(" \n");
        level++;
        visit(ct.getChild(3));
        level--;
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(") \n");
        return null;
    }


    @Override
    public String visitMember_list(MIDL1Parser.Member_listContext ct) {
        int n = ct.getChildCount();
        if (n == 0)
            return null;
        else {
            for (int i = 0; i < n / 3; i++) {
                astParseTree.append(repeat("    ", Math.max(0, level)));
                astParseTree.append("member(\n");
                visit(ct.getChild(3 * i));
                visit(ct.getChild(3 * i + 1));
                astParseTree.append(repeat("    ", Math.max(0, level)));
                astParseTree.append(")\n");
            }
        }
        return null;
    }


    @Override
    public String visitType_spec(MIDL1Parser.Type_specContext ct) {
        level++;
        visit(ct.getChild(0));
        level--;
        return null;
    }

    @Override
    public String visitScoped_name(MIDL1Parser.Scoped_nameContext ct) {
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append("namespace( \n");
        int i;
        if(Objects.equals(ct.getChild(0).getText(), "::"))
            i = 1;
        else
            i = 0;
        for (; i < ct.getChildCount(); i += 2) {
            astParseTree.append(repeat("    ", Math.max(0, level + 1)));
            astParseTree.append(ct.getChild(i).getText()).append("\n");
        }
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(") \n");
        return null;
    }


    @Override
    public String visitBase_type_spec(MIDL1Parser.Base_type_specContext ct) {
        //终结符
        if (ct.getChild(0).getChildCount() == 0) {
            astParseTree.append(repeat("    ", Math.max(0, level)));
            astParseTree.append(ct.getChild(0).getText()).append(" \n");
        }
        else {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitFloating_pt_type(MIDL1Parser.Floating_pt_typeContext ct) {
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(ct.getChild(0).getText()).append("\n");
        return null;
    }


    @Override
    public String visitInteger_type(MIDL1Parser.Integer_typeContext ct) {
        visit(ct.getChild(0));
        return null;
    }


    @Override
    public String visitSigned_int(MIDL1Parser.Signed_intContext ct) {
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(ct.getChild(0).getText()).append("\n");
        return null;
    }


    @Override
    public String visitUnsigned_int(MIDL1Parser.Unsigned_intContext ct) {
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(ct.getChild(0).getText()).append("\n");
        return null;
    }


    @Override
    public String visitDeclarators(MIDL1Parser.DeclaratorsContext ct) {
        int n = ct.getChildCount();
        for(int i = 0;i < n;i++)
        {
            if(ct.getChild(i).getChildCount()!=0)
            {
                level++;
                visit(ct.getChild(i));
                level--;
            }

        }
        return null;
    }


    @Override
    public String visitDeclarator(MIDL1Parser.DeclaratorContext ct) {
        visit(ct.getChild(0));
        return null;
    }


    @Override
    public String visitSimple_declarator(MIDL1Parser.Simple_declaratorContext ct) {

        if (ct.getChildCount() != 1) {
            astParseTree.append(repeat("    ", Math.max(0, level)));
            astParseTree.append("ID:").append(ct.getChild(0).getText());
            astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append("value=(");
            level++;
            visit(ct.or_expr());
            level--;
            astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")\n");
        }
        else
        {
            astParseTree.append(repeat("    ", Math.max(0, level)));
            astParseTree.append("ID:").append(ct.getChild(0).getText()).append("\n");
        }
        return null;
    }

    @Override
    public String visitArray_declarator(MIDL1Parser.Array_declaratorContext ct) {
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append("array(\n");
        astParseTree.append(repeat("    ", Math.max(0, level + 1)));
        astParseTree.append("ID:").append(ct.getChild(0).getText());

        level++;
        visit(ct.getChild(2));
        level--;

        level++;
        if (ct.getChildCount() != 4) {
            visit(ct.exp_list());
        }
        level--;

        astParseTree.append("\n");
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append(")\n");
        return null;
    }

    @Override
    public String visitExp_list(MIDL1Parser.Exp_listContext ct) {
        astParseTree.append("\n");
        astParseTree.append(repeat("    ", Math.max(0, level)));
        astParseTree.append("arrayValues(\n").append(repeat("    ", Math.max(0, level + 1)));
        int n = ct.getChildCount();
        level++;
        if (n > 1) {
            for (int i = 0; i < n - 1; i ++) {
                if(ct.getChild(i).getChildCount()>0)
                {
                    visit(ct.getChild(i));
                    astParseTree.append(" ");
                }
            }
        } else {
            visit(ct.getChild(0));
        }
        visit(ct.getChild(n - 1));
        level--;
        astParseTree.append("\b)");
        return null;
    }


    @Override
    public String visitOr_expr(MIDL1Parser.Or_exprContext ct) {
        int n = ct.getChildCount();
        if(n > 1) {
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append("|(").append('\n').append(repeat("    ", Math.max(0, level+1)));
                level++;
                visit(ct.getChild(i - 1));
                level--;
                if (i == n - 2){
                    level++;
                    visit(ct.getChild(i + 1));
                    level--;
                }

            }
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
            }
        }
        else
        {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitXor_expr(MIDL1Parser.Xor_exprContext ct) {
        int n = ct.getChildCount();
        if(n > 1) {
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append("^(").append('\n').append(repeat("    ", Math.max(0, level+1)));
                level++;
                visit(ct.getChild(i - 1));
                level--;
                if (i == n - 2)
                {
                    level++;
                    visit(ct.getChild(i + 1));
                    level--;
                }
            }
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
            }
        }
        else
        {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitAnd_expr(MIDL1Parser.And_exprContext ct) {
        int n = ct.getChildCount();
        if(n > 1) {
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append("&(").append('\n').append(repeat("    ", Math.max(0, level+1)));
                level++;
                visit(ct.getChild(i - 1));
                level--;
                if (i == n - 2)
                {
                    level++;
                    visit(ct.getChild(i + 1));
                    level--;
                }
            }
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
            }
        }
        else
        {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitShift_expr(MIDL1Parser.Shift_exprContext ct) {
        int n = ct.getChildCount();
        if(n > 1) {
            for (int i = 1; i < n; i += 2) {
                //>>或<<
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(ct.getChild(i).getText()).append("(").append('\n').append(repeat("    ", Math.max(0, level+1)));
                level++;
                visit(ct.getChild(i - 1));
                astParseTree.append(" ");
                level--;
                if (i == n - 2)
                {
                    level++;
                    visit(ct.getChild(i + 1));
                    level--;
                }
            }
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
            }
        }
        else
        {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitAdd_expr(MIDL1Parser.Add_exprContext ct) {
        int n = ct.getChildCount();
        if(n > 1) {
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(ct.getChild(i).getText()).append("(").append('\n').append(repeat("    ", Math.max(0, level+1)));
                level++;
                visit(ct.getChild(i - 1));
                astParseTree.append(" ");
                level--;
                if (i == n - 2)
                {
                    level++;
                    visit(ct.getChild(i + 1));
                    level--;
                }
            }
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
            }
        }
        else
        {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitMult_expr(MIDL1Parser.Mult_exprContext ct) {
        int n = ct.getChildCount();
        if(n > 1) {
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(ct.getChild(i).getText()).append("(").append('\n').append(repeat("    ", Math.max(0, level+1)));
                level++;
                visit(ct.getChild(i - 1));
                astParseTree.append(" ");
                level--;
                if (i == n - 2)
                {
                    level++;
                    visit(ct.getChild(i + 1));
                    level--;
                }
            }
            for (int i = 1; i < n; i += 2) {
                astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
            }
        }
        else
        {
            visit(ct.getChild(0));
        }
        return null;
    }


    @Override
    public String visitUnary_expr(MIDL1Parser.Unary_exprContext ct) {

        if (ct.getChildCount() != 1) {
            astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(ct.getChild(0).getText()).append("(").append('\n').append(repeat("    ", Math.max(0, level+1)));
        }
        level++;
        visit(ct.literal());
        level--;
        if (ct.getChildCount() != 1) {
            astParseTree.append('\n').append(repeat("    ", Math.max(0, level))).append(")");
        }
        return null;
    }

    @Override
    public String visitLiteral(MIDL1Parser.LiteralContext ct) {
        astParseTree.append(ct.getChild(0));
        return null;
    }
}
