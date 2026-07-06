import java.util.Scanner;

public class cmdVisa{
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Visa Processing System");

        // Login
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (authenticate(username, password)) {
            System.out.println("Login successful. Welcome, " + username + "!");
            // Visa Form
            System.out.println("Visa Application Form");
            System.out.print("Enter applicant name: ");
            String name = scanner.nextLine();
            System.out.print("Enter passport number: ");
            String passport = scanner.nextLine();
            System.out.println("Select visa type:");
            String[] visaTypes = {"Tourist Visa", "Business Visa", "Student Visa", "Work Visa", "Medical visa", "Research visa", "Missionary visa"};
            for (int i = 0; i < visaTypes.length; i++) {
                System.out.println((i + 1) + ". " + visaTypes[i]);
            }
            System.out.print("Enter the number corresponding to the selected visa type: ");
            int visaTypeIndex = scanner.nextInt();
            String visaType = visaTypes[visaTypeIndex - 1];

            // Application submitted
            System.out.println("Application submitted: " + name + " - " + passport + " - " + visaType);
            System.out.println("Your visa application status will be displayed here.");
        } else {
            System.out.println("Login failed. Please check your credentials.");
        }
    }

    private static boolean authenticate(String username, String password) {
        // In a real system, you should validate credentials against a database.
        // For this example, we'll use simple hardcoded values.
        String validUsername = "admin";
        String validPassword = "123@";

        return username.equals(validUsername) && password.equals(validPassword);
    }
}
