package org.tnsif.cap.c2tc.scannerclass_bufferreader;

import java.util.Scanner;

public class ScannerDemo2 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        // Name
        System.out.println("Enter your name:");
        String name = scan.nextLine();

        // Age
        System.out.println("Enter your age:");
        int age = scan.nextInt();

        // Height
        System.out.println("Enter your height:");
        double height = scan.nextDouble();

        // Consume leftover newline
        scan.nextLine();

        // Student (yes/no)
        System.out.println("Are you a student? (yes/no):");
        String input = scan.nextLine();

        boolean isStudent = input.equalsIgnoreCase("yes");

        // Output
        System.out.println("\n--- Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Student: " + isStudent);

        scan.close();
    }
}