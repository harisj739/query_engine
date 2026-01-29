package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.ConstantNode;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;

public class ConstantFoldingRule implements OptimizationRule {
    @Override
    public Node apply(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        if (logical.getOperator() == LogicalOperator.NOT) {
            Node child = logical.getChildren().get(0);
            if (child instanceof ConstantNode) {
                return new ConstantNode(!((ConstantNode) child).getValue());
            }
            return logical;
        }
        boolean allConstants = true;
        for (Node child : logical.getChildren()) {
            if (!(child instanceof ConstantNode)) {
                allConstants = false;
                break;
            }
        }
        if (!allConstants) {
            return logical;
        }
        boolean result = logical.getOperator() == LogicalOperator.AND;
        for (Node child : logical.getChildren()) {
            boolean value = ((ConstantNode) child).getValue();
            if (logical.getOperator() == LogicalOperator.AND) {
                result = result && value;
            } else {
                result = result || value;
            }
        }
        return new ConstantNode(result);
    }
}
