package pack_gui_;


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
        jFrame.setBounds(20, 20, 400, 200);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jTextField1 = new JTextField("hello");
        jTextField1.setBounds(20, 20, 120, 30);
        jTextField1.setFont(font);
        jFrame.add(jTextField1);

        jTextField2 = new JTextField();
        jTextField2.setBounds(160, 20, 120, 30);
        jTextField2.setFont(font);
        jFrame.add(jTextField2);

        jButtoncopy = new JButton();
        jButtoncopy.setText("Copy");
        jButtoncopy.setBounds(20, 70, 100, 30);
        jButtoncopy.setFont(font);
        jButtoncopy.addActionListener(this);
        jFrame.add(jButtoncopy);

        jButtonclear = new JButton();
        jButtonclear.setText("Clear");
        jButtonclear.setBounds(160, 70, 100, 30);
        jButtonclear.setFont(font);
        jButtonclear.addActionListener(this);
        jFrame.add(jButtonclear);

        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == jButtoncopy) {
                jTextField2.setText(jTextField1.getText());
            } else if (e.getSource() == jButtonclear) {
                jTextField1.setText("");
                jTextField2.setText("");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}


