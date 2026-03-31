package Studentdb_pack;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Student implements ActionListener {
    JFrame jFrame;
    JLabel jLabelrno, jLabelnm, jLabelcourse, jLabelfee;
    JTextField jTextFieldrno, jTextFieldname, jTextFieldcourse, jTextFieldfee;
    JButton jButtonfirst, jButtonnext, jButtonprev, jButtonlast, jButtonnew, jButtoninsert, jButtonupdte, jButtondelete, jButtonclear, jButtonexit;
    Font font;


    public Student() {
        font = new Font("Arial", Font.BOLD, 16);
        jFrame = new JFrame("Student Database");
        jFrame.setBounds(100, 100, 500, 450);
        jFrame.setLayout(null);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        
        jLabelrno = new JLabel("Roll No:");
        jLabelrno.setBounds(50, 40, 100, 30);
        jLabelrno.setFont(font);
        jFrame.add(jLabelrno);

        jLabelnm = new JLabel("Name:");
        jLabelnm.setBounds(50, 80, 100, 30);
        jLabelnm.setFont(font);
        jFrame.add(jLabelnm);

        jLabelcourse = new JLabel("Course:");
        jLabelcourse.setBounds(50, 120, 100, 30);
        jLabelcourse.setFont(font);
        jFrame.add(jLabelcourse);

        jLabelfee = new JLabel("Fees:");
        jLabelfee.setBounds(50, 160, 100, 30);
        jLabelfee.setFont(font);
        jFrame.add(jLabelfee);

        // TextFields
        jTextFieldrno = new JTextField();
        jTextFieldrno.setBounds(160, 40, 200, 30);
        jTextFieldrno.setFont(font);
        jFrame.add(jTextFieldrno);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(160, 80, 200, 30);
        jTextFieldname.setFont(font);
        jFrame.add(jTextFieldname);

        jTextFieldcourse = new JTextField();
        jTextFieldcourse.setBounds(160, 120, 200, 30);
        jTextFieldcourse.setFont(font);
        jFrame.add(jTextFieldcourse);

        jTextFieldfee = new JTextField();
        jTextFieldfee.setBounds(160, 160, 200, 30);
        jTextFieldfee.setFont(font);
        jFrame.add(jTextFieldfee);

        // Buttons
        jButtonfirst = new JButton("First");
        jButtonnext = new JButton("Next");
        jButtonprev = new JButton("Prev");
        jButtonlast = new JButton("Last");
        jButtonnew = new JButton("New");
        jButtoninsert = new JButton("Insert");
        jButtonupdte = new JButton("Update");
        jButtondelete = new JButton("Delete");
        jButtonclear = new JButton("Clear");
        jButtonexit = new JButton("Exit");

        JButton[] btns = {jButtonfirst, jButtonnext, jButtonprev, jButtonlast, jButtonnew,
                jButtoninsert, jButtonupdte, jButtondelete, jButtonclear, jButtonexit};

        int x = 20, y = 220;
        for (int i = 0; i < btns.length; i++) {
            btns[i].setBounds(x, y, 100, 35);
            btns[i].setFont(font);
            btns[i].addActionListener(this);
            jFrame.add(btns[i]);
            x += 110;
            if (x > 400) {
                x = 20;
                y += 50;
            }
        }

        jFrame.setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try
        {
            //step1 : Load the Driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //step2 : establish connection to DB
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb?useTimezone=true&serverTimezone=UTC",
                    "root","Sa123");


            PreparedStatement pstmt = con.prepareStatement("select * from student");
            ResultSet rs = pstmt.executeQuery();

            if(rs.next() == true)
            {
                jTextFieldrno.setText(rs.getString(1));
                jTextFieldname.setText(rs.getString(2));
                jTextFieldcourse.setText(rs.getString(3));
                jTextFieldfee.setText(rs.getString(4));

            }

            con.close();

        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }




}
