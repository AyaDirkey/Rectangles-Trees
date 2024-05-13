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
            this.getContentPane().setBackground(new Color(0x663399));
            this.setResizable(false);
            this.setLayout(null);

            mssgLabel = new JLabel(name + " as:");
            mssgLabel.setFont(new Font("Ariel", Font.BOLD, 16));
            mssgLabel.setBounds(10, 5, 200, 25);
            mssgLabel.setForeground(Color.white);

            String[] TypesArr = {"Tree", "Paper"};
            typeComboBox = new JComboBox(TypesArr);
            typeComboBox.setFont(new Font("Ariel", Font.BOLD, 16));
            typeComboBox.setBounds(10, 35, 260, 25);
            typeComboBox.addActionListener(this);
            typeComboBox.setFocusable(false);

            selectedType = (String) typeComboBox.getItemAt(0);

            cancelButton = createButton("Cancel", 10);
            OKButton = createButton("OK", 180);

            this.add(mssgLabel);
            this.add(typeComboBox);
            this.add(cancelButton);
            this.add(OKButton);
            this.setModal(true);
            this.setVisible(true);
        }
        public JButton createButton(String name, int x) {
            JButton button = new JButton(name);
            button.setBounds(x, 80, 100, 30);
            button.setFont(new Font("Ariel", Font.PLAIN, 14));
            button.addActionListener(this);
            button.setFont(new Font("Ariel", Font.BOLD, 16));
            button.setForeground(Color.white);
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
                if(this.name.equals("Import"))
                    response = fileChooser.showOpenDialog(null);

                else if(this.name.equals("Export"))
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
    ImageIcon printPaperIcon;
    ImageIcon printTreeIcon;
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

        Color sideColor = new Color(0x663399);

        sideBarPanel = new JPanel();
        sideBarPanel.setBounds(0, 0, 150, 720);
        sideBarPanel.setBackground(sideColor);
        sideBarPanel.setLayout(null);

        ImageIcon importIcon = new ImageIcon("icons\\import_icon.png");
        importButton = createSideButton("Import", 30, importIcon);

        ImageIcon exportIcon = new ImageIcon("icons\\export_icon.png");
        exportButton =createSideButton("Export", 85, exportIcon);;
        exportButton.setEnabled(false);

        printPaperIcon = new ImageIcon("icons\\paper_icon.png");
        printTreeIcon = new ImageIcon("icons\\tree_icon.png");
        printButton= createSideButton("Print Paper", 140, printPaperIcon);
        printButton.setEnabled(false);

        sideBarPanel.add(importButton);
        sideBarPanel.add(exportButton);
        sideBarPanel.add(printButton);
        /*******************************************/
        this.add(sideBarPanel);
        this.add(drawingPanel);
        this.setVisible(true);
    }
    public JButton createSideButton(String name, int y, ImageIcon icon){
        JButton button= new JButton(name);
        button.setBounds(0, y, 150, 25);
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
                        drawingPanel.paintTree(tree.getRoot());
                        exportButton.setEnabled(true);
                        printButton.setEnabled(true);
                    }catch (Exception ex){
                        JOptionPane.showMessageDialog(null, "WRONG FILE ENTERED!!! Make sure to enter a tree file.", "Warning", JOptionPane.WARNING_MESSAGE);
                    }
                else if(importDialog.getSelectedType().equals("Paper"))
                    try {
                        tree.importPaper(file);
                        drawingPanel.paintTree(tree.getRoot());
                        exportButton.setEnabled(true);
                        printButton.setEnabled(true);
                    }catch (Exception ex){
                        JOptionPane.showMessageDialog(null, "WRONG FILE ENTERED!!! Make sure to enter a paper file.", "Warning", JOptionPane.WARNING_MESSAGE);
                    }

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
                printButton.setIcon(printTreeIcon);
            }
            else if(printButton.getText().equals("Print Tree")){
                drawingPanel.paintTree(tree.getRoot());
                printButton.setText("Print Paper");
                printButton.setIcon(printPaperIcon);
            }
        }
    }
}
