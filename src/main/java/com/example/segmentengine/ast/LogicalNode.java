package com.example.segmentengine.ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class LogicalNode implements Node {
    private final LogicalOperator operator;
    private final List<Node> children;

    public LogicalNode(LogicalOperator operator, List<Node> children) {
        this.operator = Objects.requireNonNull(operator, "operator");
        this.children = Collections.unmodifiableList(new ArrayList<>(children));
    }

    public LogicalOperator getOperator() {
        return operator;
    }

    public List<Node> getChildren() {
        return children;
    }

    @Override
    public <T> T accept(NodeVisitor<T> visitor) {
        return visitor.visitLogical(this);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LogicalNode)) {
            return false;
        }
        LogicalNode that = (LogicalNode) other;
        return operator == that.operator && children.equals(that.children);
    }

    @Override
    public int hashCode() {
        return Objects.hash(operator, children);
    }
}
