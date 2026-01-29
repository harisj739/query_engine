package com.example.segmentengine.parser;

import com.example.segmentengine.ast.ComparisonNode;
import com.example.segmentengine.ast.ComparisonOperator;
import com.example.segmentengine.ast.ConstantNode;
import com.example.segmentengine.ast.Field;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.example.segmentengine.ast.Node;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.List;

public class SegmentParser {
    public Node parse(JsonNode root) {
        if (root == null || root.isNull()) {
            throw new SemanticException("Segment definition must not be null");
        }
        return parseNode(root);
    }

    private Node parseNode(JsonNode node) {
        if (node.isBoolean()) {
            return new ConstantNode(node.asBoolean());
        }
        if (!node.isObject()) {
            throw new SemanticException("Segment definition must be a JSON object");
        }

        if (node.has("and")) {
            if (node.size() != 1) {
                throw new SemanticException("Logical AND must only contain the 'and' key");
            }
            return parseLogical(node.get("and"), LogicalOperator.AND);
        }
        if (node.has("or")) {
            if (node.size() != 1) {
                throw new SemanticException("Logical OR must only contain the 'or' key");
            }
            return parseLogical(node.get("or"), LogicalOperator.OR);
        }
        if (node.has("not")) {
            if (node.size() != 1) {
                throw new SemanticException("Logical NOT must only contain the 'not' key");
            }
            JsonNode child = node.get("not");
            List<Node> children = new ArrayList<>();
            children.add(parseNode(child));
            return new LogicalNode(LogicalOperator.NOT, children);
        }

        return parseComparison(node);
    }

    private Node parseLogical(JsonNode arrayNode, LogicalOperator operator) {
        if (!arrayNode.isArray()) {
            throw new SemanticException(operator + " expects an array of predicates");
        }
        List<Node> children = new ArrayList<>();
        for (JsonNode child : arrayNode) {
            children.add(parseNode(child));
        }
        if (children.isEmpty()) {
            throw new SemanticException(operator + " must have at least one predicate");
        }
        return new LogicalNode(operator, children);
    }

    private Node parseComparison(JsonNode node) {
        if (!node.has("field") || !node.has("op") || !node.has("value")) {
            throw new SemanticException("Comparison requires field, op, and value");
        }
        if (node.size() != 3) {
            throw new SemanticException("Comparison predicates must only contain field, op, and value");
        }

        String fieldName = node.get("field").asText(null);
        Field field = Field.fromName(fieldName);
        if (field == null) {
            throw new SemanticException("Unknown field: " + fieldName);
        }

        String opSymbol = node.get("op").asText(null);
        ComparisonOperator operator = ComparisonOperator.fromSymbol(opSymbol);
        if (operator == null) {
            throw new SemanticException("Unsupported operator: " + opSymbol);
        }

        validateOperator(field, operator);
        JsonNode valueNode = node.get("value");
        Object value = parseValue(field, valueNode);

        return new ComparisonNode(field, operator, value);
    }

    private Object parseValue(Field field, JsonNode valueNode) {
        Class<?> expected = field.getType();
        if (expected == Integer.class) {
            if (!valueNode.isNumber()) {
                throw new SemanticException("Field " + field.getName() + " expects a number");
            }
            return valueNode.intValue();
        }
        if (expected == Boolean.class) {
            if (!valueNode.isBoolean()) {
                throw new SemanticException("Field " + field.getName() + " expects a boolean");
            }
            return valueNode.booleanValue();
        }
        if (expected == String.class) {
            if (!valueNode.isTextual()) {
                throw new SemanticException("Field " + field.getName() + " expects a string");
            }
            return valueNode.textValue();
        }
        throw new SemanticException("Unsupported field type for " + field.getName());
    }

    private void validateOperator(Field field, ComparisonOperator operator) {
        Class<?> expected = field.getType();
        if ((expected == String.class || expected == Boolean.class)
                && operator != ComparisonOperator.EQ
                && operator != ComparisonOperator.NE) {
            throw new SemanticException("Field " + field.getName() + " only supports = and !=");
        }
    }
}
