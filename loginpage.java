import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class loginpage {
    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;

    public loginpage() {
        frame = new JFrame("Visa Processing System Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        usernameField = new JTextField();
        passwordField = new JPasswordField();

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
                // You can add authentication logic here, like checking credentials with a database.
                // For simplicity, we'll just display a message.
                if (authenticate(username, new String(password))) {
                    JOptionPane.showMessageDialog(frame, "Login successful!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Login failed. Please check your credentials.");
                }
                // Clear the password field after the login attempt.
                passwordField.setText("");
            }
        });

        frame.add(inputPanel, BorderLayout.CENTER);
        frame.add(loginButton, BorderLayout.SOUTH);
        frame.setVisible(true);
    }

    private boolean authenticate(String username, String password) {
        // In a real system, you should validate credentials against a database.
        // For this example, we'll use simple hardcoded values.
        String validUsername = "admin";
        String validPassword = "123@";

        return username.equals(validUsername) && password.equals(validPassword);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new loginpage();
        });
    }
}
