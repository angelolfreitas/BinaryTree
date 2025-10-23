package org.example.structure;

public interface Node {
    void calculateHeight();
    Integer getHeight();
    Boolean isLeaf();
    Double getValue();
    Node getLeft();
    Node getRight();
    void setLeft(Node node);
    void setRight(Node node);
}
