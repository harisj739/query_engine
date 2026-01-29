package com.example.segmentengine.ast;

public interface NodeVisitor<T> {
    T visitLogical(LogicalNode node);

    T visitComparison(ComparisonNode node);

    T visitConstant(ConstantNode node);
}
