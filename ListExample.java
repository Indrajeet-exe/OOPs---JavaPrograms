// JList Example
import java.awt.*;
import javax.swing.*;

class ListExample
{
	JFrame f;
	JList jl1;
	JLabel l1;
	
	public ListExample()
	{
		f=new JFrame("List Contents  Form");
		String str[]={"one","two","three","four","five","six"};
		jl1=new JList(str);	
		l1=new JLabel("List Contents");	
		
		f.getContentPane().setLayout(null);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		l1.setFont(new Font("Arial",Font.BOLD,20));
		
		l1.setSize(200,20);
		
		l1.setLocation(100, 100);
		
		f.add(l1);
		

		jl1.setFont(new Font("Arial",Font.BOLD,20));
		
		jl1.setSize(400,200);
		
		jl1.setLocation(350, 100);
	
		jl1.setSelectedIndex(2);		
		f.add(jl1);
			
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		ListExample fm=new ListExample();
	}
}