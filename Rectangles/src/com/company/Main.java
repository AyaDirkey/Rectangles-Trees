package com.company;

import java.io.File;
import java.io.FileWriter;

public class Main {

    public static void main(String[] args) {
        File file = new File("tree import test.txt");
        File file1 = new File("tree export test.txt");
        File file2 = new File("ex test.txt");
        Tree tree=new Tree();
        tree.importPaper(file2);
        tree.exportPaper(file1);
        //tree.exportStringFile(filei);


        //new MainFrame();
    }
}
