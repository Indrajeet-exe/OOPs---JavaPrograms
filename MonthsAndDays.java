import java.awt.*;
import javax.swing.*;

class MonthsAndDays{
	
	JFrame f;
	JList l;
	JComboBox cb;
	
	public MonthsAndDays(){
		
		f = new JFrame("Months And Days Name");
	
		String str1[] = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
		String str2[] = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
	
	
		l = new JList(str1);
		cb = new JComboBox(str2);
	
		f.getContentPane().setLayout(new FlowLayout());
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	
		f.add(l);
		f.add(cb);
		f.setVisible(true);
	}
	
	public static void main(String[] args){
		MonthsAndDays mad = new MonthsAndDays(); 
	
	}
}