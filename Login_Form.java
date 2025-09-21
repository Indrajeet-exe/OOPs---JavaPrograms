import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class Login_Form implements ActionListener{
	JFrame lf;
	JLabel l1;
	JTextField t1;
	JButton b1;
	
	public Login_Form(){
		lf = new JFrame("Login Form");
		l1 = new JLabel("Login Id");
		t1 = new JTextField(30);
		b1 = new JButton("Click Here");
		
		b1.addActionListener(this);
		
		lf.getContentPane().setLayout(new FlowLayout());
		lf.setExtendedState(JFrame.MAXIMIZED_BOTH);
		lf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		lf.add(l1);
		lf.add(t1);
		lf.add(b1);
		lf.setVisible(true);	
	}
	public void actionPerformed(ActionEvent ae){
			if(ae.getSource()==b1){
				System.out.println("Welcome");
			}
			else{
				System.out.println("Exit");	
			}
		}
	public static void main(String[] args){
		Login_Form obj = new Login_Form();
	}
}


