package pack_gui_HW;

import javax.swing.*;
import java.awt.*;

public class Java {

    JFrame jFrame;
    JLabel jLabelname;
    JTextField jTextFieldname;
    JButton jButtonFirst, jButtonNext, jButtonPrevious, jButtonlast, jButtonNew, jButtonInsert, jButtonUpdate, jButtonDelete, jButtonClear, jButtonexit;
    Font font;

    public Java() {

        font = new Font("Consolas", Font.BOLD, 18);

        jFrame = new JFrame();
        jFrame.setBounds(20, 20, 750, 500);


        jLabelname = new JLabel();
        jLabelname.setText("Roll no.");
        jLabelname.setBounds(20, 20, 100, 30);
        jLabelname.setFont(font);
        jFrame.add(jLabelname);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(140, 20, 200, 30);
        jTextFieldname.setFont(font);
        jFrame.add(jTextFieldname);

        jLabelname = new JLabel();
        jLabelname.setText("Name");
        jLabelname.setBounds(20, 60, 100, 30);
        jLabelname.setFont(font);
        jFrame.add(jLabelname);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(140, 60, 200, 30);
        jTextFieldname.setFont(font);
        jFrame.add(jTextFieldname);

        jLabelname = new JLabel();
        jLabelname.setText("Course");
        jLabelname.setBounds(20, 100, 100, 30);
        jLabelname.setFont(font);
        jFrame.add(jLabelname);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(140, 100, 200, 30);
        jTextFieldname.setFont(font);
        jFrame.add(jTextFieldname);

        jLabelname = new JLabel();
        jLabelname.setText(" Fee ");
        jLabelname.setBounds(20, 140, 100, 30);
        jLabelname.setFont(font);
        jFrame.add(jLabelname);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(140, 140, 200, 30);
        jTextFieldname.setFont(font);
        jFrame.add(jTextFieldname);

        jButtonFirst = new JButton(" First ");
        jButtonFirst.setBounds(20, 200, 150, 40);
        jFrame.add(jButtonFirst);


        jButtonNext = new JButton(" Next ");
        jButtonNext.setBounds(200, 200, 150, 40);
        jFrame.add(jButtonNext);


        jButtonPrevious = new JButton(" Previous ");
        jButtonPrevious.setBounds(380, 200, 150, 40);
        jFrame.add(jButtonPrevious);


        jButtonlast = new JButton(" Last ");
        jButtonlast.setBounds(560, 200, 150, 40);
        jFrame.add(jButtonlast);

        jButtonNew = new JButton(" New ");
        jButtonNew.setBounds(20, 260, 150, 40);
        jFrame.add(jButtonNew);

        jButtonInsert = new JButton(" Insert ");
        jButtonInsert.setBounds(200, 260, 150, 40);
        jFrame.add(jButtonInsert);


        jButtonUpdate = new JButton(" Update");
        jButtonUpdate.setBounds(380, 260, 150, 40);
        jFrame.add(jButtonUpdate);


        jButtonDelete = new JButton(" Delete ");
        jButtonDelete.setBounds(560, 260, 150, 40);
        jFrame.add(jButtonDelete);

        jButtonClear = new JButton(" Clear ");
        jButtonClear.setBounds(20, 320, 150, 40);
        jFrame.add(jButtonClear);


        jButtonexit = new JButton(" Exit ");
        jButtonexit.setBounds(200, 320, 150, 40);
        jFrame.add(jButtonexit);
        jFrame.setLayout(null);
        jFrame.setVisible(true);
    }
}




