import java.awt.*;
import javax.swing.*;

class Registration_Form
{
	JFrame f;
	JLabel l1,l2,l3;
	JTextField t1,t2,t3;
	JButton b1,b2;
	JColorChooser j1;   
	JCheckBox c1;	
	JFileChooser f1;
	JProgressBar p1;
	JSpinner s1;
	public Registration_Form()
	{
		f=new JFrame("Registration Form");
		l1=new JLabel("Name");
		l2=new JLabel("Email");
		l3=new JLabel("Password");
		t1=new JTextField(20);
		t2=new JTextField(20);
		t3=new JTextField(20);	
		b1=new JButton("Submit");
		b2=new JButton("Clear");
		j1=new JColorChooser();  
		c1= new JCheckBox();
		f1 = new JFileChooser();
		p1 = new JProgressBar();
		s1 = new JSpinner();
		
		f.getContentPane().setLayout(new FlowLayout());


		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.getContentPane().setBackground(Color.white);
					
		f.add(l1);
		f.add(t1);
		f.add(l2);
		f.add(t2);
		f.add(l3);
		f.add(t3);
		f.add(b1);
		f.add(b2);
		f.add(j1);
		f.add(c1);
		f.add(f1);
		f.add(p1);
		f.add(s1);
		
		
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		Registration_Form rf=new Registration_Form();
	}
}