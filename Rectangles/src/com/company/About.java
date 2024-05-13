package com.company;

import javax.swing.*;
import java.awt.*;

public class About extends JDialog{

    JLabel textLabel;
    JTextArea textArea;
    JTextArea endingTextArea;
    About (){
        this.setTitle("About Team");
        this.setSize(500, 450);
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(new Color(0xCEA2FD));
        this.setResizable(false);
        this.setLayout(null);

        textArea = new JTextArea();
        textArea.setBounds(10, 10, 480, 300);
        textArea.setFont(new Font("Ariel", Font.PLAIN, 20));
        textArea.setBackground(new Color(0xCEA2FD));
        textArea.setEditable(false);
        textArea.setText("Second year-Algorithms 2 Project, First Problem.\n\n" +
                "Team Members:\n" +
                "\t-Saleem Al-Khateeb\n" +
                "\t-Aya Dirkey\n" +
                "\t-Saleh Akhras\n" +
                "\t-Lana Al-Saadi\n\n" +
                "With the supervision of our teacher assistant:\n" +
                "\t-Tamador Al-Jabbawi\n");

        endingTextArea = new JTextArea();
        endingTextArea.setBounds(10, 380, 480, 20);
        endingTextArea.setBackground(new Color(0xCEA2FD));
        endingTextArea.setFont(new Font("Ariel", Font.BOLD, 12));
        endingTextArea.setEditable(false);
        endingTextArea.setText("© 2024 All Rights Reserved");

        this.add(textArea);
        this.add(endingTextArea);
        this.setModal(true);
        this.setVisible(true);
    }
}
