import java.awt.*;
import javax.swing.*;

class JFrame_Demo
{
	JFrame f;
	JLabel l1,l2;
	JTextField t1,t2;
	JButton b1,b2;
	public JFrame_Demo()
	{
		f=new JFrame("Flow Layout Form");
		l1=new JLabel("Login");
		l2=new JLabel("Password");
		t1=new JTextField(20);
		t2=new JTextField(20);
		b1=new JButton("Click Me");
		b2=new JButton("Reset");
		
		f.getContentPane().setLayout(new FlowLayout());


		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.getContentPane().setBackground(Color.red);
					
		f.add(l1);
		f.add(t1);
		f.add(l2);
		f.add(t2);
		f.add(b1);
		f.add(b2);
	
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		JFrame_Demo fm=new JFrame_Demo();
	}
}