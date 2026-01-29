package com.example.segmentengine.planner;

import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.model.User;

import java.util.List;

public class LogicalPlanNode implements PlanNode {
    private final LogicalOperator operator;
    private final List<PlanNode> children;

    public LogicalPlanNode(LogicalOperator operator, List<PlanNode> children) {
        this.operator = operator;
        this.children = children;
    }

    @Override
    public boolean evaluate(User user) {
        return switch (operator) {
            case AND -> children.stream().allMatch(child -> child.evaluate(user));
            case OR -> children.stream().anyMatch(child -> child.evaluate(user));
            case NOT -> !children.get(0).evaluate(user);
        };
    }
}
