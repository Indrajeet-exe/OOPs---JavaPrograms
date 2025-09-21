import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


class Menu_Demo2 implements ActionListener {
	JDialog d;
	JFrame f,f1;
	
	JLabel l1;
	JButton b;

	
public Menu_Demo2(){
	f=new JFrame("frame");
	f1=new JFrame("New frame");
	b= new JButton("Click");
	l1=new JLabel("Welcome in new frame....");
	d = new JDialog(f, "dialog Box appearing");
  	d.add(b);
    d.setSize(600, 600);
	d.setVisible(true);
	f.setVisible(true);
	b.addActionListener(this);
	f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	f.setExtendedState(JFrame.MAXIMIZED_BOTH);
	f.getContentPane().setBackground(Color.cyan);
	f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	f1.setExtendedState(JFrame.MAXIMIZED_BOTH);
	f1.getContentPane().setBackground(Color.green);
	f1.add(l1);
	}
			


public void actionPerformed(ActionEvent e)
	{
		try
		{
		if(e.getSource()==b)
		{
			System.out.println("welcome");
			
				f1.setVisible(true);
			}
		}
		catch(Exception ee){
			System.out.println(ee);
		}
	}
	
	
	public static void main(String[] ar){

		Menu_Demo2 me=new Menu_Demo2();
	}
}