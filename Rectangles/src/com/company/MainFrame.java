package com.company;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;

public class MainFrame extends JFrame implements ActionListener {
    
    public class Type_Export_Import extends JDialog implements ActionListener{

        String name;
        JLabel mssgLabel;
        JComboBox typeComboBox;
        String selectedType;
        JButton cancelButton;
        JButton OKButton;
        File choosenFile;
        Type_Export_Import (String name) {
            this.name = name;
            this.setTitle(name + "Type");
            this.setSize(300, 160);
            this.setLocationRelativeTo(null);
            this.setResizable(false);
            this.setLayout(null);

            mssgLabel = new JLabel(name + " as:");
            mssgLabel.setFont(new Font("Ariel", Font.PLAIN, 14));
            mssgLabel.setBounds(10, 5, 200, 25);

            String[] TypesArr = {"Tree", "Paper"};
            typeComboBox = new JComboBox(TypesArr);
            typeComboBox.setFont(new Font("Ariel", Font.PLAIN, 14));
            typeComboBox.setBounds(10, 35, 260, 25);
            typeComboBox.addActionListener(this);
            selectedType = (String) typeComboBox.getItemAt(0);

            cancelButton = new JButton("Cancel");
            cancelButton.setBounds(10, 80, 100, 25);
            cancelButton.setFont(new Font("Ariel", Font.PLAIN, 14));
            cancelButton.addActionListener(this);

            OKButton = new JButton("OK");
            OKButton.setBounds(170, 80, 100, 25);
            OKButton.setFont(new Font("Ariel", Font.PLAIN, 14));
            OKButton.addActionListener(this);

            this.add(mssgLabel);
            this.add(typeComboBox);
            this.add(cancelButton);
            this.add(OKButton);
            this.setModal(true);
            this.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource() == cancelButton) {
                this.dispose();
            }
            if(e.getSource() == typeComboBox) {
                selectedType = (String) typeComboBox.getSelectedItem();
            }
            if(e.getSource() == OKButton){
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setSelectedFile(new File(System.getProperty("user.dir")));
                fileChooser.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt", "text"));
                int response = -1;
                if(this.name == "Import")
                    response = fileChooser.showOpenDialog(null);

                else if(this.name == "Export")
                    response = fileChooser.showSaveDialog(null);

                if (response == JFileChooser.APPROVE_OPTION) {
                    choosenFile = new File(fileChooser.getSelectedFile().getAbsolutePath());
                }
                this.dispose();
            }
        }
        public File getChoosenFile(){return choosenFile;}
        public String getSelectedType(){return selectedType;}

    }
    /********************************************************************************************/
    DrawingPanel drawingPanel;

    JPanel sideBarPanel;
    JButton importButton;
    JButton exportButton;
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

        importButton = new JButton("Import");
        importButton.setBounds(5, 30, 140, 30);
        importButton.setFont(new Font("Ariel", Font.PLAIN, 14));
        importButton.setFocusable(false);
        importButton.addActionListener(this);

        exportButton = new JButton("Export");
        exportButton.setBounds(5, 85, 140, 30);
        exportButton.setFont(new Font("Ariel", Font.PLAIN, 14));
        exportButton.setFocusable(false);
        exportButton.setEnabled(false);
        exportButton.addActionListener(this);


        printButton= new JButton("Print Paper");
        printButton.setBounds(5, 140, 140, 50);
        printButton.setFont(new Font("Ariel", Font.PLAIN, 14));
        printButton.setFocusable(false);
        printButton.setEnabled(false);
        printButton.addActionListener(this);

        sideBarPanel.add(importButton);
        sideBarPanel.add(exportButton);
        sideBarPanel.add(printButton);
        /*******************************************/
        this.add(sideBarPanel);
        this.add(drawingPanel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == importButton) {
            Type_Export_Import importDialog = new Type_Export_Import("Import");
            File file = importDialog.getChoosenFile();
            if(file != null) {
                tree = new Tree();
                if(importDialog.getSelectedType().equals("Tree"))
                    try {
                        tree.importStringFile(file);
                    }catch (Exception ex){
                        JOptionPane.showMessageDialog(null, "WRONG FILE ENTERED!!! Make sure to enter a tree file.", "Warning", JOptionPane.WARNING_MESSAGE);
                    }
                else if(importDialog.getSelectedType().equals("Paper"))
                    try {
                        tree.importPaper(file);
                    }catch (Exception ex){
                        JOptionPane.showMessageDialog(null, "WRONG FILE ENTERED!!! Make sure to enter a paper file.", "Warning", JOptionPane.WARNING_MESSAGE);
                    }

                drawingPanel.paintTree(tree.getRoot());
                exportButton.setEnabled(true);
                printButton.setEnabled(true);
            }
        }
        if(e.getSource() == exportButton){
            Type_Export_Import exporttDialog = new Type_Export_Import("Export");
            File file = exporttDialog.getChoosenFile();
            if(file != null) {
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
                if(exporttDialog.getSelectedType().equals("Tree"))
                    tree.exportStringFile(file);
                else if(exporttDialog.getSelectedType().equals("Paper"))
                    tree.exportPaper(file);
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
