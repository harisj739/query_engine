package com.example.segmentengine.planner;

import com.example.segmentengine.ast.ComparisonNode;
import com.example.segmentengine.ast.ComparisonOperator;
import com.example.segmentengine.ast.ConstantNode;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;
import com.example.segmentengine.ast.NodeVisitor;
import com.example.segmentengine.model.User;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Path;

public class SpecificationBuilder implements NodeVisitor<Specification<User>> {
    public Specification<User> build(Node node) {
        return node.accept(this);
    }

    @Override
    public Specification<User> visitLogical(LogicalNode node) {
        if (node.getOperator() == LogicalOperator.NOT) {
            Specification<User> childSpec = node.getChildren().get(0).accept(this);
            return Specification.not(childSpec);
        }
        Specification<User> combined = null;
        for (Node child : node.getChildren()) {
            Specification<User> childSpec = child.accept(this);
            combined = combined == null ? childSpec : combine(node.getOperator(), combined, childSpec);
        }
        return combined;
    }

    @Override
    public Specification<User> visitComparison(ComparisonNode node) {
        return (root, query, cb) -> {
            Path<Object> path = switch (node.getField()) {
                case AGE -> root.get("age");
                case COUNTRY -> root.get("country");
                case SCORE -> root.get("score");
                case IS_ACTIVE -> root.get("isActive");
            };
            Object value = node.getValue();
            ComparisonOperator operator = node.getOperator();
            return switch (operator) {
                case EQ -> cb.equal(path, value);
                case NE -> cb.notEqual(path, value);
                case GT -> cb.greaterThan(path.as(Comparable.class), (Comparable) value);
                case GTE -> cb.greaterThanOrEqualTo(path.as(Comparable.class), (Comparable) value);
                case LT -> cb.lessThan(path.as(Comparable.class), (Comparable) value);
                case LTE -> cb.lessThanOrEqualTo(path.as(Comparable.class), (Comparable) value);
            };
        };
    }

    @Override
    public Specification<User> visitConstant(ConstantNode node) {
        return (root, query, cb) -> node.getValue() ? cb.conjunction() : cb.disjunction();
    }

    private Specification<User> combine(LogicalOperator operator, Specification<User> left, Specification<User> right) {
        return operator == LogicalOperator.AND ? left.and(right) : left.or(right);
    }
}
