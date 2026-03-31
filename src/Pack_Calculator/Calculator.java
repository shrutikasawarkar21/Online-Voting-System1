package Pack_Calculator;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

    public class Calculator implements ActionListener
    {
        JFrame jFrame;
        JTextField jTextField1,jTextField2,jTextField3;
        Font font;
        JButton jButtonadd,jButtonsub,jButtonmult,jButtondiv,jButtonmod,jButtonclear,jButtonclose;

        Calculator(){
            jFrame = new JFrame();
            jFrame.setTitle(" CALCULATOR");
            jFrame.setBounds(10,10,250,350);

            jTextField1 = new JTextField();
            jTextField1.setFont(font);
            jTextField1.setBounds(10,10,50,20);
            jFrame.add(jTextField1);

            jTextField2 = new JTextField();
            jTextField2.setFont(font);
            jTextField2.setBounds(80,10,50,20);
            jFrame.add(jTextField2);

            jTextField3 = new JTextField();
            jTextField3.setFont(font);
            jTextField3.setBounds(150,10,50,20);
            jTextField3.setEditable(false);
            jFrame.add(jTextField3);

            jButtonadd = new JButton();
            jButtonadd.setLabel("+");
            jButtonadd.setBounds(10,70,50,20);
            jButtonadd.addActionListener(this);
            jFrame.add(jButtonadd);

            jButtonsub = new JButton();
            jButtonsub.setLabel("-");
            jButtonsub.setBounds(80,70,50,20);
            jButtonsub.addActionListener(this);
            jFrame.add(jButtonsub);

            jButtonmult = new JButton();
            jButtonmult.setLabel("*");
            jButtonmult.setBounds(150,70,50,20);
            jButtonmult.addActionListener(this);
            jFrame.add(jButtonmult);

            jButtondiv = new JButton();
            jButtondiv.setLabel("/");
            jButtondiv.setBounds(10,110,50,20);
            jButtondiv.addActionListener(this);
            jFrame.add(jButtondiv);

            jButtonmod = new JButton();
            jButtonmod.setLabel("%");
            jButtonmod.setBounds(80,110,50,20);
            jButtonmod.addActionListener(this);
            jFrame.add(jButtonmod);

            jButtonclear = new JButton();
            jButtonclear.setLabel("C");
            jButtonclear.setBounds(150,110,50,20);
            jButtonclear.addActionListener(this);
            jFrame.add(jButtonclear);

            jButtonclose = new JButton();
            jButtonclose.setLabel("Close");
            jButtonclose.setBounds(65,160,70,20);
            jButtonclose.addActionListener(this);
            jFrame.add(jButtonclose);



            jFrame.setLayout(null);
            jFrame.setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (e.getSource() == jButtonadd) {
                    String text1 = jTextField1.getText();
                    String text2 = jTextField2.getText();
                    int num1 = Integer.parseInt(text1);
                    int num2 = Integer.parseInt(text2);
                    int sum = num1 + num2;
                    jTextField3.setText(String.valueOf(sum));
                }
                else if(e.getSource()==jButtonsub){
                    String text1 = jTextField1.getText();
                    String text2 = jTextField2.getText();
                    int num1 = Integer.parseInt(text1);
                    int num2 = Integer.parseInt(text2);
                    int sub = num1 - num2;
                    jTextField3.setText(String.valueOf(sub));
                }
                else if(e.getSource()==jButtonmult){
                    String text1 = jTextField1.getText();
                    String text2 = jTextField2.getText();
                    int num1 = Integer.parseInt(text1);
                    int num2 = Integer.parseInt(text2);
                    int mult = num1 * num2;
                    jTextField3.setText(String.valueOf(mult));
                }
                else if(e.getSource()==jButtondiv){
                    String text1 = jTextField1.getText();
                    String text2 = jTextField2.getText();
                    int num1 = Integer.parseInt(text1);
                    int num2 = Integer.parseInt(text2);
                    int div = num1 / num2;
                    jTextField3.setText(String.valueOf(div));
                }
                else if(e.getSource()==jButtonmod){
                    String text1 = jTextField1.getText();
                    String text2 = jTextField2.getText();
                    int num1 = Integer.parseInt(text1);
                    int num2 = Integer.parseInt(text2);
                    int mod = num1 % num2;
                    jTextField3.setText(String.valueOf(mod));
                }
                else if(e.getSource()==jButtonclear){
                    jTextField1.setText("");
                    jTextField2.setText("");
                    jTextField3.setText("");
                }
                else if(e.getSource()==jButtonclose){
                    jFrame.dispose();
                }
            }

            catch (Exception ex){
                ex.printStackTrace();
            }
        }
    }

