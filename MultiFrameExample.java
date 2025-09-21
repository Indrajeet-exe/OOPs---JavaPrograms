import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MultiFrameExample extends JFrame implements ActionListener {
    JButton formBtn, contactBtn;

    MultiFrameExample() {
        setLayout(new FlowLayout());
        formBtn = new JButton("Form");
        contactBtn = new JButton("Contact Us");

        add(formBtn);
        add(contactBtn);

        formBtn.addActionListener(this);
        contactBtn.addActionListener(this);

        setSize(200, 100);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == formBtn) {
            JFrame formFrame = new JFrame("Form");
            formFrame.setLayout(new GridLayout(2, 2));
            formFrame.add(new JLabel("Name:"));
            formFrame.add(new JTextField());
            formFrame.add(new JLabel("Email:"));
            formFrame.add(new JTextField());
            formFrame.setSize(300, 150);
            formFrame.setVisible(true);
        } else if (e.getSource() == contactBtn) {
            JFrame contactFrame = new JFrame("Contact Us");
            contactFrame.setLayout(new GridLayout(2, 1));
            contactFrame.add(new JLabel("Phone: 1234567890"));
            contactFrame.add(new JLabel("Email: support@example.com"));
            contactFrame.setSize(300, 100);
            contactFrame.setVisible(true);
        }
    }

    public static void main(String[] args) {
        new MultiFrameExample();
    }
}
