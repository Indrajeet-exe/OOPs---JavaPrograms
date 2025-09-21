import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class InputThread extends Thread {
    String name, email;

    InputThread(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void run() {
        System.out.println("Name: " + name + ", Email: " + email);
    }
}

public class ThreadExample extends JFrame implements ActionListener {
    JTextField nameField, emailField;
    JButton submit;

    ThreadExample() {
        setLayout(new GridLayout(3, 2));
        
        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        submit = new JButton("Submit");
        add(submit);
        submit.addActionListener(this);

        setSize(300, 150);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        InputThread t1 = new InputThread(nameField.getText(), emailField.getText());
        Thread t2 = new Thread(() -> System.out.println("Thread 2 Running"));
        Thread t3 = new Thread(() -> System.out.println("Thread 3 Running"));

        t1.start();
        t2.start();
        t3.start();
    }

    public static void main(String[] args) {
        new ThreadExample();
    }
}
