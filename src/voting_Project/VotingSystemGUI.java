package voting_Project;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class VotingSystemGUI {

    static Connection conn;
    static CardLayout cardLayout;
    static JPanel mainPanel;
    static String currentUser = "";

    static Color bgColor = new Color(30, 50, 90);
    static Color btnColor = new Color(100, 149, 237);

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

    static void connectDB() {
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/voting_system",
                    "root",
                    "Sa123"
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DB Connection Failed!");
        }
    }

    static JButton styleBtn(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(btnColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(220, 50));
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        return btn;
    }

    // HOME PANEL
    static JPanel homePanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 10, 20, 10);

        JLabel title = new JLabel("ONLINE VOTING SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 38));

        JButton register = styleBtn("Register");
        JButton login = styleBtn("Login & Vote");
        JButton result = styleBtn("View Results");
        JButton delete = styleBtn("Delete All Data");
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
        panel.add(delete, gbc);

        gbc.gridy++;
        panel.add(exit, gbc);

        register.addActionListener(e -> cardLayout.show(mainPanel, "register"));
        login.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        result.addActionListener(e -> {
            loadResults();
            cardLayout.show(mainPanel, "result");
        });

        // DELETE BUTTON LOGIC
        delete.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(panel,
                    "Are you sure you want to delete ALL data?",
                    "Warning",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    Statement st = conn.createStatement();

                    st.executeUpdate("DELETE FROM users");
                    st.executeUpdate("UPDATE candidates SET votes = 0");

                    JOptionPane.showMessageDialog(panel, "All data deleted!");

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(panel, "Error deleting data!");
                }
            }
        });

        exit.addActionListener(e -> System.exit(0));

        return panel;
    }

    static Dimension fieldSize = new Dimension(400, 45);
    static Font fieldFont = new Font("Segoe UI", Font.PLAIN, 20);

    // REGISTER PANEL
    static JPanel registerPanel() {

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(bgColor);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(850, 600));
        card.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel title = new JLabel("Register");
        title.setFont(new Font("Segoe UI", Font.BOLD, 42));

        JTextField user = new JTextField(30);
        JPasswordField pass = new JPasswordField(30);
        JTextField aadhar = new JTextField(30);
        JTextField voter = new JTextField(30);

        user.setPreferredSize(fieldSize);
        pass.setPreferredSize(fieldSize);
        aadhar.setPreferredSize(fieldSize);
        voter.setPreferredSize(fieldSize);

        user.setFont(fieldFont);
        pass.setFont(fieldFont);
        aadhar.setFont(fieldFont);
        voter.setFont(fieldFont);

        JLabel l1 = new JLabel("Username:");
        JLabel l2 = new JLabel("Password:");
        JLabel l3 = new JLabel("Aadhar:");
        JLabel l4 = new JLabel("Voter ID:");

        l1.setFont(fieldFont);
        l2.setFont(fieldFont);
        l3.setFont(fieldFont);
        l4.setFont(fieldFont);

        JButton submit = styleBtn("Register");
        JButton back = styleBtn("Back");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridy++; gbc.gridx = 0; card.add(l1, gbc);
        gbc.gridx = 1; card.add(user, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(l2, gbc);
        gbc.gridx = 1; card.add(pass, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(l3, gbc);
        gbc.gridx = 1; card.add(aadhar, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(l4, gbc);
        gbc.gridx = 1; card.add(voter, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(submit, gbc);
        gbc.gridx = 1; card.add(back, gbc);

        outer.add(card);

        submit.addActionListener(e -> {
            try {
                PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO users(username,password,aadhar,voter_id) VALUES (?,?,?,?)");

                ps.setString(1, user.getText());
                ps.setString(2, new String(pass.getPassword()));
                ps.setString(3, aadhar.getText());
                ps.setString(4, voter.getText());

                ps.executeUpdate();

                JOptionPane.showMessageDialog(card, "Registered!");
                cardLayout.show(mainPanel, "home");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(card, "User already exists!");
            }
        });

        back.addActionListener(e -> cardLayout.show(mainPanel, "home"));

        return outer;
    }

    // LOGIN PANEL
    static JPanel loginPanel() {

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(bgColor);

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(800, 500));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel title = new JLabel("Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 38));

        JTextField user = new JTextField(30);
        JPasswordField pass = new JPasswordField(30);
        JTextField aadhar = new JTextField(30);

        user.setPreferredSize(fieldSize);
        pass.setPreferredSize(fieldSize);
        aadhar.setPreferredSize(fieldSize);

        user.setFont(fieldFont);
        pass.setFont(fieldFont);
        aadhar.setFont(fieldFont);

        JLabel l1 = new JLabel("Username:");
        JLabel l2 = new JLabel("Password:");
        JLabel l3 = new JLabel("Aadhar:");

        l1.setFont(fieldFont);
        l2.setFont(fieldFont);
        l3.setFont(fieldFont);

        JButton login = styleBtn("Login");
        JButton back = styleBtn("Back");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        card.add(title, gbc);

        gbc.gridwidth = 1;

        gbc.gridy++; gbc.gridx = 0; card.add(l1, gbc);
        gbc.gridx = 1; card.add(user, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(l2, gbc);
        gbc.gridx = 1; card.add(pass, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(l3, gbc);
        gbc.gridx = 1; card.add(aadhar, gbc);

        gbc.gridy++; gbc.gridx = 0; card.add(login, gbc);
        gbc.gridx = 1; card.add(back, gbc);

        outer.add(card);

        login.addActionListener(e -> {
            try {
                PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM users WHERE username=? AND password=? AND aadhar=?");

                ps.setString(1, user.getText());
                ps.setString(2, new String(pass.getPassword()));
                ps.setString(3, aadhar.getText());

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    if (rs.getBoolean("has_voted")) {
                        JOptionPane.showMessageDialog(card, "Already Voted!");
                    } else {
                        currentUser = user.getText();
                        cardLayout.show(mainPanel, "vote");
                    }
                } else {
                    JOptionPane.showMessageDialog(card, "Invalid Details!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(card, "Error!");
            }
        });

        back.addActionListener(e -> cardLayout.show(mainPanel, "home"));

        return outer;
    }

    // VOTE PANEL
    static JPanel votePanel() {

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(bgColor);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(600, 450));

        JLabel title = new JLabel("Vote");
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JRadioButton c1 = new JRadioButton("Alice");
        JRadioButton c2 = new JRadioButton("Bob");
        JRadioButton c3 = new JRadioButton("Charlie");
        JRadioButton c4 = new JRadioButton("None");

        ButtonGroup group = new ButtonGroup();
        group.add(c1); group.add(c2); group.add(c3); group.add(c4);

        JButton vote = styleBtn("Submit");

        card.add(Box.createVerticalStrut(20));
        card.add(title);
        card.add(c1);
        card.add(c2);
        card.add(c3);
        card.add(c4);
        card.add(Box.createVerticalStrut(20));
        card.add(vote);

        outer.add(card);

        vote.addActionListener(e -> {
            try {
                String name = "";

                if (c1.isSelected()) name = "Alice";
                else if (c2.isSelected()) name = "Bob";
                else if (c3.isSelected()) name = "Charlie";
                else if (c4.isSelected()) name = "None";

                PreparedStatement ps = conn.prepareStatement(
                        "UPDATE candidates SET votes=votes+1 WHERE name=?");
                ps.setString(1, name);
                ps.executeUpdate();

                PreparedStatement ps2 = conn.prepareStatement(
                        "UPDATE users SET has_voted=TRUE WHERE username=?");
                ps2.setString(1, currentUser);
                ps2.executeUpdate();

                JOptionPane.showMessageDialog(card, "Vote Submitted!");
                cardLayout.show(mainPanel, "home");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(card, "Error!");
            }
        });

        return outer;
    }

    static JTextArea area = new JTextArea();

    static JPanel resultPanel() {

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(bgColor);

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(700, 450));

        JButton back = styleBtn("Back");

        area.setFont(new Font("Segoe UI", Font.BOLD, 20));

        card.add(new JScrollPane(area), BorderLayout.CENTER);
        card.add(back, BorderLayout.SOUTH);

        outer.add(card);

        back.addActionListener(e -> cardLayout.show(mainPanel, "home"));

        return outer;
    }

    static void loadResults() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM candidates");

            String txt = "RESULTS:\n\n";
            while (rs.next()) {
                txt += rs.getString("name") + " → " + rs.getInt("votes") + "\n";
            }
            area.setText(txt);

        } catch (Exception e) {
            area.setText("Error loading results");
        }
    }
}