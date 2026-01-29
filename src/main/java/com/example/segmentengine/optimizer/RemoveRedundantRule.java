package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public class RemoveRedundantRule implements OptimizationRule {
    @Override
    public Node apply(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        if (logical.getOperator() == LogicalOperator.NOT) {
            return logical;
        }
        LinkedHashSet<Node> unique = new LinkedHashSet<>(logical.getChildren());
        List<Node> deduped = new ArrayList<>(unique);
        return new LogicalNode(logical.getOperator(), deduped);
    }
}
