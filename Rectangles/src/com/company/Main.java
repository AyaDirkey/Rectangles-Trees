package com.company;

import java.io.File;
import java.io.FileWriter;

public class Main {

    public static void main(String[] args) {
        File filei = new File("tree import test.txt");
        File filee = new File("tree export test.txt");
        File file2 = new File("ex test.txt");
        Tree tree=new Tree();
        tree.importStringFile(filei);
        tree.exportPaper(file2);
        //tree.exportStringFile(filei);


        //new MainFrame();
    }
}
