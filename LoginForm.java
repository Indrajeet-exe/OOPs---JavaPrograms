import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm extends JFrame implements ActionListener {
    JTextField nameField;
    JButton login;

    LoginForm() {
        setTitle("Login Form");
        setLayout(new GridLayout(2, 2));
        
        add(new JLabel("Enter Name:"));
        nameField = new JTextField();
        add(nameField);

        login = new JButton("Login");
        add(login);
        login.addActionListener(this);

        setSize(300, 100);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        String name = nameField.getText();
        try {
            BufferedReader br = new BufferedReader(new FileReader("registration.txt"));
            String line;
            boolean found = false;
            while ((line = br.readLine()) != null) {
                if (line.contains(name)) {
                    JOptionPane.showMessageDialog(this, "Details: " + line);
                    found = true;
                    break;
                }
            }
            br.close();
            if (!found) {
                JOptionPane.showMessageDialog(this, "User not found.");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file.");
        }
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}
