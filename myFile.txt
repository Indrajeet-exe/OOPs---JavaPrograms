mport java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.print.*;
class Menu_Demo2 implements ActionListener, ItemListener {
	JDialog d;
	JFrame f,f1;
	JButton b;
	f=new JFrame("frame");
	f1=new JFrame("New frame");
	b= new JButton("Click");
	System.out.println("welcome");
	d = new JDialog(f, "dialog Box appearing");
  	d.add(l5);
        d.setSize(600, 600);
	d.setVisible(true);
	d.add(b);
			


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
		catch(Exception e){
			System.out.println(e);
		}
	}
	f.setVisible(false);
	d.setVisible(true);
}