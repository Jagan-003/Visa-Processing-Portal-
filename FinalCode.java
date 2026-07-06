import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.AttributeSet;
import javax.swing.text.PlainDocument;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;
import java.util.Arrays;

public class FinalCode extends JFrame {

    private JPanel cardPanel;
    private CardLayout cardLayout;
    private LoginPanel loginPanel;
    private VisaFormPanel visaFormPanel;
    private VisaStatusPanel visaStatusPanel;

    public FinalCode() {
        setTitle("Visa Processing System");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        loginPanel = new LoginPanel(this);
        visaFormPanel = new VisaFormPanel(this);
        visaStatusPanel = new VisaStatusPanel();

        cardPanel.add(loginPanel, "login");
        cardPanel.add(visaFormPanel, "visaForm");
        cardPanel.add(visaStatusPanel, "visaStatus");

        add(cardPanel);
    }

    public void showVisaForm() {
        cardLayout.show(cardPanel, "visaForm");
    }

    public void showVisaStatus() {
        cardLayout.show(cardPanel, "visaStatus");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");  // Add this line to load the MySQL JDBC driver

                // Establish a MySQL database connection
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdk", "root", "Kamali123@");

                // Create tables if they do not exist
                createTablesIfNotExist(connection);

                FinalCode finalCode = new FinalCode();
                finalCode.setVisible(true);
            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Failed to connect to the database. Error: " + e.getMessage());
            }
        });
    }

    private static void createTablesIfNotExist(Connection connection) throws SQLException {
        String createTableQuery = "CREATE TABLE IF NOT EXISTS visa_form (" +
                "applicant_name VARCHAR(50)," +
                "passport_number BIGINT," +
                "date_of_birth DATE," +
                "pincode INT," +
                "state VARCHAR(50)," +
                "country VARCHAR(50)," +
                "visa_type VARCHAR(50)," +
                "gender VARCHAR(10)" +
                ");";

        try (PreparedStatement preparedStatement = connection.prepareStatement(createTableQuery)) {
            preparedStatement.executeUpdate();
        }
    }
}




class LoginPanel extends JPanel {
    private FinalCode parent;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginPanel(FinalCode parent) {
        this.parent = parent;

        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        usernameField = new JTextField(10);
        passwordField = new JPasswordField(10);
        inputPanel.add(usernameLabel);
        inputPanel.add(usernameField);
        inputPanel.add(passwordLabel);
        inputPanel.add(passwordField);

        JButton loginButton = new JButton("Login");
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                char[] password = passwordField.getPassword();
                if (authenticate(username, new String(password))) {
                    parent.showVisaForm();
                } else {
                    JOptionPane.showMessageDialog(parent, "Login failed. Please check your credentials.");
                }
                Arrays.fill(password, ' '); // Clear password securely
            }
        });

        add(inputPanel, BorderLayout.CENTER);
        add(loginButton, BorderLayout.SOUTH);
    }

    private boolean authenticate(String username, String password) {
        // Simulate authentication logic (replace with database validation in a real application)
        String validUsername = "admin";
        String validPassword = "123@";
        return username.equals(validUsername) && password.equals(validPassword);
    }
}

class VisaFormPanel extends JPanel {
    private FinalCode parent;
    private JTextField nameField, passportField, dobField, pincodeField, stateField, countryField;
    private JComboBox<String> visaTypeComboBox, genderComboBox;
    private JButton submitButton;
   

    public VisaFormPanel(FinalCode parent) {
        this.parent = parent;

        setLayout(new GridLayout(9, 2));

        JLabel nameLabel = new JLabel("ApplicantName:");
        nameField = new JTextField(20);

        JLabel passportLabel = new JLabel("PassportNumber:");
        passportField = new JTextField(20);

        JLabel dobLabel = new JLabel("DateofBirth:");
        dobField = new JTextField(20);

        JLabel pincodeLabel = new JLabel("Pincode:");
        pincodeField = new JTextField(20);

        JLabel stateLabel = new JLabel("State:");
        stateField = new JTextField(20);

        JLabel countryLabel = new JLabel("Country:");
        countryField = new JTextField(20);

        JLabel visaTypeLabel = new JLabel("VisaType:");
        String[] visaTypes = {"Tourist Visa", "Business Visa", "Student Visa", "Work Visa", "Medical visa", "Research visa", "Missionary visa"};
        visaTypeComboBox = new JComboBox<>(visaTypes);

        JLabel genderLabel = new JLabel("Gender:");
        String[] genders = {"Male", "Female", "Other"};
        genderComboBox = new JComboBox<>(genders);

        
        submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                insertDataIntoDatabase();
            }
        });
        add(nameLabel);
        add(nameField);
        add(passportLabel);
        add(passportField);
        add(dobLabel);
        add(dobField);
        add(pincodeLabel);
        add(pincodeField);
        add(stateLabel);
        add(stateField);
        add(countryLabel);
        add(countryField);
        add(visaTypeLabel);
        add(visaTypeComboBox);
        add(genderLabel);
        add(genderComboBox);
        add(submitButton);
    }

    private void insertDataIntoDatabase() {
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdk", "root", "Kamali123@")) {
            String insertQuery = "INSERT INTO visa_form VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1, nameField.getText());
                preparedStatement.setLong(2, Long.parseLong(passportField.getText()));
                preparedStatement.setDate(3, java.sql.Date.valueOf(dobField.getText()));
                preparedStatement.setInt(4, Integer.parseInt(pincodeField.getText()));
                preparedStatement.setString(5, stateField.getText());
                preparedStatement.setString(6, countryField.getText());
                preparedStatement.setString(7, (String) genderComboBox.getSelectedItem());
                preparedStatement.setString(8, (String) visaTypeComboBox.getSelectedItem());

                preparedStatement.executeUpdate();
            }

            StringBuilder message = new StringBuilder("Application submitted: ");
            message.append("Applicant Name: ").append(nameField.getText())
                    .append(", Passport Number: ").append(passportField.getText())
                    .append(", Date of Birth: ").append(dobField.getText())
                    .append(", Pincode: ").append(pincodeField.getText())
                    .append(", State: ").append(stateField.getText())
                    .append(", Country: ").append(countryField.getText())
                    .append(", Gender: ").append(genderComboBox.getSelectedItem())
                    .append(", Visa Type: ").append(visaTypeComboBox.getSelectedItem());

            JOptionPane.showMessageDialog(null, message.toString());
            parent.showVisaStatus();
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to insert data into the database.");
        }
    }
}
      

class RestrictedTextField extends PlainDocument {
    public int maxLength;
    private String[] allowedValues;

    public RestrictedTextField(int maxLength, String[] allowedValues) {
        this.maxLength = maxLength;
        this.allowedValues = allowedValues;
    }

    @Override
    public void insertString(int offs, String str, AttributeSet a) throws BadLocationException {
        if (str == null) {
            return;
        }

        // Combine the current text with the new string
        String currentText = getText(0, getLength());
        String newText = currentText.substring(0, offs) + str + currentText.substring(offs);

        // Check if the resulting text is within the allowed values
        if (isValid(newText)) {
            super.insertString(offs, str, a);
        }
    }

    private boolean isValid(String newText) {
        for (String allowedValue : allowedValues) {
            if (allowedValue.equalsIgnoreCase(newText)) {
                return true;
            }
        }
        return false;
    }
}

class VisaStatusPanel extends JPanel {
    public VisaStatusPanel() {
        JLabel statusLabel = new JLabel("Your visa application status will be displayed here.");
        add(statusLabel);
    }
}
