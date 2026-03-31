package pack_6nov_jdbcgui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentGui implements ActionListener {


    JFrame jFrame;
    JLabel jLabelrno, jLabelnm, jLabelcourse, jLabelfee;
    JTextField jTextFieldrno, jTextFieldname, jTextFieldcourse, jTextFieldfee;
    JButton jButtonfirst, jButtonnext, jButtonprev, jButtonlast, jButtonnew, jButtoninsert, jButtonupdte, jButtondelete, jButtonclear, jButtonexit;
    Font font;

    Connection con;
    PreparedStatement pstmt;
    ResultSet rs;


    public StudentGui() {
        font = new Font("Aerial", Font.BOLD, 18);
        jFrame = new JFrame("Student Database GUI");
        jFrame.setBounds(10, 10, 500, 450);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jLabelrno = new JLabel("Roll no.");
        jLabelrno.setBounds(20, 30, 150, 30);
        jLabelrno.setFont(font);

        jTextFieldrno = new JTextField();
        jTextFieldrno.setBounds(130, 30, 250, 30);
        jTextFieldrno.setFont(font);

        jLabelnm = new JLabel("Name");
        jLabelnm.setBounds(20, 75, 150, 30);
        jLabelnm.setFont(font);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(130, 75, 250, 30);
        jTextFieldname.setFont(font);

        jLabelcourse = new JLabel("Course");
        jLabelcourse.setBounds(20, 120, 150, 30);
        jLabelcourse.setFont(font);

        jTextFieldcourse = new JTextField();
        jTextFieldcourse.setBounds(130, 120, 250, 30);
        jTextFieldcourse.setFont(font);

        jLabelfee = new JLabel("Fee");
        jLabelfee.setBounds(20, 165, 150, 30);
        jLabelfee.setFont(font);

        jTextFieldfee = new JTextField();
        jTextFieldfee.setBounds(130, 165, 250, 30);
        jTextFieldfee.setFont(font);

        jButtonfirst = new JButton("First");
        jButtonfirst.setBounds(20, 220, 100, 40);
        jButtonfirst.setFont(font);

        jButtonnext = new JButton("Next");
        jButtonnext.setBounds(130, 220, 100, 40);
        jButtonnext.setFont(font);

        jButtonprev = new JButton("Prev");
        jButtonprev.setBounds(240, 220, 100, 40);
        jButtonprev.setFont(font);

        jButtonlast = new JButton("Last");
        jButtonlast.setBounds(350, 220, 100, 40);
        jButtonlast.setFont(font);

        jButtonnew = new JButton("New");
        jButtonnew.setBounds(20, 270, 100, 40);
        jButtonnew.setFont(font);

        jButtoninsert = new JButton("Insert");
        jButtoninsert.setBounds(130, 270, 100, 40);
        jButtoninsert.setFont(font);

        jButtonupdte = new JButton("Update");
        jButtonupdte.setBounds(240, 270, 100, 40);
        jButtonupdte.setFont(font);

        jButtondelete = new JButton("Delete");
        jButtondelete.setBounds(350, 270, 100, 40);
        jButtondelete.setFont(font);

        jButtonclear = new JButton("Clear");
        jButtonclear.setBounds(20, 320, 100, 40);
        jButtonclear.setFont(font);

        jButtonexit = new JButton("Exit");
        jButtonexit.setBounds(130, 320, 100, 40);
        jButtonexit.setFont(font);

        // Add components
        jFrame.add(jLabelrno);
        jFrame.add(jTextFieldrno);
        jFrame.add(jLabelnm);
        jFrame.add(jTextFieldname);
        jFrame.add(jLabelcourse);
        jFrame.add(jTextFieldcourse);
        jFrame.add(jLabelfee);
        jFrame.add(jTextFieldfee);
        jFrame.add(jButtonfirst);
        jFrame.add(jButtonnext);
        jFrame.add(jButtonprev);
        jFrame.add(jButtonlast);
        jFrame.add(jButtonnew);
        jFrame.add(jButtoninsert);
        jFrame.add(jButtonupdte);
        jFrame.add(jButtondelete);
        jFrame.add(jButtonclear);
        jFrame.add(jButtonexit);

        // Add listeners
        jButtonfirst.addActionListener(this);
        jButtonnext.addActionListener(this);
        jButtonprev.addActionListener(this);
        jButtonlast.addActionListener(this);
        jButtonnew.addActionListener(this);
        jButtoninsert.addActionListener(this);
        jButtonupdte.addActionListener(this);
        jButtondelete.addActionListener(this);
        jButtonclear.addActionListener(this);
        jButtonexit.addActionListener(this);

        jFrame.setLayout(null);
        jFrame.setVisible(true);

        connectToDB();
    }

    public void connectToDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb?useTimezone=true&serverTimezone=UTC",
                    "root", "Sa123");
            getDataFromDB();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getDataFromDB() {
        try {
            pstmt = con.prepareStatement("select * from student", ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                showData();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showData() {
        try {
            jTextFieldrno.setText(rs.getString(1));
            jTextFieldname.setText(rs.getString(2));
            jTextFieldcourse.setText(rs.getString(3));
            jTextFieldfee.setText(rs.getString(4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void clearAll() {
        jTextFieldrno.setText("");
        jTextFieldname.setText("");
        jTextFieldcourse.setText("");
        jTextFieldfee.setText("");
    }

    public void updateData() {
        try {
            int rno = Integer.parseInt(jTextFieldrno.getText());
            String name = jTextFieldname.getText();
            String crs = jTextFieldcourse.getText();
            float fee = Float.parseFloat(jTextFieldfee.getText());

            pstmt = con.prepareStatement("update student set name = ?, course = ?, fees = ? where rno = ?");
            pstmt.setString(1, name);
            pstmt.setString(2, crs);
            pstmt.setFloat(3, fee);
            pstmt.setInt(4, rno);

            int n = pstmt.executeUpdate();
            if (n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data Updated Successfully");
                getDataFromDB();
            } else {
                JOptionPane.showMessageDialog(jFrame, "Data Updation Error");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void insertData() {
        try {
            int rno = Integer.parseInt(jTextFieldrno.getText());
            String name = jTextFieldname.getText();
            String crs = jTextFieldcourse.getText();
            float fee = Float.parseFloat(jTextFieldfee.getText());

            pstmt = con.prepareStatement("insert into student(rno,name,course,fees) values(?,?,?,?)");
            pstmt.setInt(1, rno);
            pstmt.setString(2, name);
            pstmt.setString(3, crs);
            pstmt.setFloat(4, fee);

            int n = pstmt.executeUpdate();
            if (n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data Inserted Successfully");
                getDataFromDB();
            } else {
                JOptionPane.showMessageDialog(jFrame, "Data Insertion Error");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void deleteData() {
        try {
            int rno = Integer.parseInt(jTextFieldrno.getText());

            pstmt = con.prepareStatement("delete from student where rno = ?");
            pstmt.setInt(1, rno);

            int n = pstmt.executeUpdate();

            if (n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data Deleted Successfully");
                getDataFromDB();
            } else {
                JOptionPane.showMessageDialog(jFrame, "No Record Found to Delete");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == jButtonfirst) {
                if (rs.first())
                    showData();
            } else if (e.getSource() == jButtonnext) {
                if (rs.next())
                    showData();
                else
                    JOptionPane.showMessageDialog(jFrame, "Last Record");
            } else if (e.getSource() == jButtonprev) {
                if (rs.previous())
                    showData();
                else
                    JOptionPane.showMessageDialog(jFrame, "First Record");
            } else if (e.getSource() == jButtonlast) {
                if (rs.last())
                    showData();
            } else if (e.getSource() == jButtonnew) {
                clearAll();
            } else if (e.getSource() == jButtoninsert) {
                insertData();
            } else if (e.getSource() == jButtonupdte) {
                updateData();
            } else if (e.getSource() == jButtondelete) {
                deleteData();
            } else if (e.getSource() == jButtonclear) {
                clearAll();
            } else if (e.getSource() == jButtonexit) {
                con.close();
                jFrame.dispose();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
new StudentGui();
    }
}
