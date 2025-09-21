import java.awt.*;
class FlowLayout_Manager
{
	Frame f;
	Label l1;
	TextField t1;
	Button b1;
	public FlowLayout_Manager()
	{
		f=new Frame("Flow Layout Form");
		l1=new Label("Login");
		t1=new TextField(20);
		b1=new Button("Click Me");
		
		f.setSize(600,500);
		f.setBackground(Color.red);
		
		f.setLayout(new FlowLayout());
		
		f.add(l1);
		f.add(t1);
		f.add(b1);
	
		f.setVisible(true);
	}
	public static void main(String[] aa)
	{
		FlowLayout_Manager fm=new FlowLayout_Manager();
	}
}