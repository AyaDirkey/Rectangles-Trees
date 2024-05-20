package com.company;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

public class ExportImportType extends JDialog implements ActionListener {
    String name;
    JLabel mssgLabel;
    JComboBox typeComboBox;
    String selectedType;
    JButton cancelButton, OKButton;
    File choosenFile;
    ExportImportType(String name) {
        this.name = name;
        this.setTitle(name + "Type");
        this.setSize(300, 160);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0x663399));
        if(name.equals("Export"))
            this.setIconImage(new ImageIcon("icons\\export_icon.png").getImage());
        else if (name.equals("Import"))
            this.setIconImage(new ImageIcon("icons\\import_icon.png").getImage());
        this.setResizable(false);
        this.setLayout(null);
        /*this.getRootPane().putClientProperty("JRootPane.titleBarBackground", new Color(0x663399));
        this.getRootPane().putClientProperty("JRootPane.titleBarForeground", Color.white);*/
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
        button.addActionListener(this);
        button.setFont(new Font("Ariel", Font.BOLD, 16));
        button.setForeground(Color.white);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setFocusable(false);
        button.setContentAreaFilled(false);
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
                if (!choosenFile.exists()) {
                    try {
                        if(choosenFile.getName().lastIndexOf(".") == -1)
                            choosenFile = new File(choosenFile.getAbsolutePath() + ".txt");
                        choosenFile.createNewFile();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
            this.dispose();
        }
    }
    public File getChoosenFile(){return choosenFile;}
    public String getSelectedType(){return selectedType;}

}
