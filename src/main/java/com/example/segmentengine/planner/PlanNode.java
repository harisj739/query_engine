package com.example.segmentengine.planner;

import com.example.segmentengine.model.User;

public interface PlanNode {
    boolean evaluate(User user);
}
