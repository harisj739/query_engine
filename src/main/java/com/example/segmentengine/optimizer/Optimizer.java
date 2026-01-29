package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.Node;

import java.util.ArrayList;
import java.util.List;

public class Optimizer {
    private final List<OptimizationRule> rules;

    public Optimizer() {
        this.rules = List.of(
                new FlattenLogicalRule(),
                new RemoveRedundantRule(),
                new ShortCircuitRule(),
                new ConstantFoldingRule(),
                new SimplifySingleChildRule(),
                new DoubleNegationRule()
        );
    }

    public Node optimize(Node node) {
        Node current = node;
        for (int i = 0; i < 10; i++) {
            Node rewritten = rewrite(current);
            if (rewritten.equals(current)) {
                return rewritten;
            }
            current = rewritten;
        }
        return current;
    }

    private Node rewrite(Node node) {
        Node rewritten = applyToChildren(node);
        for (OptimizationRule rule : rules) {
            rewritten = rule.apply(rewritten);
        }
        return rewritten;
    }

    private Node applyToChildren(Node node) {
        if (!(node instanceof LogicalNode)) {
            return node;
        }
        LogicalNode logical = (LogicalNode) node;
        List<Node> updated = new ArrayList<>();
        for (Node child : logical.getChildren()) {
            updated.add(rewrite(child));
        }
        return new LogicalNode(logical.getOperator(), updated);
    }
}
