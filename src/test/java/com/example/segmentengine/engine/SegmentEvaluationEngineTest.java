package com.example.segmentengine.engine;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class SegmentEvaluationEngineTest {
    @Autowired
    private SegmentEvaluationEngine engine;

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void evaluatesSegmentAgainstDbAndMemory() throws Exception {
        String json = """
                {
                  "and": [
                    { "field": "age", "op": ">", "value": 25 },
                    { "field": "country", "op": "=", "value": "US" }
                  ]
                }
                """;
        JsonNode segment = mapper.readTree(json);
        List<SegmentEvaluationOutcome> outcomes = engine.evaluateAll(List.of(segment), EvaluationMode.BOTH);
        assertEquals(1, outcomes.size());
        SegmentEvaluationOutcome outcome = outcomes.get(0);
        assertTrue(outcome.getMatchedIdsDb().contains(1L));
        assertTrue(outcome.getMatchedIdsMemory().contains(1L));
    }
}
