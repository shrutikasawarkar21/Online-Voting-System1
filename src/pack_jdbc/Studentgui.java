package pack_jdbc;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class Studentgui implements ActionListener
{
    //region Variables
    JFrame jFrame;
    JLabel jLabelrno,jLabelnm,jLabelcourse,jLabelfee;
    JTextField jTextFieldrno,jTextFieldname,jTextFieldcourse,jTextFieldfee;
    JButton jButtonfirst,jButtonnext,jButtonprev,jButtonlast,jButtonnew,jButtoninsert,jButtonupdte,jButtondelete,jButtonclear,jButtonexit;
    Font font;

    Connection con;
    PreparedStatement pstmt;
    ResultSet rs;
    //endregion

    public Studentgui(){
        font = new Font("Aerial", Font.BOLD, 18);
        jFrame = new JFrame();
        jFrame.setBounds(10, 10, 500, 500);

        jLabelrno = new JLabel();
        jLabelrno.setBounds(20,30,150,30);
        jLabelrno.setText("Roll no.");
        jLabelrno.setFont(font);

        jTextFieldrno = new JTextField();
        jTextFieldrno.setBounds(130,30,250,30);
        jTextFieldrno.setFont(font);

        jLabelnm = new JLabel();
        jLabelnm.setBounds(20,75,150,30);
        jLabelnm.setText("Name");
        jLabelnm.setFont(font);

        jTextFieldname = new JTextField();
        jTextFieldname.setBounds(130,75,250,30);
        jTextFieldname.setFont(font);

        jLabelcourse = new JLabel();
        jLabelcourse.setBounds(20,120,150,30);
        jLabelcourse.setText("Course");
        jLabelcourse.setFont(font);

        jTextFieldcourse = new JTextField();
        jTextFieldcourse.setBounds(130,120,250,30);
        jTextFieldcourse.setFont(font);

        jLabelfee = new JLabel();
        jLabelfee.setBounds(20,165,150,30);
        jLabelfee.setText("Fee");
        jLabelfee.setFont(font);

        jTextFieldfee = new JTextField();
        jTextFieldfee.setBounds(130,165,250,30);
        jTextFieldfee.setFont(font);

        jButtonfirst = new JButton();
        jButtonfirst.setBounds(20,220,100,40);
        jButtonfirst.setText("First");
        jButtonfirst.setFont(font);

        jButtonnext = new JButton();
        jButtonnext.setBounds(130,220,100,40);
        jButtonnext.setText("Next");
        jButtonnext.setFont(font);

        jButtonprev = new JButton();
        jButtonprev.setBounds(240,220,100,40);
        jButtonprev.setText("Prev");
        jButtonprev.setFont(font);

        jButtonlast = new JButton();
        jButtonlast.setBounds(350,220,100,40);
        jButtonlast.setText("Last");
        jButtonlast.setFont(font);

        jButtonnew = new JButton();
        jButtonnew.setBounds(20,270,100,40);
        jButtonnew.setText("New");
        jButtonnew.setFont(font);

        jButtoninsert = new JButton();
        jButtoninsert.setBounds(130,270,100,40);
        jButtoninsert.setText("Insert");
        jButtoninsert.setFont(font);

        jButtonupdte = new JButton();
        jButtonupdte.setBounds(240,270,100,40);
        jButtonupdte.setText("Update");
        jButtonupdte.setFont(font);

        jButtondelete = new JButton();
        jButtondelete.setBounds(350,270,100,40);
        jButtondelete.setText("Delete");
        jButtondelete.setFont(font);

        jButtonclear = new JButton();
        jButtonclear.setBounds(20,320,100,40);
        jButtonclear.setText("Clear");
        jButtonclear.setFont(font);

        jButtonexit = new JButton();
        jButtonexit.setBounds(130,320,100,40);
        jButtonexit.setText("Exit");
        jButtonexit.setFont(font);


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

        jButtonfirst.addActionListener(this);
        jButtonnext.addActionListener(this);
        jButtonprev.addActionListener(this);
        jButtonlast.addActionListener(this);
        jButtonnew.addActionListener(this);
        jButtoninsert.addActionListener(this);


        jFrame.setLayout(null);
        jFrame.setVisible(true);

        connectToDB();

    }

    public void connectToDB()
    {
        try
        {
            //step1 : Load the Driver class
            Class.forName("com.mysql.cj.jdbc.Driver");

            //step2 : establish connection to DB
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb?useTimezone=true&serverTimezone=UTC",
                    "root","Sa123");

            getDataFromDB();
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    public void getDataFromDB()
    {
        try
        {
            pstmt = con.prepareStatement("select * from student",ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
            rs = pstmt.executeQuery();
            if(rs.next() == true)
            {
                displayData();
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    public void displayData()
    {
        try
        {
            jTextFieldrno.setText(rs.getString(1));
            jTextFieldname.setText(rs.getString(2));
            jTextFieldcourse.setText(rs.getString(3));
            jTextFieldfee.setText(rs.getString(4));
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }
    }

    public void insertDataIntoDB()
    {
        try
        {
            int rno = Integer.parseInt(jTextFieldrno.getText());
            String name = jTextFieldname.getText();
            String course = jTextFieldcourse.getText();
            float fee = Float.parseFloat(jTextFieldfee.getText());

            String sql = "insert into student values(?,?,?,?)";

            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1,rno);
            pstmt.setString(2,name);
            pstmt.setString(3,course);
            pstmt.setFloat(4,fee);

            int n = pstmt.executeUpdate();
            if(n > 0) {
                JOptionPane.showMessageDialog(jFrame, "Data insert success ");
                getDataFromDB();
            }
            else
                JOptionPane.showMessageDialog(jFrame,"Data insert UnSuccess ");


        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }


    public void actionPerformed(ActionEvent e){
        try
        {
            if(e.getSource() == jButtonfirst)
            {
                if(rs.first() == true)
                {
                    displayData();
                }
            }
            else if(e.getSource() == jButtonnext)
            {
                if(rs.next() == true)
                {
                    displayData();
                }
                else
                {
                    JOptionPane.showMessageDialog(jFrame,"Last Record ");
                }
            }
            else if(e.getSource() == jButtonprev)
            {
                if(rs.previous() == true)
                {
                    displayData();
                }
                else
                {
                    JOptionPane.showMessageDialog(jFrame,"First Record ");
                }
            }
            else if(e.getSource() == jButtonlast)
            {
                if(rs.last() == true)
                {
                    displayData();
                }
            }
            else if(e.getSource() == jButtonnew)
            {
                clearALL();
            }
            else if(e.getSource() == jButtoninsert)
            {
                insertDataIntoDB();
            }


        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }

    }

    public void clearALL()
    {
        jTextFieldfee.setText("");
        jTextFieldcourse.setText("");
        jTextFieldname.setText("");
        jTextFieldrno.setText("");
    }
}