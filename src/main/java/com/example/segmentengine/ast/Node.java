package com.example.segmentengine.ast;

public interface Node {
    <T> T accept(NodeVisitor<T> visitor);
}
