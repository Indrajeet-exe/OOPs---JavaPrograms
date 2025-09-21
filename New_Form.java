import java.awt.*;
import javax.swing.*;

class New_Form
{
	JFrame f;
	JLabel l1,l2,l3;
	JTextField t1,t2;
	JButton b1,b2;
	JComboBox jb1;
	JRadioButton male;
    JRadioButton female;
    ButtonGroup btg;
	
	public New_Form()
	{
		f=new JFrame("Flow Layout Form");
		l1=new JLabel("Login");
		l2=new JLabel("Password");
		l3=new JLabel("Gender");
		t1=new JTextField(20);
		t2=new JTextField(20);
		b1=new JButton("Click Me");
		b2=new JButton("Reset");
		male=new JRadioButton("Male");
		female=new JRadioButton("Female");
		btg=new ButtonGroup();
		String s1[] = { "Mathura", "Mumbai", "Noida", "Agra", "New Delhi" };
		jb1=new JComboBox(s1);	
		
		f.getContentPane().setLayout(null);


		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.getContentPane().setBackground(Color.red);
		

		l1.setFont(new Font("Arial",Font.BOLD,20));
		l1.setSize(100,20);
		l1.setLocation(100, 100);
		f.add(l1);
		
		t1.setSize(300,20);
		t1.setLocation(200, 100);
		f.add(t1);
		
		l2.setFont(new Font("Arial",Font.BOLD,20));
		l2.setSize(100,20);
		l2.setLocation(100, 150);
		f.add(l2);

		t2.setSize(300,20);
		t2.setLocation(200, 150);
		f.add(t2);

		l3.setFont(new Font("Arial",Font.BOLD,20));
		l3.setSize(100, 20);
		l3.setLocation(100, 200);
		f.add(l3);

	    male.setFont(new Font("Arial",Font.BOLD,20));
		male.setSelected(true);
        male.setSize(80, 20);
        male.setLocation(200, 200);
        f.add(male);
		
		female.setFont(new Font("Arial",Font.BOLD,20));
	    female.setSelected(false);
        female.setSize(100, 20);
        female.setLocation(300 ,200);
        f.add(female);
		
		btg.add(male);		
		btg.add(female);
		

		b1.setFont(new Font("Arial",Font.BOLD,20));
		b1.setSize(100,20);
		b1.setLocation(100, 250);
		f.add(b1);
		
		b2.setFont(new Font("Arial",Font.BOLD,20));
		b2.setSize(100,20);
		b2.setLocation(290, 250);
		f.add(b2);
				
	
		jb1.setFont(new Font("Arial",Font.BOLD,20));
		jb1.setSize(150,50);
		jb1.setLocation(200, 300);
		f.add(jb1);
	
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		New_Form fm=new New_Form();
	}
}