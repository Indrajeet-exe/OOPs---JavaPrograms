// code for drawing shapes in java swing and awt packages

import java.awt.*;
import javax.swing.*;

class Draw_Shapes extends JFrame
{
	public Draw_Shapes()
	{
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
	}
	public void paint(Graphics g)
	{
		super.paint(g);
	
		int[] xPoints = {50, 100, 150,200,250};
        int[] yPoints = {100, 200, 300,400,500};

		g.drawLine(100,100,200,200);
		g.setColor(Color.BLUE);
		g.fillRect(150,150,150,150);
		g.setColor(Color.GREEN);
		g.fillPolygon(xPoints,yPoints,5);
		//g.fill(ell);
		
	}
	public static void main(String[] aaa)
	{
		new Draw_Shapes();
	}
}