package com.company;

public class TupleNIII {
    private Node node;
    private int cnt;
    private int x;
    private int y;

    public TupleNIII(Node node, int cnt,int x,int y) {
        this.node = node;
        this.cnt = cnt;
        this.x=x;
        this.y=y;
    }

    public TupleNIII() {

    }

    public Node getNode() {
        return node;
    }

    public void setNode(Node node) {
        this.node = node;
    }

    public int getCnt() {
        return cnt;
    }

    public void setCnt(int cnt) {
        this.cnt = cnt;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
