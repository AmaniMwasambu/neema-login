package com.neema;

import java.util.Scanner;

public class Neema {

    public static void main(String[] args) {

        attemptLogin();
    }

    public static void attemptLogin() {

        Scanner scanner = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "12345";

        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        while (MAX_ATTEMPTS>0){
            System.out.println("Enter Your Username");
            String username = scanner.nextLine();

            System.out.println("Enter Your Password");
            String password = scanner.nextLine();

            if (username.equals(correctUsername) && password.equals(correctPassword)){
                System.out.println("Login successful, Welcome!");
                break;

            }

            else{
                attempts++;

                int remainingAttempts = MAX_ATTEMPTS-attempts;

                if (remainingAttempts>0){
                    System.out.println("Invalid credentials, attempts remaining " + remainingAttempts);
                }else {
                    System.out.println("Account locked, too many failed attempts, contact your admin");
                    break;
                }

            }
        }

    }
}

