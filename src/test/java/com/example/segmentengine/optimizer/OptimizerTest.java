package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.ComparisonNode;
import com.example.segmentengine.ast.ComparisonOperator;
import com.example.segmentengine.ast.ConstantNode;
import com.example.segmentengine.ast.Field;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OptimizerTest {
    private final Optimizer optimizer = new Optimizer();

    @Test
    void flattensAndRemovesRedundant() {
        Node predicate = new ComparisonNode(Field.AGE, ComparisonOperator.GT, 18);
        Node nested = new LogicalNode(LogicalOperator.AND, List.of(predicate, predicate));
        Node root = new LogicalNode(LogicalOperator.AND, List.of(nested, predicate));

        Node optimized = optimizer.optimize(root);
        assertTrue(optimized instanceof LogicalNode);
        LogicalNode logical = (LogicalNode) optimized;
        assertEquals(1, logical.getChildren().size());
    }

    @Test
    void shortCircuitsFalse() {
        Node root = new LogicalNode(LogicalOperator.AND, List.of(new ConstantNode(true), new ConstantNode(false)));
        Node optimized = optimizer.optimize(root);
        assertTrue(optimized instanceof ConstantNode);
        assertEquals(false, ((ConstantNode) optimized).getValue());
    }
}
