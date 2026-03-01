// Generated from edu/utexas/cs/alr/parser/Expr.g4 by ANTLR 4.9
package edu.utexas.cs.alr.parser;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ExprParser}.
 */
public interface ExprListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link ExprParser#formula}.
	 * @param ctx the parse tree
	 */
	void enterFormula(ExprParser.FormulaContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#formula}.
	 * @param ctx the parse tree
	 */
	void exitFormula(ExprParser.FormulaContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#obj}.
	 * @param ctx the parse tree
	 */
	void enterObj(ExprParser.ObjContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#obj}.
	 * @param ctx the parse tree
	 */
	void exitObj(ExprParser.ObjContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#lequals}.
	 * @param ctx the parse tree
	 */
	void enterLequals(ExprParser.LequalsContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#lequals}.
	 * @param ctx the parse tree
	 */
	void exitLequals(ExprParser.LequalsContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#lnequals}.
	 * @param ctx the parse tree
	 */
	void enterLnequals(ExprParser.LnequalsContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#lnequals}.
	 * @param ctx the parse tree
	 */
	void exitLnequals(ExprParser.LnequalsContext ctx);
	/**
	 * Enter a parse tree produced by {@link ExprParser#objlist}.
	 * @param ctx the parse tree
	 */
	void enterObjlist(ExprParser.ObjlistContext ctx);
	/**
	 * Exit a parse tree produced by {@link ExprParser#objlist}.
	 * @param ctx the parse tree
	 */
	void exitObjlist(ExprParser.ObjlistContext ctx);
}