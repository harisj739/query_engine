package com.example.segmentengine.ast;

import java.util.Objects;

public class ConstantNode implements Node {
    private final boolean value;

    public ConstantNode(boolean value) {
        this.value = value;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public <T> T accept(NodeVisitor<T> visitor) {
        return visitor.visitConstant(this);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConstantNode)) {
            return false;
        }
        ConstantNode that = (ConstantNode) other;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
