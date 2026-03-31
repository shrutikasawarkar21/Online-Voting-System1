package pack_gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui implements ActionListener {
    JFrame jFrame;
    JTextField jTextField1, jTextField2;
    JButton jButtoncopy, jButtonclear;
    Font font;

    public Gui() {
        font = new Font("Consolas", Font.BOLD, 15);

        jFrame = new JFrame();
        jFrame.setBounds(100, 100, 400, 300);
        jFrame.setTitle("Copy & Clear Example");
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.getContentPane().setBackground(Color.lightGray);
        jFrame.setLayout(null);

        jTextField1 = new JTextField();
        jTextField1.setBounds(100, 40, 180, 30);
        jTextField1.setFont(font);
        jFrame.add(jTextField1);

        jTextField2 = new JTextField();
        jTextField2.setBounds(100, 90, 180, 30);
        jTextField2.setFont(font);
        jFrame.add(jTextField2);

        jButtoncopy = new JButton();
        jButtoncopy.setText("Copy");
        jButtoncopy.setBounds(80, 150, 100, 30);
        jButtoncopy.setFont(font);
        jFrame.add(jButtoncopy);

        jButtonclear = new JButton();
        jButtonclear.setText("Clear");
        jButtonclear.setBounds(200, 150, 100, 30);
        jButtonclear.setFont(font);
        jFrame.add(jButtonclear);

        jButtoncopy.addActionListener(this);
        jButtonclear.addActionListener(this);

        jFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == jButtoncopy) {
                jTextField1.setText("Hello");
                jTextField2.setText("Hello");
            } else if (e.getSource() == jButtonclear) {
                jTextField1.setText("");
                jTextField2.setText("");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}