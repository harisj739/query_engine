package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.ConstantNode;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;

import java.util.ArrayList;
import java.util.List;

public class ShortCircuitRule implements OptimizationRule {
    @Override
    public Node apply(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        if (logical.getOperator() == LogicalOperator.NOT) {
            return logical;
        }

        List<Node> retained = new ArrayList<>();
        for (Node child : logical.getChildren()) {
            if (child instanceof ConstantNode) {
                boolean value = ((ConstantNode) child).getValue();
                if (logical.getOperator() == LogicalOperator.AND && !value) {
                    return new ConstantNode(false);
                }
                if (logical.getOperator() == LogicalOperator.OR && value) {
                    return new ConstantNode(true);
                }
                if (logical.getOperator() == LogicalOperator.AND && value) {
                    continue;
                }
                if (logical.getOperator() == LogicalOperator.OR && !value) {
                    continue;
                }
            }
            retained.add(child);
        }
        if (retained.isEmpty()) {
            return new ConstantNode(logical.getOperator() == LogicalOperator.AND);
        }
        return new LogicalNode(logical.getOperator(), retained);
    }
}
