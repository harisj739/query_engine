package com.example.segmentengine.engine;

import java.util.List;

public class SegmentEvaluationOutcome {
    private final List<Long> matchedIdsDb;
    private final List<Long> matchedIdsMemory;
    private final long compilationNanos;
    private final long evaluationNanosDb;
    private final long evaluationNanosMemory;

    public SegmentEvaluationOutcome(List<Long> matchedIdsDb,
                                    List<Long> matchedIdsMemory,
                                    long compilationNanos,
                                    long evaluationNanosDb,
                                    long evaluationNanosMemory) {
        this.matchedIdsDb = matchedIdsDb;
        this.matchedIdsMemory = matchedIdsMemory;
        this.compilationNanos = compilationNanos;
        this.evaluationNanosDb = evaluationNanosDb;
        this.evaluationNanosMemory = evaluationNanosMemory;
    }

    public List<Long> getMatchedIdsDb() {
        return matchedIdsDb;
    }

    public List<Long> getMatchedIdsMemory() {
        return matchedIdsMemory;
    }

    public long getCompilationNanos() {
        return compilationNanos;
    }

    public long getEvaluationNanosDb() {
        return evaluationNanosDb;
    }

    public long getEvaluationNanosMemory() {
        return evaluationNanosMemory;
    }
}
