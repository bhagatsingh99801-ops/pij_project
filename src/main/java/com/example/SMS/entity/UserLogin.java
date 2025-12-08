package com.example.SMS.entity;



import java.io.IOException;

public class UserLogin {
    private static final String USERNAME = "user";
    private static final String PASSWORD = "12345";

    public static boolean login() throws IOException {
        System.out.println("=== Login ===");

        // Read username
        System.out.print("Username: ");
        String username = new java.util.Scanner(System.in).nextLine().trim();

        // Read password with asterisks
        System.out.print("Password: ");
        String password = readPasswordWithAsterisks();

        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            System.out.println("\n✅ Login successful!");
            return true;
        } else {
            System.out.println("\n❌ Invalid credentials.");
            return false;
        }
    }

    // Helper to read password with '*' masking
    private static String readPasswordWithAsterisks() throws IOException {
        StringBuilder password = new StringBuilder();
        while (true) {
            int ch = System.in.read();
            if (ch == '\n' || ch == '\r') {
                break;
            } else if (ch == '\b' || ch == 127) {
                if (password.length() > 0) {
                    password.deleteCharAt(password.length() - 1);
                    System.out.print("\b \b"); // erase last '*'
                }
            } else {
                password.append((char) ch);
                System.out.print("*"); // show asterisk
            }
        }
        return password.toString();
    }
}
