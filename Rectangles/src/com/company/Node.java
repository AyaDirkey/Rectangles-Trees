package com.company;

public class Node {
    private String name;
    private int height;
    private int width;
    private Node leftChild;
    private Node rightChild;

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

    public void setWidth(int width){this.width = width;}

    public void setHeight(int height){this.height = height;}

    public Node getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(Node leftChild) {
        this.leftChild = leftChild;
    }

    public Node getRightChild() {
        return rightChild;
    }

    public void setRightChild(Node rightChild) {
        this.rightChild = rightChild;
    }

    public String printNode(){
        return this.getName()+"["+this.getWidth()+","+this.getHeight()+"]";
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDPName(){
        return "["+this.getWidth()+","+this.getHeight()+"]";
    }
}
