package pack_delete_button;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;


public class StudentGui implements ActionListener {

        // GUI Components
        JFrame jFrame;
        JLabel jLabelrno, jLabelnm, jLabelcourse, jLabelfee;
        JTextField jTextFieldrno, jTextFieldname, jTextFieldcourse, jTextFieldfee;
        JButton jButtonfirst, jButtonnext, jButtonprev, jButtonlast, jButtonnew,
                jButtoninsert, jButtonupdate, jButtondelete, jButtonclear, jButtonexit;
        Font font;

        // Database objects
        Connection con;
        PreparedStatement pstmt;
        ResultSet rs;

        public StudentGui() {
            font = new Font("Arial", Font.BOLD, 16);
            jFrame = new JFrame("Student Form");
            jFrame.setBounds(100, 100, 550, 450);
            jFrame.setLayout(null);

            // Labels and TextFields
            jLabelrno = new JLabel("Roll No:");
            jLabelrno.setBounds(30, 30, 120, 30);
            jLabelrno.setFont(font);
            jFrame.add(jLabelrno);

            jTextFieldrno = new JTextField();
            jTextFieldrno.setBounds(150, 30, 250, 30);
            jTextFieldrno.setFont(font);
            jFrame.add(jTextFieldrno);

            jLabelnm = new JLabel("Name:");
            jLabelnm.setBounds(30, 75, 120, 30);
            jLabelnm.setFont(font);
            jFrame.add(jLabelnm);

            jTextFieldname = new JTextField();
            jTextFieldname.setBounds(150, 75, 250, 30);
            jTextFieldname.setFont(font);
            jFrame.add(jTextFieldname);

            jLabelcourse = new JLabel("Course:");
            jLabelcourse.setBounds(30, 120, 120, 30);
            jLabelcourse.setFont(font);
            jFrame.add(jLabelcourse);

            jTextFieldcourse = new JTextField();
            jTextFieldcourse.setBounds(150, 120, 250, 30);
            jTextFieldcourse.setFont(font);
            jFrame.add(jTextFieldcourse);

            jLabelfee = new JLabel("Fee:");
            jLabelfee.setBounds(30, 165, 120, 30);
            jLabelfee.setFont(font);
            jFrame.add(jLabelfee);

            jTextFieldfee = new JTextField();
            jTextFieldfee.setBounds(150, 165, 250, 30);
            jTextFieldfee.setFont(font);
            jFrame.add(jTextFieldfee);

            // Buttons
            jButtonfirst = new JButton("First");
            jButtonnext = new JButton("Next");
            jButtonprev = new JButton("Prev");
            jButtonlast = new JButton("Last");
            jButtonnew = new JButton("New");
            jButtoninsert = new JButton("Insert");
            jButtonupdate = new JButton("Update");
            jButtondelete = new JButton("Delete");
            jButtonclear = new JButton("Clear");
            jButtonexit = new JButton("Exit");

            JButton[] buttons = {jButtonfirst, jButtonnext, jButtonprev, jButtonlast,
                    jButtonnew, jButtoninsert, jButtonupdate, jButtondelete, jButtonclear, jButtonexit};

            int x = 30, y = 220;
            for (int i = 0; i < buttons.length; i++) {
                buttons[i].setFont(font);
                buttons[i].setBounds(x, y, 120, 35);
                jFrame.add(buttons[i]);
                buttons[i].addActionListener(this);
                x += 130;
                if (x > 400) {
                    x = 30;
                    y += 50;
                }
            }

            jFrame.setVisible(true);
            jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            connectToDB();
        }

        // Connect to Database
        public void connectToDB() {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/studentdb?useTimezone=true&serverTimezone=UTC",
                        "root", "Sa123");
                getDataFromDB();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(jFrame, "Database Connection Failed: " + e.getMessage());
            }
        }

        // Get data
        public void getDataFromDB() {
            try {
                pstmt = con.prepareStatement("SELECT * FROM student",
                        ResultSet.TYPE_SCROLL_SENSITIVE,
                        ResultSet.CONCUR_UPDATABLE);
                rs = pstmt.executeQuery();
                if (rs.next()) {
                    showData();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(jFrame, "Error Fetching Data: " + e.getMessage());
            }
        }

        // Show record in text fields
        public void showData() {
            try {
                jTextFieldrno.setText(rs.getString("rno"));
                jTextFieldname.setText(rs.getString("name"));
                jTextFieldcourse.setText(rs.getString("course"));
                jTextFieldfee.setText(rs.getString("fees"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // Clear fields
        public void clearAll() {
            jTextFieldrno.setText("");
            jTextFieldname.setText("");
            jTextFieldcourse.setText("");
            jTextFieldfee.setText("");
        }

        // Insert new record
        public void insertData() {
            try {
                int rno = Integer.parseInt(jTextFieldrno.getText());
                String name = jTextFieldname.getText();
                String crs = jTextFieldcourse.getText();
                float fee = Float.parseFloat(jTextFieldfee.getText());

                pstmt = con.prepareStatement("INSERT INTO student(rno, name, course, fees) VALUES(?, ?, ?, ?)");
                pstmt.setInt(1, rno);
                pstmt.setString(2, name);
                pstmt.setString(3, crs);
                pstmt.setFloat(4, fee);

                int n = pstmt.executeUpdate();
                if (n > 0) {
                    JOptionPane.showMessageDialog(jFrame, "Data Inserted Successfully");
                    getDataFromDB();
                }
            } catch (SQLIntegrityConstraintViolationException e) {
                JOptionPane.showMessageDialog(jFrame, "Roll No already exists!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(jFrame, "Insert Error: " + e.getMessage());
            }
        }

        // Update record
        public void updateData() {
            try {
                int rno = Integer.parseInt(jTextFieldrno.getText());
                String name = jTextFieldname.getText();
                String crs = jTextFieldcourse.getText();
                float fee = Float.parseFloat(jTextFieldfee.getText());

                pstmt = con.prepareStatement("UPDATE student SET name=?, course=?, fees=? WHERE rno=?");
                pstmt.setString(1, name);
                pstmt.setString(2, crs);
                pstmt.setFloat(3, fee);
                pstmt.setInt(4, rno);

                int n = pstmt.executeUpdate();
                if (n > 0) {
                    JOptionPane.showMessageDialog(jFrame, "Data Updated Successfully");
                    getDataFromDB();
                } else {
                    JOptionPane.showMessageDialog(jFrame, "Record not found");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(jFrame, "Update Error: " + e.getMessage());
            }
        }

        public void deletedata() {
            try {
                int rno = Integer.parseInt(jTextFieldrno.getText());
                String name = jTextFieldname.getText();
                String crs = jTextFieldcourse.getText();
                float fee = Float.parseFloat(jTextFieldfee.getText());

                pstmt = con.prepareStatement("DELETE FROM student WHERE rno=?");
                pstmt.setInt(1, rno);
                jTextFieldrno.setText("");
                jTextFieldname.setText("");
                jTextFieldcourse.setText("");
                jTextFieldfee.setText("");

                int n = pstmt.executeUpdate();
                if (n > 0) {
                    JOptionPane.showMessageDialog(jFrame, "Data deleted Successfully");
                    getDataFromDB();
                } else {
                    JOptionPane.showMessageDialog(jFrame, "Record not found");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(jFrame, "deletion Error: " + e.getMessage());
            }
        }

        // Handle button actions
        public void actionPerformed(ActionEvent e) {
            try {
                Object src = e.getSource();

                if (src == jButtonfirst) {
                    if (rs.first()) showData();
                } else if (src == jButtonnext) {
                    if (!rs.next()) {
                        rs.last();
                        JOptionPane.showMessageDialog(jFrame, "Last Record Reached");
                    } else showData();
                } else if (src == jButtonprev) {
                    if (!rs.previous()) {
                        rs.first();
                        JOptionPane.showMessageDialog(jFrame, "First Record Reached");
                    } else showData();
                } else if (src == jButtonlast) {
                    if (rs.last()) showData();
                } else if (src == jButtonnew || src == jButtonclear) {
                    clearAll();
                } else if (src == jButtoninsert) {
                    insertData();
                } else if (src == jButtonupdate) {
                    updateData();
                } else if (src == jButtonexit) {
                    con.close();
                    jFrame.dispose();
                } else if (src == jButtondelete) {
                    deletedata();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
        // Main method



