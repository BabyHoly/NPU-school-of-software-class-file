// Generated from E:/ideaiu/byyl/src/main/G4/MIDL1.g4 by ANTLR 4.13.1
package MIDL;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link MIDL1Parser}.
 */
public interface MIDL1Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#specification}.
	 * @param ctx the parse tree
	 */
	void enterSpecification(MIDL1Parser.SpecificationContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#specification}.
	 * @param ctx the parse tree
	 */
	void exitSpecification(MIDL1Parser.SpecificationContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#definition}.
	 * @param ctx the parse tree
	 */
	void enterDefinition(MIDL1Parser.DefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#definition}.
	 * @param ctx the parse tree
	 */
	void exitDefinition(MIDL1Parser.DefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#module}.
	 * @param ctx the parse tree
	 */
	void enterModule(MIDL1Parser.ModuleContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#module}.
	 * @param ctx the parse tree
	 */
	void exitModule(MIDL1Parser.ModuleContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#type_decl}.
	 * @param ctx the parse tree
	 */
	void enterType_decl(MIDL1Parser.Type_declContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#type_decl}.
	 * @param ctx the parse tree
	 */
	void exitType_decl(MIDL1Parser.Type_declContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#struct_type}.
	 * @param ctx the parse tree
	 */
	void enterStruct_type(MIDL1Parser.Struct_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#struct_type}.
	 * @param ctx the parse tree
	 */
	void exitStruct_type(MIDL1Parser.Struct_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#member_list}.
	 * @param ctx the parse tree
	 */
	void enterMember_list(MIDL1Parser.Member_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#member_list}.
	 * @param ctx the parse tree
	 */
	void exitMember_list(MIDL1Parser.Member_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#type_spec}.
	 * @param ctx the parse tree
	 */
	void enterType_spec(MIDL1Parser.Type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#type_spec}.
	 * @param ctx the parse tree
	 */
	void exitType_spec(MIDL1Parser.Type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#scoped_name}.
	 * @param ctx the parse tree
	 */
	void enterScoped_name(MIDL1Parser.Scoped_nameContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#scoped_name}.
	 * @param ctx the parse tree
	 */
	void exitScoped_name(MIDL1Parser.Scoped_nameContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#base_type_spec}.
	 * @param ctx the parse tree
	 */
	void enterBase_type_spec(MIDL1Parser.Base_type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#base_type_spec}.
	 * @param ctx the parse tree
	 */
	void exitBase_type_spec(MIDL1Parser.Base_type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#floating_pt_type}.
	 * @param ctx the parse tree
	 */
	void enterFloating_pt_type(MIDL1Parser.Floating_pt_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#floating_pt_type}.
	 * @param ctx the parse tree
	 */
	void exitFloating_pt_type(MIDL1Parser.Floating_pt_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#integer_type}.
	 * @param ctx the parse tree
	 */
	void enterInteger_type(MIDL1Parser.Integer_typeContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#integer_type}.
	 * @param ctx the parse tree
	 */
	void exitInteger_type(MIDL1Parser.Integer_typeContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#signed_int}.
	 * @param ctx the parse tree
	 */
	void enterSigned_int(MIDL1Parser.Signed_intContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#signed_int}.
	 * @param ctx the parse tree
	 */
	void exitSigned_int(MIDL1Parser.Signed_intContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#unsigned_int}.
	 * @param ctx the parse tree
	 */
	void enterUnsigned_int(MIDL1Parser.Unsigned_intContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#unsigned_int}.
	 * @param ctx the parse tree
	 */
	void exitUnsigned_int(MIDL1Parser.Unsigned_intContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#declarators}.
	 * @param ctx the parse tree
	 */
	void enterDeclarators(MIDL1Parser.DeclaratorsContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#declarators}.
	 * @param ctx the parse tree
	 */
	void exitDeclarators(MIDL1Parser.DeclaratorsContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#declarator}.
	 * @param ctx the parse tree
	 */
	void enterDeclarator(MIDL1Parser.DeclaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#declarator}.
	 * @param ctx the parse tree
	 */
	void exitDeclarator(MIDL1Parser.DeclaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#simple_declarator}.
	 * @param ctx the parse tree
	 */
	void enterSimple_declarator(MIDL1Parser.Simple_declaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#simple_declarator}.
	 * @param ctx the parse tree
	 */
	void exitSimple_declarator(MIDL1Parser.Simple_declaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#array_declarator}.
	 * @param ctx the parse tree
	 */
	void enterArray_declarator(MIDL1Parser.Array_declaratorContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#array_declarator}.
	 * @param ctx the parse tree
	 */
	void exitArray_declarator(MIDL1Parser.Array_declaratorContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#exp_list}.
	 * @param ctx the parse tree
	 */
	void enterExp_list(MIDL1Parser.Exp_listContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#exp_list}.
	 * @param ctx the parse tree
	 */
	void exitExp_list(MIDL1Parser.Exp_listContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#or_expr}.
	 * @param ctx the parse tree
	 */
	void enterOr_expr(MIDL1Parser.Or_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#or_expr}.
	 * @param ctx the parse tree
	 */
	void exitOr_expr(MIDL1Parser.Or_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#xor_expr}.
	 * @param ctx the parse tree
	 */
	void enterXor_expr(MIDL1Parser.Xor_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#xor_expr}.
	 * @param ctx the parse tree
	 */
	void exitXor_expr(MIDL1Parser.Xor_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#and_expr}.
	 * @param ctx the parse tree
	 */
	void enterAnd_expr(MIDL1Parser.And_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#and_expr}.
	 * @param ctx the parse tree
	 */
	void exitAnd_expr(MIDL1Parser.And_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#shift_expr}.
	 * @param ctx the parse tree
	 */
	void enterShift_expr(MIDL1Parser.Shift_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#shift_expr}.
	 * @param ctx the parse tree
	 */
	void exitShift_expr(MIDL1Parser.Shift_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#add_expr}.
	 * @param ctx the parse tree
	 */
	void enterAdd_expr(MIDL1Parser.Add_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#add_expr}.
	 * @param ctx the parse tree
	 */
	void exitAdd_expr(MIDL1Parser.Add_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#mult_expr}.
	 * @param ctx the parse tree
	 */
	void enterMult_expr(MIDL1Parser.Mult_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#mult_expr}.
	 * @param ctx the parse tree
	 */
	void exitMult_expr(MIDL1Parser.Mult_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#unary_expr}.
	 * @param ctx the parse tree
	 */
	void enterUnary_expr(MIDL1Parser.Unary_exprContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#unary_expr}.
	 * @param ctx the parse tree
	 */
	void exitUnary_expr(MIDL1Parser.Unary_exprContext ctx);
	/**
	 * Enter a parse tree produced by {@link MIDL1Parser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(MIDL1Parser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link MIDL1Parser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(MIDL1Parser.LiteralContext ctx);
}