package com.example.segmentengine.optimizer;

import com.example.segmentengine.ast.Node;

public interface OptimizationRule {
    Node apply(Node node);
}
