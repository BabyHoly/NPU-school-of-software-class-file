package check;

import MIDL.*;
import java.util.ArrayList;

import symtab.SymbolEntry;
import symtab.SymbolRegistry;

public class SemanticAnalyzer extends MIDL1BaseVisitor<String> {
    public SymbolRegistry symbolRegistry = new SymbolRegistry();
    public DiagnosticLogger diagnosticLogger = new DiagnosticLogger();
    public static final int redefined = 0;
    public static final int undefined = 1;
    public static final int typeError = 2;
    public static final int overflow = 3;
    public static final int outIndex = 4;
    public ArrayList<String> tempModule = new ArrayList();
    public ArrayList<String> tempStruct = new ArrayList();
    public SymbolEntry tempNode = new SymbolEntry();
    public String lastStruct = "";
    public ArrayList<SymbolEntry> tempNodes = new ArrayList();
    public boolean isPos = true;
    public boolean abandoned = false;

    public SemanticAnalyzer() {
    }

    public String typeLoc(String type) {
        if (type.startsWith("Array")) {
            type = type.substring(6, type.length() - 1);
        }

        switch (type) {
            case "float":
            case "double":
            case "long double":
                return "FLOATING_PT";
            case "unsigned short":
            case "uint16":
            case "unsigned long":
            case "uint32":
            case "unsigned long long":
            case "uint64":
            case "uint8":
            case "short":
            case "int16":
            case "long":
            case "int32":
            case "long long":
            case "int64":
            case "int8":
                return "INTEGER";
            case "char":
                return "CHAR";
            case "string":
                return "STRING";
            case "boolean":
                return "BOOLEAN";
            default:
                return "SCOPED";
        }
    }

    public String visitSpecification(MIDL1Parser.SpecificationContext ctx) {
        for (int i = 0; i < ctx.getChildCount(); ++i) {
            this.tempModule.clear();
            this.visit(ctx.getChild(i));
        }
        return null;
    }

    public String visitDefinition(MIDL1Parser.DefinitionContext ctx) {
        this.visit(ctx.getChild(0));
        if (ctx.getChild(0).getText().startsWith("struct")) {
            if (!this.tempStruct.isEmpty()) {
                this.tempStruct.remove(this.tempStruct.size() - 1);
            }
            if (!this.tempModule.isEmpty()) {
                this.tempModule.remove(this.tempModule.size() - 1);
            }
        }
        return null;
    }

    public String visitModule(MIDL1Parser.ModuleContext ctx) {
        String moduleName = ctx.getChild(1).getText();
        SymbolEntry symbolEntry = new SymbolEntry();
        symbolEntry.setName(moduleName);
        symbolEntry.setType("module");
        if (!this.tempModule.isEmpty()) {
            symbolEntry.setModuleName(this.tempModule.toString());
        }

        SymbolEntry result = this.symbolRegistry.lookupSt(symbolEntry);
        if (result == null) {
            this.symbolRegistry.insertST(symbolEntry);
        } else {
            this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), "module", moduleName, 0, null);
        }

        this.tempModule.add(moduleName);
        for (int i = 3; i < ctx.getChildCount() - 1; ++i) {
            this.visit(ctx.getChild(i));
        }
        return null;
    }

    public String visitType_decl(MIDL1Parser.Type_declContext ctx) {
        if (ctx.getChildCount() == 1) {
            this.lastStruct = "";
            this.tempStruct.clear();
            this.visit(ctx.getChild(0));
        } else {
            String typeName = ctx.getChild(1).getText();
            SymbolEntry symbolEntry = new SymbolEntry();
            symbolEntry.setName(typeName);
            symbolEntry.setType("struct");
            if (!this.tempModule.isEmpty()) {
                symbolEntry.setModuleName(this.tempModule.toString());
            }

            SymbolEntry result = this.symbolRegistry.lookupSt(symbolEntry);
            if (result == null) {
                this.symbolRegistry.insertST(symbolEntry);
            } else {
                this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), "struct", typeName, 0, null);
            }
        }
        return null;
    }
    public String visitStruct_type(MIDL1Parser.Struct_typeContext ctx) {
        SymbolEntry sn = new SymbolEntry();
        sn.setName(ctx.getChild(1).getText());
        sn.setType("struct");
        if (this.tempStruct.size() > 0) {
            sn.setStructName(this.tempStruct.toString());
        }

        if (this.tempModule.size() > 0) {
            sn.setModuleName(this.tempModule.toString());
        }

        SymbolEntry result = this.symbolRegistry.lookupSt(sn);
        if (result == null) {
            this.symbolRegistry.insertST(sn);
        } else {
            this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), "struct", ctx.getChild(1).getText(), 0, (String)null);
        }

        this.tempStruct.add(ctx.getChild(1).getText());
        this.lastStruct = (String)this.tempStruct.get(this.tempStruct.size() - 1);
        this.visit(ctx.getChild(3));
        this.lastStruct = (String)this.tempStruct.get(this.tempStruct.size() - 1);
        this.tempStruct.remove(this.tempStruct.size() - 1);
        return null;
    }

    public String visitMember_list(MIDL1Parser.Member_listContext ctx) {
        int n = ctx.getChildCount();
        if (n == 0) {
            return null;
        } else {
            for(int i = 0; i < n / 3; ++i) {
                this.visit(ctx.getChild(3 * i));
                this.visit(ctx.getChild(3 * i + 1));
                this.lastStruct = "";
                this.tempNode = new SymbolEntry();
            }

            return null;
        }
    }

    public String visitType_spec(MIDL1Parser.Type_specContext ctx) {
        this.visit(ctx.getChild(0));
        return null;
    }

    public String visitScoped_name(MIDL1Parser.Scoped_nameContext ctx) {
        int startIndex = ctx.getChild(0).getText().equals("::") ? 1 : 0;
        ArrayList<String> namespaces = collectNamespaces(ctx, startIndex);
        String structName = ctx.getChild(ctx.getChildCount() - 1).getText();
        String moduleName = deriveModuleName(namespaces);

        SymbolEntry symbolEntry = createSymbolNode(structName, moduleName);
        processSymbol(ctx, symbolEntry);

        return null;
    }

    private ArrayList<String> collectNamespaces(MIDL1Parser.Scoped_nameContext ctx, int startIndex) {
        ArrayList<String> namespaces = new ArrayList<>();
        for (int i = startIndex; i < ctx.getChildCount() - 2; i += 2) {
            namespaces.add(ctx.getChild(i).getText());
        }
        return namespaces;
    }

    private String deriveModuleName(ArrayList<String> namespaces) {
        if (namespaces.isEmpty()) {
            return this.tempModule.toString();
        }
        return String.join("::", namespaces);
    }

    private SymbolEntry createSymbolNode(String name, String moduleName) {
        SymbolEntry symbolEntry = new SymbolEntry();
        symbolEntry.setName(name);
        symbolEntry.setType("struct");
        if (moduleName != null) {
            symbolEntry.setModuleName(moduleName);
        }
        return symbolEntry;
    }

    private void processSymbol(MIDL1Parser.Scoped_nameContext ctx, SymbolEntry symbolEntry) {
        SymbolEntry res = this.symbolRegistry.lookupSt(symbolEntry);
        if (res == null) {
            this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), "struct", symbolEntry.getName(), 1, null);
        } else {
            this.tempNode.setType(res.getModuleName() + "::" + res.getStructName() + "::" + symbolEntry.getName());
            this.tempNode.setStructName(res.getStructName());
            this.tempNode.setModuleName(symbolEntry.getModuleName());
        }
    }


    public String visitBase_type_spec(MIDL1Parser.Base_type_specContext ctx) {
        if (ctx.getChild(0).getChildCount() == 0) {
            this.tempNode.setType(ctx.getChild(0).getText());
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitFloating_pt_type(MIDL1Parser.Floating_pt_typeContext ctx) {
        this.tempNode.setType(ctx.getChild(0).getText());
        return null;
    }

    public String visitInteger_type(MIDL1Parser.Integer_typeContext ctx) {
        this.visit(ctx.getChild(0));
        return null;
    }

    public String visitSigned_int(MIDL1Parser.Signed_intContext ctx) {
        this.tempNode.setType(ctx.getChild(0).getText());
        return null;
    }

    public String visitUnsigned_int(MIDL1Parser.Unsigned_intContext ctx) {
        this.tempNode.setType(ctx.getChild(0).getText());
        return null;
    }

    public String visitDeclarators(MIDL1Parser.DeclaratorsContext ctx) {
        int n = ctx.getChildCount();

        for(int i = 0; i < n; ++i) {
            if (ctx.getChild(i).getChildCount() != 0) {
                this.abandoned = false;
                this.visit(ctx.getChild(i));
                if (this.tempNodes.size() > 0 && !this.abandoned) {
                    this.symbolRegistry.insertST((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1));
                }
            }
        }

        this.tempNodes.clear();
        return null;
    }

    public String visitDeclarator(MIDL1Parser.DeclaratorContext ctx) {
        this.visit(ctx.getChild(0));
        return null;
    }

    public String visitSimple_declarator(MIDL1Parser.Simple_declaratorContext ctx) {
        SymbolEntry sn = new SymbolEntry();
        sn.setName(ctx.getChild(0).getText());

        if (!this.tempModule.isEmpty()) {
            sn.setModuleName(this.tempModule.toString());
        }

        if (this.tempNode.getType() == null) {
            this.tempNode.setType(this.lastStruct);
        }

        if (!this.tempStruct.isEmpty()) {
            sn.setStructName(this.tempStruct.toString());
        }

        SymbolEntry existingSymbol = this.symbolRegistry.lookupSt(sn);
        if (existingSymbol != null) {
            this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), this.tempNode.getType(), ctx.getChild(0).getText(), 0, null);
            return null;
        }

        sn.setType(this.tempNode.getType());
        if (ctx.getChildCount() == 1 && !sn.getType().isEmpty()) {
            this.symbolRegistry.insertST(sn);
        } else if (ctx.getChildCount() > 1) {
            this.tempNodes.add(sn);
            this.visit(ctx.or_expr()); // Move inside conditional to ensure it only runs when necessary
        }

        return null;
    }

    public String visitArray_declarator(MIDL1Parser.Array_declaratorContext ctx) {
        SymbolEntry sn = new SymbolEntry();
        sn.setName(ctx.getChild(0).getText());
        sn.setStructName(this.tempStruct.toString());
        sn.setModuleName(this.tempModule.toString());
        SymbolEntry res = this.symbolRegistry.lookupSt(sn);

        if (res != null) {
            this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), sn.getType(), ctx.getChild(0).getText(), 0, null);
        } else {
            sn.setType("Array<" + this.tempNode.getType() + ">");
            this.tempNodes.add(sn);
            this.visit(ctx.getChild(2));
            String arrayLength = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
            if (arrayLength != null) {
                String evaluatedLength = ExpressionEvaluator.calAns(arrayLength, "INTEGER", true);
                if (evaluatedLength.equals("overflow") || evaluatedLength.equals("TypeError")) {
                    this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), "INTEGER", arrayLength, 3, null);
                    this.abandoned = true;
                } else {
                    sn.setVal(evaluatedLength + "#");
                    if (ctx.getChildCount() > 4) {
                        int elementsCount = countElements(ctx.exp_list());
                        if (elementsCount > Integer.parseInt(evaluatedLength)) {
                            this.diagnosticLogger.addError(ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine(), "Array", sn.getName(), 4, null);
                            this.abandoned = true;
                        }
                        this.visit(ctx.exp_list());
                    }
                }
            }
        }

        return null;
    }

    private int countElements(MIDL1Parser.Exp_listContext expList) {
        int count = 0;
        for (int i = 0; i < expList.getChildCount(); i++) {
            if (expList.getChild(i).getChildCount() > 0) {
                count++;
            }
        }
        return count;
    }


    public String visitExp_list(MIDL1Parser.Exp_listContext ctx) {
        int n = ctx.getChildCount();

        for(int i = 0; i < n; ++i) {
            if (ctx.getChild(i).getChildCount() > 0) {
                this.visit(ctx.getChild(i));
                String preValues = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preValues + "#");
            }
        }

        return null;
    }

    public String visitOr_expr(MIDL1Parser.Or_exprContext ctx) {
        int n = ctx.getChildCount();
        if (n > 1) {
            for(int i = 1; i < n; i += 2) {
                this.visit(ctx.getChild(i - 1));
                String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + "|");
                if (i == n - 2) {
                    this.visit(ctx.getChild(i + 1));
                }
            }
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitXor_expr(MIDL1Parser.Xor_exprContext ctx) {
        int n = ctx.getChildCount();
        if (n > 1) {
            for(int i = 1; i < n; i += 2) {
                this.visit(ctx.getChild(i - 1));
                String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + "^");
                if (i == n - 2) {
                    this.visit(ctx.getChild(i + 1));
                }
            }
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitAnd_expr(MIDL1Parser.And_exprContext ctx) {
        int n = ctx.getChildCount();
        if (n > 1) {
            for(int i = 1; i < n; i += 2) {
                this.visit(ctx.getChild(i - 1));
                String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + "&");
                if (i == n - 2) {
                    this.visit(ctx.getChild(i + 1));
                }
            }
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitShift_expr(MIDL1Parser.Shift_exprContext ctx) {
        int n = ctx.getChildCount();
        if (n > 1) {
            for(int i = 1; i < n; i += 2) {
                this.visit(ctx.getChild(i - 1));
                String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + ctx.getChild(i).getText());
                if (i == n - 2) {
                    this.visit(ctx.getChild(i + 1));
                }
            }
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitAdd_expr(MIDL1Parser.Add_exprContext ctx) {
        int n = ctx.getChildCount();
        if (n > 1) {
            for(int i = 1; i < n; i += 2) {
                this.visit(ctx.getChild(i - 1));
                String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + ctx.getChild(i).getText());
                if (i == n - 2) {
                    this.visit(ctx.getChild(i + 1));
                }
            }
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitMult_expr(MIDL1Parser.Mult_exprContext ctx) {
        int n = ctx.getChildCount();
        if (n > 1) {
            for(int i = 1; i < n; i += 2) {
                this.visit(ctx.getChild(i - 1));
                String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + ctx.getChild(i).getText());
                if (i == n - 2) {
                    this.visit(ctx.getChild(i + 1));
                }
            }
        } else {
            this.visit(ctx.getChild(0));
        }

        return null;
    }

    public String visitUnary_expr(MIDL1Parser.Unary_exprContext ctx) {
        if (ctx.getChild(0).getText().equals("-")) {
            this.isPos = false;
        } else if (ctx.getChild(0).getText().equals("+")) {
            this.isPos = true;
        }

        if (ctx.getChildCount() != 1) {
            String preVal = ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).getVal();
            if (preVal == null) {
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(ctx.getChild(0).getText());
            } else {
                ((SymbolEntry)this.tempNodes.get(this.tempNodes.size() - 1)).setVal(preVal + ctx.getChild(0).getText());
            }
        }

        this.visit(ctx.literal());
        return null;
    }

    public String visitLiteral(MIDL1Parser.LiteralContext ctx) {
        String checkType = getLastSymbolNode().getType();
        String nodeValue = ctx.getChild(0).getText();
        boolean typeTrue = false;

        if (isValidType(ctx, checkType)) {
            if (ctx.INTEGER() != null) {
                typeTrue = handleIntegerType(ctx, nodeValue);
            } else {
                typeTrue = true; // For other types, if type matches, it's okay
            }
        }

        if (!typeTrue) {
            this.abandoned = true;
        } else {
            updateSymbolValue(nodeValue);
        }

        return null;
    }

    private boolean isValidType(MIDL1Parser.LiteralContext ctx, String checkType) {
        String expectedType = getExpectedType(ctx);
        if (!this.typeLoc(checkType).equals(expectedType)) {
            this.diagnosticLogger.addError(getErrorPosition(ctx), expectedType, ctx.getChild(0).getText(), 2, this.typeLoc(checkType));
            return false;
        }
        return true;
    }

    private boolean handleIntegerType(MIDL1Parser.LiteralContext ctx, String nodeValue) {
        if (getLastSymbolNode().getType().startsWith("Array") && !this.isPos) {
            this.diagnosticLogger.addError(getErrorPosition(ctx), "INTEGER", "-" + nodeValue, 3, null);
            return false;
        } else if (ExpressionEvaluator.checkOverFlow(nodeValue, this.isPos)) {
            this.diagnosticLogger.addError(getErrorPosition(ctx), "INTEGER", this.isPos ? "" : "-" + nodeValue, 3, null);
            return false;
        }
        return true;
    }

    private void updateSymbolValue(String nodeValue) {
        SymbolEntry lastNode = getLastSymbolNode();
        String preVal = lastNode.getVal();
        lastNode.setVal(preVal == null ? nodeValue : preVal + nodeValue);
    }

    private String getErrorPosition(MIDL1Parser.LiteralContext ctx) {
        return ctx.getStart().getLine() + ":" + ctx.getStart().getCharPositionInLine();
    }

    private String getExpectedType(MIDL1Parser.LiteralContext ctx) {
        if (ctx.INTEGER() != null) return "INTEGER";
        if (ctx.FLOATING_PT() != null) return "FLOATING_PT";
        if (ctx.CHAR() != null) return "CHAR";
        if (ctx.STRING() != null) return "STRING";
        if (ctx.BOOLEAN() != null) return "BOOLEAN";
        return ""; // default case
    }

    private SymbolEntry getLastSymbolNode() {
        return (SymbolEntry) this.tempNodes.get(this.tempNodes.size() - 1);
    }

}
