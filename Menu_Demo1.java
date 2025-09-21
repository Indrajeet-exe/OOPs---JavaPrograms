import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.print.*;
class Menu_Demo implements ActionListener, ItemListener 
{
	
	
	JFrame f;
	JLabel l1,l2,l3,l4,l5;
	JTextField t1;
	JPasswordField t2;
	JButton b1,b2,b3;

	JComboBox jb1;
	JToggleButton tb;

	JRadioButton male;
    	JRadioButton female;

                  ButtonGroup btg;

	JDialog d;

	JMenuBar mb;
	JMenu m1,m2,m3;
	JMenuItem mi1,mi2,mi3,mi4;

	
	public Menu_Demo()
	{
		f=new JFrame("Registration Form");

		l1=new JLabel("Login");
		l2=new JLabel("Password");
		l3=new JLabel("Gender");
		l4=new JLabel("City");
		l5=new JLabel("on the dialog box");

		t1=new JTextField(20);
		t2=new JPasswordField(20);

		b1=new JButton("Click Me");
		b2=new JButton("Reset");
		b3=new JButton("Close The Form");

		male=new JRadioButton("Male");
		female=new JRadioButton("Female");

		btg=new ButtonGroup();
		tb=new JToggleButton("Its Toggle Button");

		String s1[] = { "Mathura", "Mumbai", "Noida", "Agra", "New Delhi" };
		jb1=new JComboBox(s1);	
		
		f.getContentPane().setLayout(null);


		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.getContentPane().setBackground(Color.cyan);
		

		l1.setFont(new Font("Arial",Font.BOLD,20));
		l1.setSize(100,20);
		l1.setLocation(100, 100);
		f.add(l1);
		
		t1.setFont(new Font("Times New Roman",Font.ITALIC,20));
		t1.setSize(300,30);
		t1.setLocation(200, 100);
		f.add(t1);
		
		l2.setFont(new Font("Arial",Font.BOLD,20));
		l2.setSize(100,20);
		l2.setLocation(100, 150);
		f.add(l2);

		t2.setSize(300,30);
		t2.setLocation(200, 150);
		f.add(t2);

		l3.setFont(new Font("Arial",Font.BOLD,20));
		l3.setSize(100, 20);
                                     l3.setLocation(100, 200);
	                  f.add(l3);

	                	male.setFont(new Font("Arial",Font.BOLD,20));
		male.setSelected(true);
                                    	male.setSize(80, 20);
                                    	male.setLocation(200, 200);
                                    	f.add(male);
		
		female.setFont(new Font("Arial",Font.BOLD,20));
	                	female.setSelected(false);
                                  	female.setSize(100, 20);
        	              	female.setLocation(300 ,200);
        		f.add(female);
		
		btg.add(male);		
		btg.add(female);
		

		b1.setFont(new Font("Arial",Font.BOLD,20));
		b1.setSize(100,20);
		b1.setLocation(100, 250);
		f.add(b1);
		
		b2.setFont(new Font("Arial",Font.BOLD,20));
		b2.setSize(100 ,20);
		b2.setLocation(290, 250);
		f.add(b2);
		
		tb.setFont(new Font("Arial",Font.BOLD,20));
		tb.setSize(250,20);
		tb.setLocation(450, 250);
		f.add(tb);
		

		b1.addActionListener(this);
		b2.addActionListener(this);
		b3.addActionListener(this);
			
	
		l4.setFont(new Font("Arial",Font.BOLD,20));
		l4.setSize(100,20);
		l4.setLocation(100, 300);
		f.add(l4);
		


		jb1.setFont(new Font("Arial",Font.BOLD,20));
		jb1.setSize(150,50);
		jb1.setLocation(200, 300);
		f.add(jb1);

		
		mb=new JMenuBar();
		m1=new JMenu("File");
		m2=new JMenu("Edit");
		m3=new JMenu("Format");

		mi1=new JMenuItem("New");
		mi2=new JMenuItem("Open");
		mi3=new JMenuItem("Print");
		mi4=new JMenuItem("Close");

		mb.add(m1);
		mb.add(m2);
		mb.add(m3);
		
		m1.add(mi1);
		m1.add(mi2);
		m1.add(mi3);
		m1.add(mi4);
		
		mi4.addActionListener(this);
		mi3.addActionListener(this);
		tb.addItemListener(this);

		f.setJMenuBar(mb);
	
		f.setVisible(true);
	}
	 public void itemStateChanged(ItemEvent itemEvent)
                 {
                                           int state = itemEvent.getStateChange();
	                         if (state == ItemEvent.SELECTED) 
		       {
                    		System.out.println("Selected");
                		       }
                		       else 
                                        {

	                    // else print deselected in console
                              	      System.out.println("Deselected");
                		     }
            }  
        



	public void actionPerformed(ActionEvent e)
	{
		try
		{
		if(e.getSource()==b1)
		{
			System.out.println("welcome");
			d = new JDialog(f, "dialog Box appearing");
  			d.add(l5);
           			d.setSize(600, 600);
			d.setVisible(true);
		}
		else
		if(e.getSource()==b2)
		{
			t1.setText("");
			t2.setText("");
			
		}
		if(e.getSource()==b3)
		{
			System.exit(0);
		}
		if(e.getSource()==mi4)
		{
			System.exit(0);
		}

		if(e.getSource()==mi3)
		{
		PrinterJob pj=PrinterJob.getPrinterJob();
		pj.setPrintable(t1.getPrintable(null,null));
		
		if(pj.printDialog())
		{
			try
			{
				pj.print();
			}catch(Exception ee){System.out.println(ee);}
		}
		}

		}catch(Exception ee){System.out.println(ee);}
	}
	public static void main(String[] aa)
	{
		Menu_Demo fm=new Menu_Demo();
	}
}