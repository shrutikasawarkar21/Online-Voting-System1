package voting_Project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class VotingSystemGUI {

    static Connection conn;
    static CardLayout cardLayout;
    static JPanel mainPanel;

    static String currentUser = "";

    // 🔹 Fonts
    static Font titleFont = new Font("Segoe UI", Font.BOLD, 50);
    static Font labelFont = new Font("Segoe UI", Font.BOLD, 22);
    static Font fieldFont = new Font("Segoe UI", Font.PLAIN, 18);

    public static void main(String[] args) {
        connectDB();

        JFrame frame = new JFrame("Online Voting System");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(homePanel(), "home");
        mainPanel.add(registerPanel(), "register");
        mainPanel.add(loginPanel(), "login");
        mainPanel.add(votePanel(), "vote");
        mainPanel.add(resultPanel(), "result");

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    // 🔹 DB Connection
    static void connectDB() {
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/voting_system",
                    "root",
                    "Sa123" // change password
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DB Connection Error!");
        }
    }

    // 🔹 Styled Fields
    static JTextField styledField() {
        JTextField field = new JTextField();
        field.setFont(fieldFont);
        field.setMaximumSize(new Dimension(300, 35));
        return field;
    }

    static JPasswordField styledPass() {
        JPasswordField field = new JPasswordField();
        field.setFont(fieldFont);
        field.setMaximumSize(new Dimension(300, 35));
        return field;
    }

    // 🔹 HOME PANEL
    static JPanel homePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(15, 32, 65));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(25, 20, 25, 20);

        JLabel title = new JLabel("ONLINE VOTING SYSTEM");
        title.setFont(titleFont);
        title.setForeground(Color.WHITE);

        JButton register = styleBtn("Register");
        JButton login = styleBtn("Login & Vote");
        JButton result = styleBtn("View Results");
        JButton exit = styleBtn("Exit");

        gbc.gridy = 0;
        panel.add(title, gbc);

        gbc.gridy++;
        panel.add(register, gbc);

        gbc.gridy++;
        panel.add(login, gbc);

        gbc.gridy++;
        panel.add(result, gbc);

        gbc.gridy++;
        panel.add(exit, gbc);

        register.addActionListener(e -> cardLayout.show(mainPanel, "register"));
        login.addActionListener(e -> cardLayout.show(mainPanel, "login"));
        result.addActionListener(e -> {
            loadResults();
            cardLayout.show(mainPanel, "result");
        });
        exit.addActionListener(e -> System.exit(0));

        return panel;
    }

    // 🔹 REGISTER PANEL
    static JPanel registerPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 240, 255));

        JLabel title = new JLabel("Register");
        title.setFont(titleFont);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField user = styledField();
        JPasswordField pass = styledPass();

        JButton submit = styleBtn("Register");
        JButton back = styleBtn("Back");

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);

        panel.add(Box.createVerticalStrut(30));
        panel.add(new JLabel("Username"));
        panel.add(user);

        panel.add(Box.createVerticalStrut(20));
        panel.add(new JLabel("Password"));
        panel.add(pass);

        panel.add(Box.createVerticalStrut(30));
        panel.add(submit);
        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        submit.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.setAlignmentX(Component.CENTER_ALIGNMENT);

        submit.addActionListener(e -> {
            try {
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO users(username,password) VALUES (?,?)");
                ps.setString(1, user.getText());
                ps.setString(2, new String(pass.getPassword()));
                ps.executeUpdate();

                JOptionPane.showMessageDialog(panel, "Registered Successfully!");
                cardLayout.show(mainPanel, "home");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error!");
            }
        });

        back.addActionListener(e -> cardLayout.show(mainPanel, "home"));

        return panel;
    }

    // 🔹 LOGIN PANEL
    static JPanel loginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(255, 235, 235));

        JLabel title = new JLabel("Login");
        title.setFont(titleFont);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField user = styledField();
        JPasswordField pass = styledPass();

        JButton login = styleBtn("Login");
        JButton back = styleBtn("Back");

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);

        panel.add(Box.createVerticalStrut(30));
        panel.add(new JLabel("Username"));
        panel.add(user);

        panel.add(Box.createVerticalStrut(20));
        panel.add(new JLabel("Password"));
        panel.add(pass);

        panel.add(Box.createVerticalStrut(30));
        panel.add(login);
        panel.add(Box.createVerticalStrut(10));
        panel.add(back);

        login.setAlignmentX(Component.CENTER_ALIGNMENT);
        back.setAlignmentX(Component.CENTER_ALIGNMENT);

        login.addActionListener(e -> {
            try {
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM users WHERE username=? AND password=?");
                ps.setString(1, user.getText());
                ps.setString(2, new String(pass.getPassword()));

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    if (rs.getBoolean("has_voted")) {
                        JOptionPane.showMessageDialog(panel, "Already voted!");
                    } else {
                        currentUser = user.getText();
                        cardLayout.show(mainPanel, "vote");
                    }
                } else {
                    JOptionPane.showMessageDialog(panel, "Invalid login!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error!");
            }
        });

        back.addActionListener(e -> cardLayout.show(mainPanel, "home"));

        return panel;
    }

    // 🔹 VOTE PANEL
    static JPanel votePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(240, 255, 240));

        JLabel title = new JLabel("Vote Now");
        title.setFont(titleFont);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JRadioButton c1 = new JRadioButton("Alice");
        JRadioButton c2 = new JRadioButton("Bob");
        JRadioButton c3 = new JRadioButton("Charlie");

        c1.setFont(labelFont);
        c2.setFont(labelFont);
        c3.setFont(labelFont);

        ButtonGroup group = new ButtonGroup();
        group.add(c1);
        group.add(c2);
        group.add(c3);

        JButton vote = styleBtn("Submit Vote");

        panel.add(Box.createVerticalStrut(40));
        panel.add(title);
        panel.add(Box.createVerticalStrut(30));
        panel.add(c1);
        panel.add(c2);
        panel.add(c3);
        panel.add(Box.createVerticalStrut(20));
        panel.add(vote);

        vote.setAlignmentX(Component.CENTER_ALIGNMENT);

        vote.addActionListener(e -> {
            try {
                String name = "";
                if (c1.isSelected()) name = "Alice";
                if (c2.isSelected()) name = "Bob";
                if (c3.isSelected()) name = "Charlie";

                if (name.equals("")) {
                    JOptionPane.showMessageDialog(panel, "Select candidate!");
                    return;
                }

                PreparedStatement ps = conn.prepareStatement(
                        "UPDATE candidates SET votes = votes+1 WHERE name=?");
                ps.setString(1, name);
                ps.executeUpdate();

                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE users SET has_voted=TRUE WHERE username=?");
                ps2.setString(1, currentUser);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(panel, "Vote Cast Successfully!");
                cardLayout.show(mainPanel, "home");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(panel, "Error!");
            }
        });

        return panel;
    }

    // 🔹 RESULT PANEL
    static JTextArea resultArea = new JTextArea();

    static JPanel resultPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        resultArea.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JButton back = styleBtn("Back");

        panel.add(new JScrollPane(resultArea), BorderLayout.CENTER);
        panel.add(back, BorderLayout.SOUTH);

        back.addActionListener(e -> cardLayout.show(mainPanel, "home"));

        return panel;
    }

    static void loadResults() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM candidates");

            String text = "RESULTS:\n\n";
            while (rs.next()) {
                text += rs.getString("name") + " → " +
                        rs.getInt("votes") + " votes\n";
            }

            resultArea.setText(text);

        } catch (Exception e) {
            resultArea.setText("Error loading results");
        }
    }

    // 🔹 Styled Button
    static JButton styleBtn(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setBackground(new Color(0, 123, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(250, 45));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 90, 200));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 123, 255));
            }
        });

        return btn;
    }
}