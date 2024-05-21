package com.company;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;

public class InputPapersDialog extends JDialog implements ActionListener {

    public class EnterString extends JDialog implements ActionListener{
        JTextArea mssgTextArea, noteMssgTestArea;
        JTextField stringTreePapersField;
        JButton enterButton, cancelButton;
        JLabel warningLabel;
        String papers;
        EnterString (){
            this.setTitle("Input Paper");
            this.setSize(520, 160);
            this.setLocationRelativeTo(null);
            this.getContentPane().setBackground(new Color(0x663399));
            this.setIconImage(new ImageIcon("icons\\papers_icon.png").getImage());
            this.setResizable(false);
            this.setLayout(null);
            /*this.getRootPane().putClientProperty("JRootPane.titleBarBackground", new Color(0x663399));
            this.getRootPane().putClientProperty("JRootPane.titleBarForeground", Color.white);*/
            papers = "";
            mssgTextArea = new JTextArea("Enter Papers:");
            mssgTextArea.setFont(new Font("Ariel", Font.BOLD, 16));
            mssgTextArea.setBounds(5, 5, 150, 25);
            mssgTextArea.setForeground(Color.white);
            mssgTextArea.setBackground(new Color(0x663399));
            mssgTextArea.setEditable(false);

            noteMssgTestArea = new JTextArea("Note: Papers are separated by space, Make sure not to add any extra spaces.");
            noteMssgTestArea.setFont(new Font("Ariel", Font.BOLD, 10));
            noteMssgTestArea.setBounds(5, 30, 400, 25);
            noteMssgTestArea.setForeground(Color.white);
            noteMssgTestArea.setBackground(new Color(0x663399));
            noteMssgTestArea.setEditable(false);

            stringTreePapersField = new JTextField();
            stringTreePapersField.setBounds(5, 45, 490, 30);
            stringTreePapersField.setFont(new Font("Ariel", Font.BOLD, 16));
            int y_button = 80;
            cancelButton = createButton("Cancel", 40, y_button);
            cancelButton.addActionListener(this);
            enterButton = createButton("Enter", 350, y_button);
            enterButton.addActionListener(this);
            warningLabel = new JLabel();
            warningLabel.setFont(new Font("Ariel", Font.BOLD, 12));
            warningLabel.setBounds(5, 70, 200, 25);
            warningLabel.setForeground(Color.red);

            this.add(mssgTextArea);
            this.add(noteMssgTestArea);
            this.add(stringTreePapersField);
            this.add(cancelButton);
            this.add(enterButton);
            this.add(warningLabel);
            this.setModal(true);
            this.setVisible(true);
        }

        public String getPapers() {
            return papers;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if(e.getSource() == cancelButton)
                this.dispose();
            else if(e.getSource() == enterButton){
                papers = stringTreePapersField.getText();
                if(papers.equals("")){
                    warningLabel.setText("Please Write Down Your Papers");
                }
                else {
                    stringToFile(papers);
                    file = dataFile;
                    this.dispose();
                }
            }
        }
    }
    /******************************************************************/
    JButton fileButton, stringButton, cancelButton;
    JTextArea mssgTextArea;
    File file, dataFile;
    InputPapersDialog(){
        this.setTitle("Input Papers");
        this.setSize(315, 140);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0x663399));
        this.setIconImage(new ImageIcon("icons\\papers_icon.png").getImage());
        this.setResizable(false);
        this.setLayout(null);
        /*this.getRootPane().putClientProperty("JRootPane.titleBarBackground", new Color(0x663399));
        this.getRootPane().putClientProperty("JRootPane.titleBarForeground", Color.white);*/
        dataFile= new File("data.txt");


        mssgTextArea = new JTextArea("How would you like to input \n your papers?");
        mssgTextArea.setFont(new Font("Ariel", Font.BOLD, 16));
        mssgTextArea.setBounds(10, 5, 300, 50);
        mssgTextArea.setForeground(Color.white);
        mssgTextArea.setBackground(new Color(0x663399));
        mssgTextArea.setEditable(false);
        int y_button = 60;
        cancelButton = createButton("Cancel", 0, y_button);
        cancelButton.addActionListener(this);
        stringButton = createButton("String", 100, y_button);
        stringButton.addActionListener(this);
        fileButton = createButton("File", 200, y_button);
        fileButton.addActionListener(this);

        this.add(mssgTextArea);
        this.add(fileButton);
        this.add(stringButton);
        this.add(cancelButton);
        this.setModal(true);
        this.setVisible(true);
    }
    public JButton createButton(String name, int x, int y) {
        JButton button = new JButton(name);
        button.setBounds(x, y, 100, 30);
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
    public File getFile(){return file;}

    public void stringToFile (String papers){
        try{
            FileWriter fw=new FileWriter(dataFile);
            String[] papersArray=papers.split(" ");
            for (int i = 0; i<papersArray.length; i++) {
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == cancelButton)
            this.dispose();
        if(e.getSource() == fileButton){
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new File(System.getProperty("user.dir")));
            fileChooser.setFileFilter(new FileNameExtensionFilter("TEXT FILES", "txt", "text"));
            int response = fileChooser.showOpenDialog(null);
            if (response == JFileChooser.APPROVE_OPTION) {
                file = new File(fileChooser.getSelectedFile().getAbsolutePath());
            }
            this.dispose();
        }
        else if(e.getSource() == stringButton){
            EnterString enterString = new EnterString();
            this.dispose();
        }
    }
}
