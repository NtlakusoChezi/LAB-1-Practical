import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Lab1Prac extends JFrame {
    private JTextField nameField, surnameField, ageField;
    
    public Lab1Prac() {
        setTitle("Information Form");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());
        
        add(new JLabel("Name:"));
        nameField = new JTextField(15);
        add(nameField);
        
        add(new JLabel("Surname:"));
        surnameField = new JTextField(15);
        add(surnameField);
        
        add(new JLabel("Age:"));
        ageField = new JTextField(15);
        add(ageField);
        
        JButton submitButton = new JButton("Submit");
        add(submitButton);
        
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String surname = surnameField.getText();
                String age = ageField.getText();
                
                JOptionPane.showMessageDialog(null, 
                    "Name: " + name + "\nSurname: " + surname + "\nAge: " + age,
                    "Information",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
    
    public static void main(String[] args) {
        new Lab1Prac().setVisible(true);
    }
}
