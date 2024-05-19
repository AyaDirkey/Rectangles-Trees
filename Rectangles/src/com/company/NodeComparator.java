package com.company;
import java.util.Comparator;
public class NodeComparator implements Comparator<Node>{
    public int compare(Node node1,Node node2){
        if(node1.getWidth()!=node2.getWidth())return Integer.compare(node1.getWidth(),node2.getWidth());
        return Integer.compare(node1.getHeight(), node2.getHeight());
    }
}
