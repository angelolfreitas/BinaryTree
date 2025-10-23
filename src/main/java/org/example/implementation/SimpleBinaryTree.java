package org.example.implementation;

import org.example.implementation.entity.NodeBinaryTree;
import org.example.structure.BinaryTree;
import org.example.structure.Node;

import java.util.Optional;
import java.util.function.Consumer;

public class SimpleBinaryTree implements BinaryTree {
    private NodeBinaryTree nodeBinaryTree;
    @Override
    public void add(Double value) {
        this.nodeBinaryTree = (NodeBinaryTree) add(nodeBinaryTree, value);
    }

    @Override
    public Node add(Node node, Double value) {
        Optional<Node> nodeTest = Optional.ofNullable(node);
        if(nodeTest.isEmpty())
            return new NodeBinaryTree(value);

        if(value<node.getValue())
            node.setLeft(add(node.getLeft(), value));
        else
            node.setRight(add(node.getRight(), value));

        node.calculateHeight();

        return node;
    }

    @Override
    public void remove(Double value) {

    }

    @Override
    public Node getHead() {
        return nodeBinaryTree;
    }
}
