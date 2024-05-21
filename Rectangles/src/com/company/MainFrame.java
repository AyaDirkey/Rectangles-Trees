package com.company;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.concurrent.TimeUnit;

public class MainFrame extends JFrame implements ActionListener {
    DrawingPanel drawingPanel;
    JPanel textPanel, sideBarPanel;
    JTextField stringTreeTextField;
    JLabel stringTreeLabel, maxNumPapersLabel;
    JButton importButton, exportButton, printButton, addPapersButton, countPapersButton, rotateButton, deleteButton, aboutButton;
    JButton stringTreeEnterButton, stringTreeimportButton;
    JPanel treesControlerPanel;
    JButton nextTreeButton, prevTreeButton, backOriginalButton;
    JLabel treeIndexLabel;
    JLabel elapsedTimeLabel;
    ImageIcon printPaperIcon, printTreeIcon;
    Tree tree, currtree;
    File dataFile;
    int max_num, indexTree, rotated;
    String elapsedTimeString;
    MainFrame(){

        this.setTitle("Papers");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1080, 720);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setLayout(null);
        this.getContentPane().setBackground(Color.white);
        /*this.getRootPane().putClientProperty("JRootPane.titleBarBackground", new Color(0x663399));
        this.getRootPane().putClientProperty("JRootPane.titleBarForeground", Color.white);*/
        rotated = 0;
        dataFile= new File("data.txt");
        Color sideColor = new Color(0x663399);
        drawingPanel = new DrawingPanel();
        drawingPanel.setBounds(150, 0, 930, 540);

        elapsedTimeLabel = new JLabel();
        elapsedTimeLabel.setBounds(150, 540, 100, 30);
        elapsedTimeLabel.setFont(new Font("Ariel", Font.BOLD, 16));
        elapsedTimeLabel.setIcon(new ImageIcon("icons\\hour_glass_icon.png"));
        elapsedTimeLabel.setVisible(false);
        /**********************************************************************/
        treesControlerPanel = new JPanel();
        treesControlerPanel.setBounds(250, 540, 930, 30);
        treesControlerPanel.setLayout(null);
        treesControlerPanel.setVisible(false);
        treesControlerPanel.setBackground(Color.WHITE);

        backOriginalButton = new JButton("Back To Original Tree");
        backOriginalButton.setBounds(620, 0, 200, 30);
        backOriginalButton.setFont(new Font("Ariel", Font.BOLD, 14));
        backOriginalButton.setFocusable(false);
        backOriginalButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(rotated == 1) {
                    currtree.rotateRectangle();
                    rotated = 0;
                }
                if(printButton.getText().equals("Print Paper"))
                    drawingPanel.paintTree(tree.getRoot());
                else if(printButton.getText().equals("Print Tree"))
                    drawingPanel.paintPaper(tree.getRoot());
                tree.exportStringFile(dataFile);
                String text= fileIntoString(dataFile);
                stringTreeTextField.setText(text);
                treesControlerPanel.setVisible(false);
                currtree = tree;
            }
        });

        prevTreeButton = new JButton("<-");
        prevTreeButton.setBounds(290, 0, 50, 30);
        prevTreeButton.setFont(new Font("Ariel", Font.BOLD, 16));
        prevTreeButton.setFocusable(false);
        prevTreeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(rotated == 1) {
                    currtree.rotateRectangle();
                    rotated = 0;
                }
                indexTree--;
                treeIndexLabel.setText(Integer.toString(indexTree + 1));
                currtree = tree.getCombinationsTrees().get(indexTree);
                if(printButton.getText().equals("Print Paper"))
                    drawingPanel.paintTree(currtree.getRoot());
                else if(printButton.getText().equals("Print Tree"))
                    drawingPanel.paintPaper(currtree.getRoot());
                currtree.exportStringFile(dataFile);
                String text= fileIntoString(dataFile);
                stringTreeTextField.setText(text);
                if(indexTree == 0){
                    prevTreeButton.setEnabled(false);
                }
                nextTreeButton.setEnabled(true);
            }
        });

        treeIndexLabel = new JLabel("1");
        treeIndexLabel.setBounds(340, 0, 50, 30);
        treeIndexLabel.setFont(new Font("Ariel", Font.BOLD, 16));
        treeIndexLabel.setHorizontalAlignment(JLabel.CENTER);

        nextTreeButton = new JButton("->");
        nextTreeButton.setBounds(390, 0, 50, 30);
        nextTreeButton.setFont(new Font("Ariel", Font.BOLD, 16));
        nextTreeButton.setFocusable(false);
        nextTreeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if(rotated == 1) {
                    currtree.rotateRectangle();
                    rotated = 0;
                }
                indexTree++;
                treeIndexLabel.setText(Integer.toString(indexTree + 1));
                currtree = tree.getCombinationsTrees().get(indexTree);
                if(printButton.getText().equals("Print Paper"))
                    drawingPanel.paintTree(currtree.getRoot());
                else if(printButton.getText().equals("Print Tree"))
                    drawingPanel.paintPaper(currtree.getRoot());
                currtree.exportStringFile(dataFile);
                String text= fileIntoString(dataFile);
                stringTreeTextField.setText(text);
                if(indexTree == max_num - 1){
                    nextTreeButton.setEnabled(false);
                }
                prevTreeButton.setEnabled(true);
            }
        });

        treesControlerPanel.add(nextTreeButton);
        treesControlerPanel.add(treeIndexLabel);
        treesControlerPanel.add(prevTreeButton);
        treesControlerPanel.add(backOriginalButton);

        /**********************************************************************/
        textPanel = new JPanel();
        textPanel.setBounds(150, 570, 930, 170);
        textPanel.setBackground(new Color(0xCEA2FD));
        textPanel.setLayout(null);

        stringTreeLabel = new JLabel("Inorder traversal of the tree is:");
        stringTreeLabel.setBounds(5, 5, 500, 20);
        stringTreeLabel.setFont(new Font("Ariel", Font.BOLD, 16));

        stringTreeTextField = new JTextField();
        stringTreeTextField.setBounds(5, 30, 770, 40);
        stringTreeTextField.setFont(new Font("Ariel", Font.BOLD, 20));
        stringTreeTextField.setEditable(false);

        stringTreeimportButton = new JButton("Import Text");
        stringTreeimportButton.setBounds(800, 25, 100, 20);
        stringTreeimportButton.setFocusable(false);
        stringTreeimportButton.addActionListener(this);

        stringTreeEnterButton= new JButton("Enter");
        stringTreeEnterButton.setBounds(800, 50, 100, 20);
        stringTreeEnterButton.setEnabled(false);
        stringTreeEnterButton.setFocusable(false);
        stringTreeEnterButton.addActionListener(this);

        maxNumPapersLabel = new JLabel("");
        maxNumPapersLabel.setBounds(5, 80, 600, 20);
        maxNumPapersLabel.setFont(new Font("Ariel", Font.BOLD, 16));

        textPanel.add(stringTreeTextField);
        textPanel.add(stringTreeLabel);
        textPanel.add(stringTreeimportButton);
        textPanel.add(stringTreeEnterButton);
        textPanel.add(maxNumPapersLabel);
        /*******************************************/

        sideBarPanel = new JPanel();
        sideBarPanel.setBounds(0, 0, 150, 720);
        sideBarPanel.setBackground(sideColor);
        //sideBarPanel.setBorder(BorderFactory.createLineBorder(Color.black));
        sideBarPanel.setLayout(null);
        int y_button = 30;
        int ym_button = 55;
        importButton = createSideButton("Import", y_button,  new ImageIcon("icons\\import_icon.png"));
        exportButton =createSideButton("Export", y_button + ym_button, new ImageIcon("icons\\export_icon.png"));;
        exportButton.setEnabled(false);

        printPaperIcon = new ImageIcon("icons\\paper_icon.png");
        printTreeIcon = new ImageIcon("icons\\tree_icon.png");
        printButton= createSideButton("Print Paper", y_button + 2*ym_button, printPaperIcon);
        printButton.setEnabled(false);

        rotateButton =  createSideButton("Rotate", y_button + 3*ym_button, new ImageIcon("icons\\rotate_icon.png"));
        rotateButton.setEnabled(false);
        addPapersButton = createSideButton("Add Papers", y_button + 4*ym_button, new ImageIcon("icons\\add_icon.png"));
        countPapersButton = createSideButton("Print Papers", y_button + 5*ym_button, new ImageIcon("icons\\papers_icon.png"));
        //countPapersButton.setEnabled(false);
        deleteButton = createSideButton("Delete Paper", y_button + 6*ym_button, new ImageIcon("icons\\delete_icon.png"));
        deleteButton.setEnabled(false);
        aboutButton = createSideButton("About", 650, new ImageIcon("icons\\about_icon.png"));

        sideBarPanel.add(importButton);
        sideBarPanel.add(exportButton);
        sideBarPanel.add(printButton);
        sideBarPanel.add(aboutButton);
        sideBarPanel.add(rotateButton);
        sideBarPanel.add(addPapersButton);
        sideBarPanel.add(deleteButton);
        sideBarPanel.add(countPapersButton);
        /*******************************************/
        this.add(elapsedTimeLabel);
        this.add(textPanel);
        this.add(sideBarPanel);
        this.add(drawingPanel);
        this.add(treesControlerPanel);
        this.setVisible(true);
    }
    public JButton createSideButton(String name, int y, ImageIcon icon){
        JButton button= new JButton(name);
        button.setBounds(0, y, 170, 25);
        button.setFont(new Font("Ariel", Font.BOLD, 16));
        button.setForeground(Color.white);
        button.setIcon(icon);
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setFocusable(false);
        button.setContentAreaFilled(false);
        button.addActionListener(this);
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setForeground(new Color(0xd3d3d3));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setForeground(Color.WHITE);
            }
        });
        return button;
    }

    public String fileIntoString (File file){
        String line = "";
        try{
            BufferedReader br=new BufferedReader(new FileReader(file));
            line = br.readLine();
            br.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        return line;
    }
    public void stringIntoFile (String text){
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter(dataFile));
            bw.write(text);
            bw.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void stringToFilePapers (String text){
        try{
            FileWriter fw=new FileWriter(dataFile);
            text = text.replace(" ","");
            String[] papersArray = text.split("[\\(\\)\\|\\-]");
            for (int i = 0; i<papersArray.length; i++) {
                if(papersArray[i].isEmpty())
                    continue;
                fw.write(papersArray[i]);
                if(i != papersArray.length - 1)
                    fw.write("\n");
            }
            fw.flush();
            fw.close();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void afterPaintingProcedures(Tree tree){
        tree.exportStringFile(dataFile);
        String text= fileIntoString(dataFile);
        stringTreeTextField.setText(text);
        stringToFilePapers(text);
        exportButton.setEnabled(true);
        printButton.setEnabled(true);
        rotateButton.setEnabled(true);
        //countPapersButton.setEnabled(true);
        deleteButton.setEnabled(true);

    }
    public void countElapsedTime (long elapsedTime){
        int mins, seconds, milis;
        milis = (int) elapsedTime%1000;
        seconds = (int) elapsedTime/1000;
        mins = (int) seconds/60;
        seconds = (int) seconds%60;
        elapsedTimeString = Integer.toString(mins) + ":" + Integer.toString(seconds) + ":" +Integer.toString(milis);
        elapsedTimeLabel.setVisible(true);
        elapsedTimeLabel.setText(elapsedTimeString);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == importButton) {
            ExportImportType importDialog = new ExportImportType("Import");
            File file = importDialog.getChoosenFile();
            if(file != null) {
                tree = new Tree();
                if(importDialog.getSelectedType().equals("Tree"))
                    try {
                        tree.importStringFile(file);
                    }catch (Exception ex){
                        deleteTree();
                        JOptionPane.showMessageDialog(null, "WRONG FILE ENTERED!!! Make sure to enter a tree file.", "Warning", JOptionPane.WARNING_MESSAGE);
                    }
                else if(importDialog.getSelectedType().equals("Paper"))
                    try {
                        tree.importPaper(file);
                    }catch (Exception ex){
                        deleteTree();
                        JOptionPane.showMessageDialog(null, "WRONG FILE ENTERED!!! Make sure to enter a paper file.", "Warning", JOptionPane.WARNING_MESSAGE);
                    }

                if(printButton.getText().equals("Print Paper"))
                    drawingPanel.paintTree(tree.getRoot());
                else if(printButton.getText().equals("Print Tree"))
                    drawingPanel.paintPaper(tree.getRoot());

                treesControlerPanel.setVisible(false);
                afterPaintingProcedures(tree);
                elapsedTimeLabel.setVisible(false);
                /*max_num = tree.checkerFromFile(dataFile, false);
                maxNumPapersLabel.setText("Maximum Number of Papers Can be Formed Out of These Papers is: "  + max_num);*/
                currtree = tree;

            }
        }
        if(e.getSource() == exportButton){
            ExportImportType exporttDialog = new ExportImportType("Export");
            File file = exporttDialog.getChoosenFile();
            if(file != null) {
                if(exporttDialog.getSelectedType().equals("Tree"))
                    currtree.exportStringFile(file);
                else if(exporttDialog.getSelectedType().equals("Paper"))
                    currtree.exportPaper(file);
            }
        }
        if(e.getSource() == printButton) {
            if(printButton.getText().equals("Print Paper")) {
                drawingPanel.paintPaper(currtree.getRoot());
                printButton.setText("Print Tree");
                printButton.setIcon(printTreeIcon);
            }
            else if(printButton.getText().equals("Print Tree")){
                drawingPanel.paintTree(currtree.getRoot());
                printButton.setText("Print Paper");
                printButton.setIcon(printPaperIcon);
            }
        }
        if(e.getSource() == stringTreeimportButton){
            stringTreeTextField.setText("");
            stringTreeTextField.setEditable(true);
            stringTreeEnterButton.setEnabled(true);
        }
        if(e.getSource() == stringTreeEnterButton) {
            stringIntoFile(stringTreeTextField.getText());
            try {
                tree = new Tree();
                tree.importStringFile(dataFile);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            catch(Exception E){
                JOptionPane.showMessageDialog(null, "WRONG TREE ENTERED!!! Make sure to Enter a correct expression..", "Warning", JOptionPane.WARNING_MESSAGE);
            }
            treesControlerPanel.setVisible(false);
            stringTreeTextField.setEditable(false);
            stringTreeEnterButton.setEnabled(false);

            if(printButton.getText().equals("Print Paper"))
                drawingPanel.paintTree(tree.getRoot());
            else if(printButton.getText().equals("Print Tree"))
                drawingPanel.paintPaper(tree.getRoot());
            afterPaintingProcedures(tree);
            /*max_num = tree.checkerFromFile(dataFile, false);
            maxNumPapersLabel.setText("Maximum Number of Papers Can be Formed Out of These Papers is: "  + max_num);*/
            currtree = tree;

        }

        if(e.getSource() == rotateButton) {
            if(currtree != null){
                currtree.rotateRectangle();
                if(rotated == 0)
                    rotated = 1;
                else
                    rotated = 0;
                if(printButton.getText().equals("Print Paper"))
                    drawingPanel.paintTree(currtree.getRoot());
                else if(printButton.getText().equals("Print Tree"))
                    drawingPanel.paintPaper(currtree.getRoot());
                afterPaintingProcedures(currtree);
            }
        }
        if(e.getSource() == addPapersButton) {
            InputPapersDialog inputPapersDialog= new InputPapersDialog();
            File file = inputPapersDialog.getFile();
            if(file != null){
                tree = new Tree();
                this.getRootPane().setCursor(new Cursor(WAIT_CURSOR));
                long startTime = System.currentTimeMillis();
                int isbuilt = tree.checkerFromFile(file, true);
                long stopTime = System.currentTimeMillis();
                this.getRootPane().setCursor(new Cursor(DEFAULT_CURSOR));
                long elapsedTime = stopTime - startTime;
                countElapsedTime(elapsedTime);
                if (isbuilt == -1) {
                    deleteTree();
                    JOptionPane.showMessageDialog(null, "WRONG TREE ENTERED!!! Make sure to Enter a correct expression..", "Warning", JOptionPane.WARNING_MESSAGE);
                }
                else if (isbuilt == 0) {
                    deleteTree();
                    JOptionPane.showMessageDialog(null, "Sorry, Papers Can't Be Organized to Form One Paper", "information", JOptionPane.INFORMATION_MESSAGE);
                }
                else {
                    if (printButton.getText().equals("Print Paper")) {
                        drawingPanel.paintPaper(tree.getRoot());
                        printButton.setText("Print Tree");
                        printButton.setIcon(printTreeIcon);
                    } else if (printButton.getText().equals("Print Tree")) {
                        drawingPanel.paintTree(tree.getRoot());
                        printButton.setText("Print Paper");
                        printButton.setIcon(printPaperIcon);
                    }
                    treesControlerPanel.setVisible(false);
                    afterPaintingProcedures(tree);
                    /*max_num = tree.checkerFromFile(dataFile, false);
                    maxNumPapersLabel.setText("Maximum Number of Papers Can be Formed Out of These Papers is: "  + max_num);
                    */currtree = tree;

                }
            }
        }
        if(e.getSource() == countPapersButton) {
            if(tree == null || (tree != null && tree.getRoot() == null )){
                InputPapersDialog inputPapersDialog= new InputPapersDialog();
                File file = inputPapersDialog.getFile();
                if(file != null)
                    tree = new Tree();
                this.getRootPane().setCursor(new Cursor(WAIT_CURSOR));
                long startTime = System.currentTimeMillis();
                max_num = tree.checkerFromFile(file, false);
                long stopTime = System.currentTimeMillis();
                this.getRootPane().setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                long elapsedTime = stopTime - startTime;
                countElapsedTime(elapsedTime);
                backOriginalButton.setEnabled(false);
                exportButton.setEnabled(true);
                printButton.setEnabled(true);
                rotateButton.setEnabled(true);
                deleteButton.setEnabled(true);
            }
            else {
                tree.exportStringFile(dataFile);
                String text= fileIntoString(dataFile);
                stringToFilePapers(text);
                this.getRootPane().setCursor(new Cursor(WAIT_CURSOR));
                long startTime = System.currentTimeMillis();
                max_num = tree.checkerFromFile(dataFile, false);
                long stopTime = System.currentTimeMillis();
                this.getRootPane().setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                long elapsedTime = stopTime - startTime;
                countElapsedTime(elapsedTime);
                backOriginalButton.setEnabled(true);
            }
            maxNumPapersLabel.setText("Maximum Number of Papers Can be Formed Out of These Papers is: "  + max_num);
            if(rotated == 1) {
                currtree.rotateRectangle();
                rotated = 0;
            }
            indexTree = 0;
            treesControlerPanel.setVisible(true);
            prevTreeButton.setEnabled(false);
            if(indexTree != tree.getCombinationsTrees().size() - 1)
                nextTreeButton.setEnabled(true);
            else
                nextTreeButton.setEnabled(false);
            treeIndexLabel.setText(Integer.toString(indexTree + 1));
            if(max_num > 0) {
                currtree = tree.getCombinationsTrees().get(0);
                if(printButton.getText().equals("Print Paper"))
                    drawingPanel.paintTree(currtree.getRoot());
                else if(printButton.getText().equals("Print Tree"))
                    drawingPanel.paintPaper(currtree.getRoot());
                tree.getCombinationsTrees().get(indexTree).exportStringFile(dataFile);
                String text= fileIntoString(dataFile);
                stringTreeTextField.setText(text);
            }
        }
        if(e.getSource() == deleteButton) {
            deleteTree();
            elapsedTimeLabel.setVisible(false);
        }
        if(e.getSource() == aboutButton){
            new About();
        }

    }
    public void deleteTree(){
        this.tree = null;
        this.currtree = null;
        drawingPanel.paintTree(null);
        drawingPanel.paintPaper(null);
        stringTreeTextField.setText("");
        maxNumPapersLabel.setText("");
        exportButton.setEnabled(false);
        printButton.setEnabled(false);
        rotateButton.setEnabled(false);
        //countPapersButton.setEnabled(false);
        deleteButton.setEnabled(false);
        treesControlerPanel.setVisible(false);
    }
}
