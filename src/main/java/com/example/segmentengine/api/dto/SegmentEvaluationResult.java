package com.example.segmentengine.api.dto;

import java.util.List;

public class SegmentEvaluationResult {
    private int index;
    private List<Long> matchedUserIdsDb;
    private List<Long> matchedUserIdsMemory;
    private long compilationTimeMs;
    private long evaluationTimeDbMs;
    private long evaluationTimeMemoryMs;

    public SegmentEvaluationResult() {
    }

    public SegmentEvaluationResult(int index,
                                   List<Long> matchedUserIdsDb,
                                   List<Long> matchedUserIdsMemory,
                                   long compilationTimeMs,
                                   long evaluationTimeDbMs,
                                   long evaluationTimeMemoryMs) {
        this.index = index;
        this.matchedUserIdsDb = matchedUserIdsDb;
        this.matchedUserIdsMemory = matchedUserIdsMemory;
        this.compilationTimeMs = compilationTimeMs;
        this.evaluationTimeDbMs = evaluationTimeDbMs;
        this.evaluationTimeMemoryMs = evaluationTimeMemoryMs;
    }

    public int getIndex() {
        return index;
    }

    public List<Long> getMatchedUserIdsDb() {
        return matchedUserIdsDb;
    }

    public List<Long> getMatchedUserIdsMemory() {
        return matchedUserIdsMemory;
    }

    public long getCompilationTimeMs() {
        return compilationTimeMs;
    }

    public long getEvaluationTimeDbMs() {
        return evaluationTimeDbMs;
    }

    public long getEvaluationTimeMemoryMs() {
        return evaluationTimeMemoryMs;
    }
}
