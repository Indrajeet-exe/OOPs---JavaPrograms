import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame implements ActionListener {
    JTextField nameField, emailField;
    JButton submit;

    RegistrationForm() {
        setTitle("Registration Form");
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
        try {
            FileWriter fw = new FileWriter("registration.txt", true);
            fw.write("Name: " + nameField.getText() + ", Email: " + emailField.getText() + "\n");
            fw.close();
            JOptionPane.showMessageDialog(this, "Registered Successfully!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error writing file.");
        }
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}
