package com.company;

public class TupleNIV {
    private Node parent;
    private int tlx;
    private int tly;
    private int brx;
    private int bry;

    public TupleNIV(Node parent, int tlx, int tly, int brx, int bry) {
        this.parent = parent;
        this.tlx = tlx;
        this.tly = tly;
        this.brx = brx;
        this.bry = bry;
    }

    public Node getParent() {
        return parent;
    }

    public void setParent(Node parent) {
        this.parent = parent;
    }

    public TupleNIV() {
    }

    public int getTlx() {
        return tlx;
    }

    public void setTlx(int tlx) {
        this.tlx = tlx;
    }

    public int getTly() {
        return tly;
    }

    public void setTly(int tly) {
        this.tly = tly;
    }

    public int getBrx() {
        return brx;
    }

    public void setBrx(int brx) {
        this.brx = brx;
    }

    public int getBry() {
        return bry;
    }

    public void setBry(int bry) {
        this.bry = bry;
    }
}
