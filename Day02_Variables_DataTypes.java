// ========================================================
// JAVA DAILY PRACTICE - DAY 02
// Topic: Variables, Data Types, and User Input
// ========================================================

import java.util.Scanner;

public class Day02_Variables_DataTypes {

    public static void main(String[] args) {

        // 1. VARIABLES
        // A variable stores a value in memory.
        String name = "Shruti";
        int age = 23;
        double percentage = 85.5;
        char grade = 'A';
        boolean isLearningJava = true;

        System.out.println("---- Student Details ----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
        System.out.println("Grade: " + grade);
        System.out.println("Learning Java: " + isLearningJava);

        // 2. BASIC DATA TYPES
        byte smallNumber = 100;
        short year = 2026;
        int salary = 30000;
        long mobileNumber = 9876543210L;
        float temperature = 36.5f;
        double price = 199.99;
        char section = 'B';
        boolean isAvailable = true;

        System.out.println("\n---- Java Data Types ----");
        System.out.println("byte: " + smallNumber);
        System.out.println("short: " + year);
        System.out.println("int: " + salary);
        System.out.println("long: " + mobileNumber);
        System.out.println("float: " + temperature);
        System.out.println("double: " + price);
        System.out.println("char: " + section);
        System.out.println("boolean: " + isAvailable);

        // 3. TYPE CASTING
        // Widening: smaller type to larger type (automatic).
        int number = 25;
        double convertedNumber = number;

        // Narrowing: larger type to smaller type (manual).
        double decimalNumber = 45.78;
        int wholeNumber = (int) decimalNumber;

        System.out.println("\n---- Type Casting ----");
        System.out.println("Widening result: " + convertedNumber);
        System.out.println("Narrowing result: " + wholeNumber);

        // 4. USER INPUT
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n---- User Input ----");
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();

        System.out.print("Enter your age: ");
        int userAge = scanner.nextInt();

        System.out.print("Enter your marks: ");
        double marks = scanner.nextDouble();

        System.out.println("\n---- Entered Information ----");
        System.out.println("Name: " + userName);
        System.out.println("Age: " + userAge);
        System.out.println("Marks: " + marks);

        scanner.close();
    }
}

