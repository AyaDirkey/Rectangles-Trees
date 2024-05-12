package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Rectangle2D;

public class DrawingPanel extends JPanel {
    Node root;
    String printType;
    static int r = 50;
    static int mul = 7;
    DrawingPanel (){
        this.setPreferredSize(new Dimension(930,720));
    }

    public void paintTree(Node root){
        this.root = root;
        this.printType = "tree";
        repaint();
    }
    public void paintPaper(Node root){
        this.root = root;
        this.printType = "paper";
        repaint();
    }

    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setStroke(new BasicStroke (5));
        g2d.setColor(Color.white);
        g2d.fillRect(0, 0 , getWidth(), getHeight());
        g2d.setColor(Color.BLACK);

        if(this.root != null && this.printType.equals("tree")) {
            int w = getWidth();
            int x = w/2;
            int y = 20;
            paintTreeUtil(this.root, 0, x, y, w, -1, -1, g2d);
        }
        else if(this.root != null && this.printType.equals("paper")) {
            calculate_width_height(this.root);
            int x = this.getWidth()/2 - this.root.getWidth()*mul/2;
            int y = this.getHeight()/2 - this.root.getHeight()*mul/2;
            paintPaperUtil(this.root, x, y, g2d);
        }
    }
    public void paintTreeUtil(Node node, int x0, int x, int y, int w, int xParent, int yParent, Graphics2D g2d) {
        g2d.setColor(new Color(0x98FB98));
        g2d.fillOval(x - r / 2, y, r, r);

        g2d.setColor(Color.BLACK);
        g2d.drawOval(x - r / 2, y, r, r);
        g2d.setFont(new Font("Consolas", Font.BOLD, 30));
        String name = node.getName();
        Rectangle2D bounds = g2d.getFontMetrics().getStringBounds(name, g2d);

        int fy = y + r / 2 + (int) g2d.getFontMetrics().charWidth('a') / 2;
        int fx = x - (int) bounds.getWidth() / 2;
        g2d.drawString(name, fx, fy);

        if (xParent != -1 && yParent != -1) {
            g2d.drawLine(xParent, yParent, x, y);
        }
        xParent = x;
        yParent = y + r;
        w = w / 2;
        y = y + r;
        x = w / 2;
        int my = 50;

        if (node.getLeftChild() != null) {
            paintTreeUtil(node.getLeftChild(), x0, x + x0, y + my, w, xParent, yParent, g2d);
            x0 += w;
        }

        if (node.getRightChild() != null) {
            paintTreeUtil(node.getRightChild(), x0, x + x0, y + my, w, xParent, yParent, g2d);
            x0 += w;

        }
    }
    public void paintPaperUtil(Node node, int x, int y, Graphics2D g2d){
        if(!node.getName().equals("-") && !node.getName().equals("|")){
            g2d.setColor(new Color(0x98FB98));
            g2d.fillRect(x, y, node.getWidth()*mul,node.getHeight()*mul);
            g2d.setColor(Color.BLACK);
            g2d.drawRect(x, y, node.getWidth()*mul,node.getHeight()*mul);
            g2d.setFont(new Font("Consolas", Font.BOLD, 40));
            String name = node.getName();
            Rectangle2D bounds = g2d.getFontMetrics().getStringBounds(name, g2d);
            int fy = y + node.getHeight()*mul/2  + (int) g2d.getFontMetrics().charWidth('a')/2;
            int fx = x + node.getWidth()*mul/2 -(int)bounds.getWidth()/2;
            g2d.drawString(name, fx, fy);
            return;
        }
        if(node.getLeftChild() != null){
            paintPaperUtil(node.getLeftChild(), x, y, g2d);
            if(node.getName().equals("|") )
                x = x + node.getLeftChild().getWidth()*mul;
            else if (node.getName().equals("-"))
                y = y + node.getLeftChild().getHeight()*mul;
        }
        if(node.getRightChild() != null) {
            paintPaperUtil(node.getRightChild(), x, y, g2d);
        }
    }
    public void calculate_width_height(Node node) {
        if(!node.getName().equals("|") && !node.getName().equals("-"))
            return;
        calculate_width_height(node.getLeftChild());
        calculate_width_height(node.getRightChild());
        if(node.getName().equals("|")){
            node.setWidth(node.getLeftChild().getWidth() + node.getRightChild().getWidth());
            node.setHeight(node.getLeftChild().getHeight());
        }
        else if(node.getName().equals("-")) {
            node.setWidth(node.getLeftChild().getWidth());
            node.setHeight(node.getLeftChild().getHeight() + node.getRightChild().getHeight());

        }

    }
}
