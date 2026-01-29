package com.example.segmentengine.parser;

import com.example.segmentengine.ast.ComparisonNode;
import com.example.segmentengine.ast.LogicalNode;
import com.example.segmentengine.ast.LogicalOperator;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SegmentParserTest {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final SegmentParser parser = new SegmentParser();

    @Test
    void parsesLogicalAndComparison() throws Exception {
        String json = """
                {
                  "and": [
                    { "field": "age", "op": ">", "value": 25 },
                    { "field": "country", "op": "=", "value": "US" }
                  ]
                }
                """;
        JsonNode node = objectMapper.readTree(json);
        LogicalNode root = (LogicalNode) parser.parse(node);
        assertEquals(LogicalOperator.AND, root.getOperator());
        assertEquals(2, root.getChildren().size());
        assertTrue(root.getChildren().get(0) instanceof ComparisonNode);
    }

    @Test
    void rejectsInvalidField() throws Exception {
        String json = """
                { "field": "unknown", "op": "=", "value": "x" }
                """;
        JsonNode node = objectMapper.readTree(json);
        SemanticException ex = assertThrows(SemanticException.class, () -> parser.parse(node));
        assertTrue(ex.getMessage().contains("Unknown field"));
    }
}
