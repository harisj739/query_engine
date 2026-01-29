package com.example.segmentengine.planner;

import com.example.segmentengine.model.User;

public class ConstantPlanNode implements PlanNode {
    private final boolean value;

    public ConstantPlanNode(boolean value) {
        this.value = value;
    }

    @Override
    public boolean evaluate(User user) {
        return value;
    }
}
