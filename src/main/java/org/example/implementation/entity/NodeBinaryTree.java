package org.example.implementation.entity;

import org.example.structure.Node;

import java.util.Optional;

public class NodeBinaryTree implements Node {
    private NodeBinaryTree left;
    private NodeBinaryTree right;
    private Double value;
    private Integer height = 0;
    public NodeBinaryTree(Double value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }

    @Override
    public void calculateHeight() {
        if(isLeaf())
            height = 0;
        int leftHeight = assertHeight(left);
        int rightHeight = assertHeight(right);
        height = 1 + Math.max(leftHeight, rightHeight);
    }

    @Override
    public Integer getHeight() {

       return height;
    }

    private int assertHeight(NodeBinaryTree nodeBinaryTree) {
        Optional<NodeBinaryTree> node = Optional.ofNullable(nodeBinaryTree);
        if(node.isPresent())
            return node.get().getHeight();
        return 0;
    }

    @Override
    public Boolean isLeaf() {
        return left == null && right == null;
    }

    public Double getValue() {
        return value;
    }

    @Override
    public Node getLeft() {
        return left;
    }

    @Override
    public Node getRight() {
        return right;
    }

    @Override
    public void setLeft(Node node) {
        this.left = (NodeBinaryTree) node;
    }

    @Override
    public void setRight(Node node) {
        this.right = (NodeBinaryTree) node;
    }

    public void setValue(Double value) {
        this.value = value;
    }

}
