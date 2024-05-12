package com.company;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class MainFrame extends JFrame implements ActionListener {
    DrawingPanel drawingPanel;

    JPanel sideBarPanel;
    JButton importTree;
    JButton importPaper;
    JButton exportTree;
    JButton exportPaper;
    JButton printButton;
    Tree tree;
    MainFrame(){
        this.setTitle("Papers");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1080, 720);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(null);

        drawingPanel = new DrawingPanel();
        drawingPanel.setBounds(150, 0, 930, 720);

        /*******************************************/

        Color sideColor = new Color(0x3F704D);

        sideBarPanel = new JPanel();
        sideBarPanel.setBounds(0, 0, 150, 720);
        sideBarPanel.setBackground(sideColor);
        sideBarPanel.setLayout(null);

        importTree = new JButton("Import Tree");
        importTree.setBounds(5, 30, 140, 30);
        importTree.setFont(new Font("Ariel", Font.PLAIN, 14));
        importTree.setFocusable(false);
        importTree.addActionListener(this);

        importPaper = new JButton("Import Paper");
        importPaper.setBounds(5, 85, 140, 30);
        importPaper.setFont(new Font("Ariel", Font.PLAIN, 14));
        importPaper.setFocusable(false);
        importPaper.addActionListener(this);

        exportTree = new JButton("Export as Tree");
        exportTree.setBounds(5, 140, 140, 30);
        exportTree.setFont(new Font("Ariel", Font.PLAIN, 14));
        exportTree.setFocusable(false);
        exportTree.addActionListener(this);

        exportPaper = new JButton("Export as paper");
        exportPaper.setBounds(5, 195, 140, 30);
        exportPaper.setFont(new Font("Ariel", Font.PLAIN, 14));
        exportPaper.setFocusable(false);
        exportPaper.addActionListener(this);

        printButton= new JButton("Print Paper");
        printButton.setBounds(5, 250, 140, 50);
        printButton.setFont(new Font("Ariel", Font.PLAIN, 14));
        printButton.setFocusable(false);
        printButton.setEnabled(false);
        printButton.addActionListener(this);

        sideBarPanel.add(importTree);
        sideBarPanel.add(importPaper);
        sideBarPanel.add(exportTree);
        sideBarPanel.add(exportPaper);
        sideBarPanel.add(printButton);
        /*******************************************/
        this.add(sideBarPanel);
        this.add(drawingPanel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == importTree) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new File(System.getProperty("user.dir")));
            fileChooser.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt", "text"));
            int response = fileChooser.showOpenDialog(null);
            if(response == JFileChooser.APPROVE_OPTION) {
                File file = new File(fileChooser.getSelectedFile().getAbsolutePath());
                tree = new Tree();
                tree.importStringFile(file);
                drawingPanel.paintTree(tree.getRoot());
                printButton.setEnabled(true);
            }
        }
        if(e.getSource() == printButton) {
            if(printButton.getText().equals("Print Paper")) {
                drawingPanel.paintPaper(tree.getRoot());
                printButton.setText("Print Tree");
            }
            else if(printButton.getText().equals("Print Tree")){
                drawingPanel.paintTree(tree.getRoot());
                printButton.setText("Print Paper");
            }
        }
    }
}
