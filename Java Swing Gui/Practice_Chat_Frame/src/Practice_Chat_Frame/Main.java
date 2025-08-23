package Practice_Chat_Frame;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Main {

	public static void main(String[] args) {
		JFrame frame=new JFrame("Chat Frame");
		frame.setBounds(600,600,600,600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.getContentPane().setBackground(new Color(226, 198, 130));
		
		JMenuBar menu=new JMenuBar();
		JMenu file=new JMenu("File");
		JMenu help=new JMenu("Contact Us");
		file.setForeground(Color.WHITE);
		help.setForeground(Color.WHITE);
		menu.add(file);
		menu.add(help);
		menu.setBackground(Color.DARK_GRAY);
		JMenuItem open=new JMenuItem("OPEN AS");
		file.add(open);
		frame.setJMenuBar(menu);

		JPanel panel=new JPanel();
		JLabel label=new JLabel("Enter Password:");
		panel.add(label);
		JTextField TF=new JTextField(10);
		panel.add(TF);
		JButton submit=new JButton("Submit");
		panel.add(submit);
		JButton reset=new JButton("RESET");
		panel.add(reset);
		
		submit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String pass =TF.getText();
				System.out.println("user enter this value : " + pass);
				if(pass.equals("1234"))
				{
					 JOptionPane.showMessageDialog(frame, "Password Match", "Sucess!", JOptionPane.PLAIN_MESSAGE);}
			else{
				 JOptionPane.showMessageDialog(frame, "Password Not Matched", "Input Error", JOptionPane.ERROR_MESSAGE);}
			}
		});
		
		frame.getContentPane().add(BorderLayout.SOUTH,panel);
		frame.setVisible(true);
	}

}