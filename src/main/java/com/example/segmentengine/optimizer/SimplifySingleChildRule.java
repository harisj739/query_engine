package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;

public class SimplifySingleChildRule implements OptimizationRule {
    @Override
    public Node apply(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        if (logical.getOperator() == LogicalOperator.NOT) {
            return logical;
        }
        if (logical.getChildren().size() == 1) {
            return logical.getChildren().get(0);
        }
        return logical;
    }
}
