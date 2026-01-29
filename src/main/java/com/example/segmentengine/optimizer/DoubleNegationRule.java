package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;

public class DoubleNegationRule implements OptimizationRule {
    @Override
    public Node apply(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        if (logical.getOperator() != LogicalOperator.NOT) {
            return logical;
        }
        Node child = logical.getChildren().get(0);
        if (child instanceof LogicalNode) {
            LogicalNode childLogical = (LogicalNode) child;
            if (childLogical.getOperator() == LogicalOperator.NOT) {
                return childLogical.getChildren().get(0);
            }
        }
        return logical;
    }
}
