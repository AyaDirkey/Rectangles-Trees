package com.company;

public class Node {
    private String name;
    private int height;
    private int width;
    private String leftChild;
    private String rightChild;

    Node(String name,int height,int width){
        this.name=name;
        this.height=height;
        this.width=width;
        this.leftChild=null;
        this.rightChild=null;
    }

    public String getName() {
        return name;
    }


    public int getHeight() {
        return height;
    }


    public int getWidth() {
        return width;
    }

    public String getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(String leftChild) {
        this.leftChild = leftChild;
    }

    public String getRightChild() {
        return rightChild;
    }

    public void setRightChild(String rightChild) {
        this.rightChild = rightChild;
    }
}
