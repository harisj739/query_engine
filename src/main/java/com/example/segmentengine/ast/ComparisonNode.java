package com.example.segmentengine.ast;

import java.util.Objects;

public class ComparisonNode implements Node {
    private final Field field;
    private final ComparisonOperator operator;
    private final Object value;

    public ComparisonNode(Field field, ComparisonOperator operator, Object value) {
        this.field = Objects.requireNonNull(field, "field");
        this.operator = Objects.requireNonNull(operator, "operator");
        this.value = Objects.requireNonNull(value, "value");
    }

    public Field getField() {
        return field;
    }

    public ComparisonOperator getOperator() {
        return operator;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public <T> T accept(NodeVisitor<T> visitor) {
        return visitor.visitComparison(this);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComparisonNode)) {
            return false;
        }
        ComparisonNode that = (ComparisonNode) other;
        return field == that.field && operator == that.operator && value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(field, operator, value);
    }
}
