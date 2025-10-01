package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("------Please enter your name------");
        System.out.print("First name: ");

        String first = scanner.nextLine().trim();
        System.out.print("Middle name: ");

        String middle = scanner.nextLine().trim();
        System.out.print("Last name: ");

        String last = scanner.nextLine().trim();
        System.out.print("Suffix: ");
        String suffix = scanner.nextLine().trim();

        String fullName = first;

        if (middle.isEmpty()) {
            fullName = fullName + " " + last;
        }
        else {
            fullName = fullName + " " + middle + " " + last;
        }

        if (suffix.isEmpty()) {
            // do absolutely nothing
        }
        else {
            fullName = fullName + ", " + suffix;
        }

        System.out.println("Full name: " + fullName);

    }
}