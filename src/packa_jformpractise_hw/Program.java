package packa_jformpractise_hw;

import javax.swing.*;
import java.awt.*;

public class Program {
    JFrame jFrame;
    JLabel jLabelname;
    JTextField jTextFieldname;
    JButton jButtonFirst,jButtonNext,jButtonPrev,jButtonLast,jButtonNew,jButtonInsert,jButtonUpdate,jButtonDelete,jButtonClear,jButtonExit;
    Font font;

    public  Program(){
        font=new Font("consolas",Font.BOLD,18);
        jFrame=new JFrame();
        jFrame.setBounds(20,20,800,800);

        jLabelname= new JLabel();
        jLabelname.setText("Roll no");
        jLabelname.setBounds(20,20,100,30);
        jLabelname.setFont(font);
        jFrame.add(jLabelname);

        jTextFieldname =new JTextField();
        jTextFieldname.setBounds(120,20,220,30);
        jTextFieldname.setFont(font);
        jFrame.add(jLabelname);







    }

}
