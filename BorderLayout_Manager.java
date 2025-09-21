import java.awt.*;
class BorderLayout_Manager
{
	Frame f;
	Label l1,l2;
	TextField t1,t2;
	Button b1,b2;
	public BorderLayout_Manager()
	{
		f=new Frame("Flow Layout Form");
		l1=new Label("Login");
		l2=new Label("Password");
		t1=new TextField(20);
		t2=new TextField(20);
		b1=new Button("Click Me");
		b2=new Button("Reset");
		
		f.setSize(600,500);
		f.setBackground(Color.red);
		
		f.setLayout(new BorderLayout());
		
		f.add(l1,BorderLayout.NORTH);
		f.add(t1,BorderLayout.SOUTH);
		f.add(l2,BorderLayout.EAST);
		f.add(t2,BorderLayout.WEST);
		f.add(b1,BorderLayout.CENTER);
		f.add(b2);
	
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		BorderLayout_Manager fm=new BorderLayout_Manager();
	}
}