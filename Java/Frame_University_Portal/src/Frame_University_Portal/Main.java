package Frame_University_Portal;
import javax.swing.*;
import java.awt.*;

public class Main {

	public static void main(String[] args) {
		JFrame frame=new JFrame("University Portal");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setBounds(500, 500, 500, 500);
		frame.setLocationRelativeTo(null);
		frame.getContentPane().setBackground(new Color(54, 92, 168));
        frame.setLayout(null);
		
		JLabel label=new JLabel("Student Portal");
		label.setBounds(140, 25, 300, 50);
		label.setVerticalTextPosition(JLabel.BOTTOM);
		label.setFont(new Font("Arial", Font.BOLD, 30));
		label.setForeground(Color.WHITE);
		
        JLabel CMS = new JLabel("CMS:");
        CMS.setBounds(90, 100, 100, 25); 
        CMS.setFont(new Font("Arial", Font.CENTER_BASELINE, 18));
        CMS.setForeground(Color.WHITE);
		
        JTextField FCMS=new JTextField();
        FCMS.setBounds(200, 100, 180, 20);
        
        JLabel Name=new JLabel("Name:");
        Name.setBounds(90,130,100,25);
        Name.setForeground(Color.WHITE);
        Name.setFont(new Font("Arial",Font.CENTER_BASELINE, 18));
        
        JTextField TName=new JTextField();
        TName.setBounds(200,130,180,20);
        
        
        JLabel age=new JLabel("Age:");
        age.setBounds(90,160,100,25);
        age.setForeground(Color.WHITE);
        age.setFont(new Font("Arial",Font.CENTER_BASELINE, 18));
        
        JTextField Tage=new JTextField();
        Tage.setBounds(200,160,180,20);
        
        JLabel address=new JLabel("Address");
        address.setBounds(90,190,100,25);
        address.setForeground(Color.WHITE);
        address.setFont(new Font("Arial",Font.CENTER_BASELINE,18));
        
        JTextField Taddress=new JTextField();
        Taddress.setBounds(200,190,180,20);
        
        JLabel Sem=new JLabel("Semseter:");
        Sem.setBounds(90,220,100,25);
        Sem.setForeground(Color.WHITE);
        Sem.setFont(new Font("Arial",Font.CENTER_BASELINE,18));
        
        JTextField TSem=new JTextField();
        TSem.setBounds(200,220,180,20);
        
        JButton But=new JButton("Submit");
        But.setBounds(140,270,140,30);
        
        
        
        
		frame.add(label);
		frame.add(CMS);
		frame.add(FCMS);
		frame.add(Name);
		frame.add(TName);
		frame.add(age);
		frame.add(Tage);
		frame.add(address);
		frame.add(Taddress);
		frame.add(Sem);
		frame.add(TSem);
		frame.add(But);
		
		frame.setVisible(true);

		}
}
