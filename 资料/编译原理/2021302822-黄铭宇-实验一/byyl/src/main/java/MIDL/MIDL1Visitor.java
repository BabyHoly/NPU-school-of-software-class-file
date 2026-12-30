// Generated from E:/ideaiu/byyl/src/main/G4/MIDL1.g4 by ANTLR 4.13.1
package MIDL;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link MIDL1Parser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface MIDL1Visitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#specification}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpecification(MIDL1Parser.SpecificationContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#definition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefinition(MIDL1Parser.DefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#module}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModule(MIDL1Parser.ModuleContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#type_decl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_decl(MIDL1Parser.Type_declContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#struct_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStruct_type(MIDL1Parser.Struct_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#member_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMember_list(MIDL1Parser.Member_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType_spec(MIDL1Parser.Type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#scoped_name}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitScoped_name(MIDL1Parser.Scoped_nameContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#base_type_spec}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBase_type_spec(MIDL1Parser.Base_type_specContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#floating_pt_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFloating_pt_type(MIDL1Parser.Floating_pt_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#integer_type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitInteger_type(MIDL1Parser.Integer_typeContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#signed_int}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSigned_int(MIDL1Parser.Signed_intContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#unsigned_int}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnsigned_int(MIDL1Parser.Unsigned_intContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#declarators}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarators(MIDL1Parser.DeclaratorsContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclarator(MIDL1Parser.DeclaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#simple_declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimple_declarator(MIDL1Parser.Simple_declaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#array_declarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArray_declarator(MIDL1Parser.Array_declaratorContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#exp_list}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExp_list(MIDL1Parser.Exp_listContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#or_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOr_expr(MIDL1Parser.Or_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#xor_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitXor_expr(MIDL1Parser.Xor_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#and_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAnd_expr(MIDL1Parser.And_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#shift_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShift_expr(MIDL1Parser.Shift_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#add_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdd_expr(MIDL1Parser.Add_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#mult_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMult_expr(MIDL1Parser.Mult_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#unary_expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnary_expr(MIDL1Parser.Unary_exprContext ctx);
	/**
	 * Visit a parse tree produced by {@link MIDL1Parser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(MIDL1Parser.LiteralContext ctx);
}