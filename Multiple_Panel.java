// Multiple Panels on Single Frame


import java.awt.*;
import javax.swing.*;

class Multiple_Panel
{
	JFrame f;
	JPanel p1,p2,p3,p4,p5;
	JLabel l1,l2,l3,l4,l5;
	JTextField t1;
	JPasswordField t2;
	JButton b1,b2,b3;
	
	public Multiple_Panel()
	{
		f=new JFrame("Frame contains panels");

		p1=new JPanel();
		p2=new JPanel();
		p3=new JPanel();
		p4=new JPanel();
		p5=new JPanel();
		
		l1=new JLabel("Login");
		l2=new JLabel("Password");
		l3=new JLabel("Gender");
		l4=new JLabel("City");
		l5=new JLabel("on the dialog box");

		t1=new JTextField(20);
		t2=new JPasswordField(20);

		b1=new JButton("Click Me");
		b2=new JButton("Reset");
		b3=new JButton("Close The Form");
		

		f.getContentPane().setLayout(new GridLayout(2,2));

		p1.setBackground(Color.red);
		p2.setBackground(Color.yellow);
		p3.setBackground(Color.green);
		p4.setBackground(Color.cyan);
		p5.setBackground(Color.pink);
		
		p1.setLayout(null);
		p2.setLayout(null);
		p3.setLayout(null);
		p4.setLayout(null);

		l1.setFont(new Font("Arial",Font.BOLD,20));
		l1.setSize(100,20);
		l1.setLocation(100, 100);
		p1.add(l1);

		t1.setFont(new Font("Times New Roman",Font.ITALIC,20));
		t1.setSize(300,30);
		t1.setLocation(200, 100);
		p1.add(t1);

		b1.setFont(new Font("Arial",Font.BOLD,20));
		b1.setSize(100,20);
		b1.setLocation(100, 250);
		p1.add(b1);

		l2.setFont(new Font("Arial",Font.BOLD,20));
		l2.setSize(100,20);
		l2.setLocation(100, 150);
		p2.add(l2);

		t2.setSize(300,30);
		t2.setLocation(200, 150);
		p2.add(t2);
		
		b2.setFont(new Font("Arial",Font.BOLD,20));
		b2.setSize(100 ,20);
		b2.setLocation(290, 250);
		p2.add(b2);
		
				
		b3.setFont(new Font("Arial",Font.BOLD,20));
		b3.setSize(250,20);
		b3.setLocation(450, 250);
		p3.add(b3);
				
		f.add(p1);
		f.add(p2);
		f.add(p3);
		f.add(p4);

		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setVisible(true);


	}
	public static void main(String[] aaa)
	{
		Multiple_Panel mp=new Multiple_Panel();
	}
}