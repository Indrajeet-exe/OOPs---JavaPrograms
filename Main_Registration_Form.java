import java.awt.*;
import javax.swing.*;

class Main_Registration_Form{
	JFrame f;
	JLabel l1,l2,l3,l4,l5,l6;
	JTextField t1,t2;
	JPasswordField p1;
	JRadioButton r1,r2;
	JButton b1,b2;
	JComboBox c1;
	ButtonGroup btg;
	JList jl1;
	
	public Main_Registration_Form(){
		f = new JFrame("Main Registration Form");
		l1 = new JLabel("Name");
		l2 = new JLabel("Mobile");
		l3 = new JLabel("Password");
		l4 = new JLabel("Gender");
		l5 = new JLabel("Qualification");
		l6 = new JLabel("City");
		t1 = new JTextField(20);
		t2 = new JTextField(20);
		p1 = new JPasswordField(20);
		r1 = new JRadioButton("male");
		r2 = new JRadioButton("Female");
		btg = new ButtonGroup();
		String s1[] = { "Mathura", "Mumbai", "Noida", "Agra", "New Delhi" };
		c1 = new JComboBox(s1);
		String s2[] = {"10th","12th","BCA","MCA"};
		jl1 = new JList(s2);
	
		f.getContentPane().setLayout(new FlowLayout());
	
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.getContentPane().setBackground(Color.green);
	
		f.add(l1);
		f.add(t1);
		f.add(l2);
		f.add(t2);
		f.add(l3);
		f.add(p1);
		f.add(l4);
		f.add(r1);
		btg.add(r1);
		f.add(r2);
		btg.add(r2);
		//f.add();
		f.add(l5);
		f.add(jl1);
		f.add(l6);
		f.add(c1);
		f.add(b1);
		f.add(b2);
	
		f.setVisible(true);
	}
	public static void main(String[] args){
		Main_Registration_Form mrf = new Main_Registration_Form();
	}
}