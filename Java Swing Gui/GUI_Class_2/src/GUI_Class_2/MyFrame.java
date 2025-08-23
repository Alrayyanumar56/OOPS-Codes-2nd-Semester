package GUI_Class_2;

import javax.swing.*;
import java.awt.*;

public class MyFrame extends JFrame {

    public MyFrame() {

        super("Login Form");
        setSize(420, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

    
        ImageIcon image = new ImageIcon("images.png"); 
        setIconImage(image.getImage());

        
        setLayout(null);

        
        JLabel label = new JLabel("LOGIN FORM", image, JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.BOTTOM);  
        label.setHorizontalTextPosition(JLabel.CENTER); 
        label.setBounds(100, 20, 220, 220); 
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 20));

        add(label);

        
        
        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 170, 80, 25);
        userLabel.setForeground(Color.WHITE);
        add(userLabel);
        
        JTextField nameField = new JTextField();
        nameField.setBounds(140, 170, 200, 25);
        add(nameField);
        
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 210, 80, 25);
        passLabel.setForeground(Color.WHITE);
        add(passLabel);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(140, 260, 100, 30);
        add(loginButton);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(140, 210, 200, 25);
        add(passField);
        
        getContentPane().setBackground(new Color(123, 50, 250));
        
        loginButton.addActionListener(e -> {
            String username = nameField.getText().trim();
            String password = new String(passField.getPassword());

            if (username.equals("AlrayyanUmar56") && password.equals("Sagagame56")) {
                JOptionPane.showMessageDialog(this, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else if (!username.equals("AlrayyanUmar56") && !password.equals("Sagagame56")) {
                JOptionPane.showMessageDialog(this, "Both username and password are incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
            } else if (!username.equals("AlrayyanUmar56")) {
                JOptionPane.showMessageDialog(this, "Username is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Password is incorrect!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        setVisible(true);
    }
}
