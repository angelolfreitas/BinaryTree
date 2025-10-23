package org.example.implementation.entity;

public class NodeAVL extends NodeBinaryTree{
    private int balanceFactor = 0;
    public NodeAVL(Double value) {
        super(value);
    }
    public int getBalanceFactor() {
        return balanceFactor;
    }
    public void calculatebalanceFactor(){
        int leftHeight = 0;
        int rightHeight = 0;
        if(getLeft() != null)
            leftHeight = getLeft().getHeight();
        if(getRight() != null)
            rightHeight = getRight().getHeight();
        balanceFactor = leftHeight-rightHeight;
    }
}
