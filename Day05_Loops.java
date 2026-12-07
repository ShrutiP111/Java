

import java.util.Scanner;

public class Day05_Loops {

    public static void main(String[] args) {

        // 1. FOR LOOP
        // Use a for loop when the number of repetitions is known.
        System.out.println("---- FOR LOOP: Print 1 to 5 ----");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // 2. WHILE LOOP
        // Checks the condition before executing the loop body.
        System.out.println("\n---- WHILE LOOP: Print 1 to 5 ----");

        int count = 1;

        while (count <= 5) {
            System.out.println(count);
            count++;
        }

        // 3. DO-WHILE LOOP
        // Executes the loop body at least once before checking the condition.
        System.out.println("\n---- DO-WHILE LOOP: Print 1 to 5 ----");

        int number = 1;

        do {
            System.out.println(number);
            number++;
        } while (number <= 5);

        // 4. SUM OF FIRST 10 NATURAL NUMBERS
        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            sum += i;
        }

        System.out.println("\nSum of first 10 natural numbers: " + sum);

        // 5. MULTIPLICATION TABLE
        int tableNumber = 5;

        System.out.println("\n---- Table of " + tableNumber + " ----");

        for (int i = 1; i <= 10; i++) {
            System.out.println(tableNumber + " x " + i + " = "
                    + (tableNumber * i));
        }

        // 6. FACTORIAL OF A NUMBER
        int factorialNumber = 5;
        long factorial = 1;

        for (int i = 1; i <= factorialNumber; i++) {
            factorial *= i;
        }

        System.out.println("\nFactorial of " + factorialNumber
                + " = " + factorial);

        // 7. REVERSE A NUMBER
        int originalNumber = 1234;
        int temp = originalNumber;
        int reverse = 0;

        while (temp != 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp /= 10;
        }

        System.out.println("\nReverse of " + originalNumber
                + " = " + reverse);

        // 8. NESTED FOR LOOP: STAR PATTERN
        System.out.println("\n---- STAR PATTERN ----");

        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 9. USER INPUT: PRINT NUMBERS FROM 1 TO N
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter a positive number: ");
        int n = scanner.nextInt();

        if (n > 0) {
            System.out.println("Numbers from 1 to " + n + ":");

            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
            System.out.println();
        } else {
            System.out.println("Please enter a positive number.");
        }

        scanner.close();
    }
}





