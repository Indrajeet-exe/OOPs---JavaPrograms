import java.awt.*;
class GridLayout_Manager
{
	Frame f;
	Label l1,l2;
	TextField t1,t2;
	Button b1,b2;
	public GridLayout_Manager()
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
		
		f.setLayout(new GridLayout(4,3));
		
		f.add(l1);
		f.add(t1);
		f.add(l2);
		f.add(t2);
		f.add(b1);
		f.add(b2);
	
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		GridLayout_Manager fm=new GridLayout_Manager();
	}
}