package com.example.segmentengine.planner;

import com.example.segmentengine.ast.ComparisonNode;
import com.example.segmentengine.ast.ConstantNode;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.Node;

import java.util.ArrayList;
import java.util.List;

public class PlanBuilder {
    public PlanNode build(Node node) {
        if (node instanceof ComparisonNode) {
            ComparisonNode comparison = (ComparisonNode) node;
            return new ComparisonPlanNode(comparison.getField(), comparison.getOperator(), comparison.getValue());
        }
        if (node instanceof ConstantNode) {
            return new ConstantPlanNode(((ConstantNode) node).getValue());
        }
        if (node instanceof LogicalNode) {
            LogicalNode logical = (LogicalNode) node;
            List<PlanNode> children = new ArrayList<>();
            for (Node child : logical.getChildren()) {
                children.add(build(child));
            }
            return new LogicalPlanNode(logical.getOperator(), children);
        }
        throw new IllegalArgumentException("Unsupported node type: " + node.getClass().getSimpleName());
    }
}
