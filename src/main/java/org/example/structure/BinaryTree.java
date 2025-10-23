package org.example.structure;

import org.example.implementation.entity.NodeBinaryTree;

import java.util.Optional;
import java.util.function.Consumer;

public interface BinaryTree {
    default void add(Double... values){
        for(Double value : values)
            add(value);
    }
    void add(Double value);
    Node add(Node node, Double value);
    Node getHead();
    void remove(Double value);
    default void search(Consumer<Node> inOrder, Consumer<Node> postOrder){
        search(getHead(), inOrder, postOrder);
    }
    default void search(Node node, Consumer<Node> inOrder, Consumer<Node> postOrder) {
        Optional<Node> nodeTest = Optional.ofNullable(node);
        if(nodeTest.isEmpty())
            return;
        search(node.getLeft(), inOrder, postOrder);
        inOrder.accept(node);
        search(node.getRight(), inOrder, postOrder);
        postOrder.accept(node);
    }

}
