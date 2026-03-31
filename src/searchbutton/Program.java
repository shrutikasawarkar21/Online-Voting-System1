package searchbutton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

    public class Program implements ActionListener {

        JFrame jFrame;
        JLabel jLabelrno, jLabelnm, jLabelcourse, jLabelfee, jLabelsearch;
        JTextField jTextFieldrno, jTextFieldname, jTextFieldcourse, jTextFieldfee, jTextFieldsearch;
        JButton jButtonfirst, jButtonnext, jButtonprev, jButtonlast, jButtonnew, jButtoninsert, jButtonupdte,
                jButtondelete, jButtonclear, jButtonexit, jButtonsearch;
        Font font;

        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        public Program() {
            font = new Font("Aerial", Font.BOLD, 18);
            jFrame = new JFrame();
            jFrame.setBounds(10, 10, 700, 500); // increased width to fit search area
            jFrame.setLayout(null);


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

            // Search Section
            jLabelsearch = new JLabel("Search Roll No:");
            jLabelsearch.setBounds(420, 30, 150, 30);
            jLabelsearch.setFont(font);

            jTextFieldsearch = new JTextField();
            jTextFieldsearch.setBounds(420, 70, 200, 30);
            jTextFieldsearch.setFont(font);

            jButtonsearch = new JButton("Search");
            jButtonsearch.setBounds(470, 115, 120, 35);
            jButtonsearch.setFont(font);

            //  Buttons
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


            jFrame.add(jLabelrno);
            jFrame.add(jTextFieldrno);
            jFrame.add(jLabelnm);
            jFrame.add(jTextFieldname);
            jFrame.add(jLabelcourse);
            jFrame.add(jTextFieldcourse);
            jFrame.add(jLabelfee);
            jFrame.add(jTextFieldfee);
            jFrame.add(jLabelsearch);
            jFrame.add(jTextFieldsearch);
            jFrame.add(jButtonsearch);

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

            //Listeners

            jButtonfirst.addActionListener(this);
            jButtonnext.addActionListener(this);
            jButtonprev.addActionListener(this);
            jButtonlast.addActionListener(this);
            jButtonnew.addActionListener(this);
            jButtoninsert.addActionListener(this);
            jButtonsearch.addActionListener(this);

            jFrame.setVisible(true);
            connectToDB();
        }

        public void connectToDB() {
            try {

                Class.forName("com.mysql.cj.jdbc.Driver");

                // Step2 : establish connection to DB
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

        public void clearTextFields() {
            jTextFieldrno.setText("");
            jTextFieldname.setText("");
            jTextFieldcourse.setText("");
            jTextFieldfee.setText("");
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == jButtonfirst) {
                    if (rs.first()) {
                        showData();
                    }
                } else if (e.getSource() == jButtonnext) {
                    if (rs.next()) {
                        showData();
                    } else {
                        JOptionPane.showMessageDialog(jFrame, "Last Record");
                    }
                } else if (e.getSource() == jButtonprev) {
                    if (rs.previous()) {
                        showData();
                    }
                } else if (e.getSource() == jButtonlast) {
                    if (rs.last()) {
                        showData();
                    }
                }

               //Search Button
                else if (e.getSource() == jButtonsearch) {
                    String rollText = jTextFieldsearch.getText().trim();

                    if (rollText.isEmpty()) {
                        JOptionPane.showMessageDialog(jFrame, "Please enter Roll No to search.");
                        return;
                    }

                    try {
                        int roll = Integer.parseInt(rollText);
                        PreparedStatement ps = con.prepareStatement("SELECT * FROM student WHERE rno = ?");
                        ps.setInt(1, roll);
                        ResultSet rsSearch = ps.executeQuery();

                        if (rsSearch.next()) {
                            jTextFieldrno.setText(rsSearch.getString(1));
                            jTextFieldname.setText(rsSearch.getString(2));
                            jTextFieldcourse.setText(rsSearch.getString(3));
                            jTextFieldfee.setText(rsSearch.getString(4));
                        } else {
                            clearTextFields();
                            JOptionPane.showMessageDialog(jFrame, "Invalid Roll No.");
                        }
                    } catch (NumberFormatException nfe) {
                        JOptionPane.showMessageDialog(jFrame, "Roll No must be a valid number.");
                    }
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }

    }

///search button ke click pe HW