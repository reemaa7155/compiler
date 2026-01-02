package antlr.CSSSympol;


import antlr.CSSAST.*;
import antlr.CSSVisitor.CssVisitor;

public class CssSymbolVisitor implements CssVisitor {

    private CssSymbolTable table = new CssSymbolTable();
    private String currentSelector;

    public CssSymbolTable getTable() {
        return table;
    }

    @Override
    public void visit(CssStylesheetNode node) {
        for (CssASTNode child : node.getChildren()) {
            child.accept(this);
        }
    }

    @Override
    public void visit(CssRuleNode node) {
        currentSelector = node.getSelector();
        for (CssASTNode child : node.getChildren()) {
            child.accept(this);
        }
        currentSelector = null;
    }

    @Override
    public void visitBlock(CssBlockNode node) {
        for (CssASTNode child : node.getChildren()) {
            child.accept(this);
        }
    }

    @Override
    public void visit(CssDeclarationNode node) {
        if (currentSelector != null) {
            table.addDeclaration(
                    currentSelector,
                    node.getProperty(),
                    node.getText()
            );
        }
    }

    @Override
    public void visit(CssAtRuleNode node) {
        table.enterScope("@media " + node.getCondition());

        for (CssASTNode child : node.getChildren()) {
            child.accept(this);
        }

        table.exitScope();
    }

    @Override public void visit(CssFunctionCallNode node) {}
    @Override public void visit(CssValueNode node) {}
    @Override public void visit(CssMediaConditionNode node) {}
}
