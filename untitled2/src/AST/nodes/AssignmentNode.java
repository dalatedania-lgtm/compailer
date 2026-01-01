package AST.nodes;

import AST.AbstractNode;
import AST.AstVisitor;
import AST.ContentNode;
import AST.ExpressionNode;

public class AssignmentNode extends AbstractNode implements ContentNode {

    private final String variableName;
    private final ExpressionNode valueExpression;

    public AssignmentNode(String variableName, ExpressionNode valueExpression, int lineNumber) {
        super(lineNumber);
        this.variableName = variableName;
        this.valueExpression = valueExpression;
    }

    public String getVariableName() {
        return variableName;
    }

    public ExpressionNode getValueExpression() {
        return valueExpression;
    }

    @Override
    public void accept(AstVisitor visitor) {
        visitor.visitAssignmentNode(this);
    }
}