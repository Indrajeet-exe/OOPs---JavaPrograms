import java.awt.*;
class frame_demo{
	public static void main(String[] args){
		Frame f = new Frame("MyForm");
		Label l1 = new Label("LoginID");
		Label l2 = new Label("Password");
		TextField t1 = new TextField(20);
		TextField t2 = new TextField(20);
		Button b1 = new Button("Ok");
		Button b2 = new Button("Reset");
		f.setLayout(new FlowLayout());
		f.add(l1);
		f.add(t1);
		f.add(l2);
		f.add(t2);
		f.add(b1);
		f.add(b2);
		f.setSize(500,500);
		f.setVisible(true);
		f.setBackground(Color.red);
	}
}