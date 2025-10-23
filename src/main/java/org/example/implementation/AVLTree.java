package org.example.implementation;

import org.example.implementation.entity.NodeAVL;
import org.example.implementation.entity.NodeBinaryTree;
import org.example.implementation.entity.Rotacao;
import org.example.structure.BinaryTree;
import org.example.structure.Node;

import java.util.Optional;
import java.util.function.Consumer;

public class AVLTree implements BinaryTree {

    private NodeAVL root;

    public AVLTree() {
        this.root = null;
    }

    @Override
    public void add(Double value) {
        root = (NodeAVL) add(root, value);
    }

    @Override
    public Node add(Node node, Double value) {
        Optional<Node> nodeTest = Optional.ofNullable(node);
        if(nodeTest.isEmpty())
            return new NodeAVL(value);
        if(value.equals(node.getValue()))
            return node;
        if(value<node.getValue())
            node.setLeft(add(node.getLeft(), value));
        else
            node.setRight(add(node.getRight(), value));

        node.calculateHeight();

        NodeAVL nodeAVL = (NodeAVL) node;
        nodeAVL.calculatebalanceFactor();

        int bf = nodeAVL.getBalanceFactor();
        if(bf>1)
            return Rotacao.L.balance(nodeAVL);
        if(bf<-1)
            return Rotacao.R.balance(nodeAVL);

        return nodeAVL;
    }

    @Override
    public Node getHead() {
        return root;
    }


    @Override
    public void remove(Double value) {

    }


}
