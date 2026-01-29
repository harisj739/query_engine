package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;

import java.util.ArrayList;
import java.util.List;

public class FlattenLogicalRule implements OptimizationRule {
    @Override
    public Node apply(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        if (logical.getOperator() == LogicalOperator.NOT) {
            return logical;
        }

        List<Node> flattened = new ArrayList<>();
        for (Node child : logical.getChildren()) {
            if (child instanceof LogicalNode) {
                LogicalNode childLogical = (LogicalNode) child;
                if (childLogical.getOperator() == logical.getOperator()) {
                    flattened.addAll(childLogical.getChildren());
                    continue;
                }
            }
            flattened.add(child);
        }
        return new LogicalNode(logical.getOperator(), flattened);
    }
}
