package GUI;
import java.awt.Color;

import javax.swing.*;

public class Online {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Nigga");
        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
          
        ImageIcon image=new ImageIcon("logo.png");
        frame.setIconImage(image.getImage());
        
        frame.getContentPane().setBackground(new Color(123,50,250));
        }
}
