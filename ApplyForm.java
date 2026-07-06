import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ApplyForm extends JFrame {
    private JTextField nameField, passportField;
    private JComboBox<String> visaTypeComboBox;
    private JButton submitButton;

    public ApplyForm() {
        setTitle("Visa Application Form");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2));

        JLabel nameLabel = new JLabel("Applicant Name:");
        nameField = new JTextField(20);

        JLabel passportLabel = new JLabel("Passport Number:");
        passportField = new JTextField(20);

        JLabel visaTypeLabel = new JLabel("Visa Type:");
        String[] visaTypes = {"Tourist Visa", "Business Visa", "Student Visa", "Work Visa","Medical visa","Research visa","Missionary visa"};
        visaTypeComboBox = new JComboBox<>(visaTypes);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String passport = passportField.getText();
                String visaType = (String) visaTypeComboBox.getSelectedItem();
                // Add logic to save the data to your database or process it here.
                JOptionPane.showMessageDialog(null, "Application submitted: " + name + " - " + passport + " - " + visaType);
            }
        });

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(passportLabel);
        panel.add(passportField);
        panel.add(visaTypeLabel);
        panel.add(visaTypeComboBox);
        panel.add(submitButton);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ApplyForm form = new ApplyForm();
            form.setVisible(true);
        });
    }
}
