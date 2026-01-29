package com.example.segmentengine.api.dto;

import com.example.segmentengine.engine.EvaluationMode;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.List;

public class SegmentEvaluationRequest {
    private List<JsonNode> segments;
    private EvaluationMode mode = EvaluationMode.BOTH;

    public SegmentEvaluationRequest() {
    }

    public List<JsonNode> getSegments() {
        return segments;
    }

    public void setSegments(List<JsonNode> segments) {
        this.segments = segments;
    }

    public EvaluationMode getMode() {
        return mode;
    }

    public void setMode(EvaluationMode mode) {
        if (mode != null) {
            this.mode = mode;
        }
    }
}
