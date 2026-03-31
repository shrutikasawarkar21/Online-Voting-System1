//package pack_gui1;
//
//package_gui1;
//
//import javax.swing.*;
//import java.awt.*;
//import java.awt.event.*;
//
//public class ColorChanger implements ActionListener
//{
//    JFrame jFrame;
//    JLabel jLabeltitle;
//    JButton jButtonred, jButtonblue, jButtongreen, jButtonpink;
//    Font font;
//
//    public ColorChanger()
//    {
//        font = new Font("Consolas", Font.BOLD, 18);
//
//        jFrame = new JFrame();
//        jFrame.setBounds(100, 100, 400, 250);
//        jFrame.setLayout(null);
//        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        jLabeltitle = new JLabel("Welcome to Binary Brains");
//        jLabeltitle.setBounds(70, 20, 300, 30);
//        jLabeltitle.setFont(font);
//        jFrame.add(jLabeltitle);
//
//        jButtonred = new JButton("Red");
//        jButtonred.setBounds(30, 80, 80, 30);
//        jButtonred.setFont(font);
//        jButtonred.addActionListener(this);
//        jFrame.add(jButtonred);
//
//        jButtonblue = new JButton("Blue");
//        jButtonblue.setBounds(120, 80, 80, 30);
//        jButtonblue.setFont(font);
//        jButtonblue.addActionListener(this);
//        jFrame.add(jButtonblue);
//
//        jButtongreen = new JButton("Green");
//        jButtongreen.setBounds(210, 80, 90, 30);
//        jButtongreen.setFont(font);
//        jButtongreen.addActionListener(this);
//        jFrame.add(jButtongreen);
//
//        jButtonpink = new JButton("Pink");
//        jButtonpink.setBounds(310, 80, 80, 30);
//        jButtonpink.setFont(font);
//        jButtonpink.addActionListener(this);
//        jFrame.add(jButtonpink);
//
//        jFrame.setVisible(true);
//    }
//
//    @Override
//    public void actionPerformed(ActionEvent e)
//    {
//        if (e.getSource() == jButtonred)
//        {
//            jFrame.getContentPane().setBackground(Color.RED);
//        }
//        else if (e.getSource() == jButtonblue)
//        {
//            jFrame.getContentPane().setBackground(Color.BLUE);
//        }
//        else if (e.getSource() == jButtongreen)
//        {
//            jFrame.getContentPane().setBackground(Color.GREEN);
//        }
//        else if (e.getSource() == jButtonpink)
//        {
//            jFrame.getContentPane().setBackground(Color.PINK);
//        }
//    }
//
//    public static void main(String[] args)
//    {
//        new ColorChanger();
//    }
//}
