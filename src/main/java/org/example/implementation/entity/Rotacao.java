package org.example.implementation.entity;

public enum Rotacao{
    L {
        @Override
        public NodeAVL balance(NodeAVL node) {
            NodeAVL leftSon = (NodeAVL) node.getLeft();
            leftSon.calculatebalanceFactor();
            if (leftSon.getBalanceFactor() <= 0)
                return rotateRight(node);
            node.setLeft(rotateLeft(leftSon));
            return rotateRight(node);
        }
    },
    R {
        @Override
        public NodeAVL balance(NodeAVL node) {
            NodeAVL rightSon = (NodeAVL) node.getRight();
            rightSon.calculatebalanceFactor();
            if (rightSon.getBalanceFactor() >= 0)
                return rotateLeft(node);
            node.setRight(rotateRight(rightSon));
            return rotateLeft(node);
        }
    };

    public abstract NodeAVL balance(NodeAVL node);
    NodeAVL rotateLeft(NodeAVL node) {
        NodeAVL right = (NodeAVL) node.getRight();
        NodeAVL subTree = (NodeAVL) right.getLeft();

        right.setLeft(node);
        node.setRight(subTree);


        node.calculateHeight();
        right.calculateHeight();

        return right;
    }
    NodeAVL rotateRight(NodeAVL node){
        NodeAVL left = (NodeAVL) node.getLeft();
        NodeAVL subTree = (NodeAVL) left.getRight();

        left.setRight(node);
        node.setLeft(subTree);

        node.calculateHeight();
        left.calculateHeight();

        return left;
    }
}