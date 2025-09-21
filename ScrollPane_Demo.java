//ScrollPane Demo 

import java.awt.*;
import javax.swing.*;

class ScrollPane_Demo
{
	JFrame f;
	JTextArea jt;
	JScrollPane sp;

	public ScrollPane_Demo()
	{
		f=new JFrame("Scroll Pane Frame");

		jt=new JTextArea(10,30);
		sp=new JScrollPane(jt);
		
		jt.setFont(new Font("Arial Black",Font.BOLD,20));
		f.getContentPane().setLayout(new FlowLayout());

		f.getContentPane().add(sp);
		
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setVisible(true);

	}
	public static void main(String[] aaa)
	{
		ScrollPane_Demo mp=new ScrollPane_Demo();
	}
}