// Program: Email Verification
// Class: CIT-215 (Java)
// Teacher: Professor Hoffman
// Author: Matthew Simone
// Due Date: 02/20/2025


import java.util.Scanner;

public class EmailVerification {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your email address: ");
        String email = scan.nextLine();
        boolean isValid = true;
        String errors = "";
        String defaultEmail = "default@student.stcc.edu";

        if (email.contains("#") || email.contains("$") || email.contains("%") || email.contains("&")) {
            errors += "Cannot have # $ % &\n";
            isValid = false;
        }

        if (!email.endsWith("@student.stcc.edu")) {
            errors += "Must end in: @student.stcc.edu\n";
            isValid = false;
        }

        if (email.length() > 0 && !Character.isLetter(email.charAt(0))) {
            errors += "Must start with A through Z or a through z.\n";
            isValid = false;
        }

        if (email.isBlank()) {
            errors += "Email is empty.\n";
            isValid = false;
        }

        if (email.indexOf("@") != email.lastIndexOf("@")) {
            errors += "Can only have one @\n";
            isValid = false;
        }

        if (email.length() > 30) {
            errors += "Email must be less than or equal to 30 characters.\n";
            isValid = false;
        }
        if (isValid) {
            if (email.equalsIgnoreCase(defaultEmail)) {
                System.out.println("This is a default user email.");
            } else {
                System.out.println("Email is valid!");
            }

            String username = email.substring(0, email.indexOf("@"));
            System.out.println("Username: " + username);

            int letterCount = countLetters(username);
        } else {
            System.out.println("Email is invalid:\n" + errors);
        }

        scan.close();
    }

    public static int countLetters(String username) {
        int count = 0;
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (Character.isLetter(c)) {
                count++;
            }
        }
        return count;
    }
}
