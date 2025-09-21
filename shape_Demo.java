import java.awt.*;
import javax.swing.*;

class shape_Demo extends JFrame{
	public shape_Demo(){
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setVisible(true);
		//setLayout(new FlowLayout());
	}
	public void paint(Graphics g){
		super.paint(g);
		g.drawLine(0,0,1000,1000);
		g.drawRect(300,300,300,300);
		g.setColor(Color.GREEN);
		g.fillRect(300,600,600,300);
		g.setColor(Color.RED);
		g.fillOval(100,200,300,400);
		g.fillPolygon(100,200,300);
	}
	public static void main(String[] a){
		new shape_Demo();
	}
}