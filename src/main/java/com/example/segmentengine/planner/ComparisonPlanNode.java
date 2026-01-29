package com.example.segmentengine.planner;

import com.example.segmentengine.ast.ComparisonOperator;
import com.example.segmentengine.ast.Field;
import com.example.segmentengine.model.User;

public class ComparisonPlanNode implements PlanNode {
    private final Field field;
    private final ComparisonOperator operator;
    private final Object value;

    public ComparisonPlanNode(Field field, ComparisonOperator operator, Object value) {
        this.field = field;
        this.operator = operator;
        this.value = value;
    }

    @Override
    public boolean evaluate(User user) {
        Object fieldValue = extractValue(user);
        if (fieldValue == null) {
            return false;
        }
        switch (operator) {
            case EQ:
                return fieldValue.equals(value);
            case NE:
                return !fieldValue.equals(value);
            case GT:
                return compare(fieldValue, value) > 0;
            case GTE:
                return compare(fieldValue, value) >= 0;
            case LT:
                return compare(fieldValue, value) < 0;
            case LTE:
                return compare(fieldValue, value) <= 0;
            default:
                return false;
        }
    }

    private Object extractValue(User user) {
        return switch (field) {
            case AGE -> user.getAge();
            case COUNTRY -> user.getCountry();
            case SCORE -> user.getScore();
            case IS_ACTIVE -> user.getIsActive();
        };
    }

    @SuppressWarnings("unchecked")
    private int compare(Object left, Object right) {
        if (!(left instanceof Comparable)) {
            throw new IllegalStateException("Field " + field.getName() + " is not comparable");
        }
        return ((Comparable<Object>) left).compareTo(right);
    }
}
