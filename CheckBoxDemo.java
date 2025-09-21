// Creating CheckBox using swing package 
import java.awt.*;
import javax.swing.*;

class CheckBoxDemo
{
	JFrame f;
	JCheckBox c1,c2;
	
	public CheckBoxDemo()
	{
		f=new JFrame("Flow Layout Form");
		c1=new JCheckBox("BCA");	
		c2=new JCheckBox("MCA");
		
		f.getContentPane().setLayout(new FlowLayout());
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		
		f.add(c1);
		f.add(c2);
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		CheckBoxDemo fm=new CheckBoxDemo();
	}
}