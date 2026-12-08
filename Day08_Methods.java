
import java.util.Scanner;

public class Day08_Methods {

    // 1. Method without parameters and without return value
    static void greet() {
        System.out.println("Welcome to Java Methods!");
    }

    // 2. Method with parameters and without return value
    static void displaySum(int a, int b) {
        int sum = a + b;
        System.out.println("Sum = " + sum);
    }

    // 3. Method with parameters and with a return value
    static int multiply(int a, int b) {
        return a * b;
    }

    // 4. Method to check whether a number is even
    static boolean isEven(int number) {
        return number % 2 == 0;
    }

    // 5. Method to find the factorial of a number
    static long factorial(int number) {
        long result = 1;

        for (int i = 1; i <= number; i++) {
            result *= i;
        }

        return result;
    }

    // 6. Method overloading: same method name, different parameters
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    // 7. Non-static method example
    void displayMessage() {
        System.out.println("This is a non-static method.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Calling a method
        greet();

        // Calling a method with arguments
        displaySum(10, 20);

        // Using a returned value
        int product = multiply(5, 4);
        System.out.println("Multiplication = " + product);

        // Taking input from the user
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isEven(number)) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }

        if (number >= 0) {
            System.out.println("Factorial = " + factorial(number));
        } else {
            System.out.println("Factorial is not defined for negative numbers.");
        }

        // Method overloading
        System.out.println("Addition of 2 numbers = " + add(10, 20));
        System.out.println("Addition of 3 numbers = " + add(10, 20, 30));
        System.out.println("Addition of decimal numbers = " + add(2.5, 3.5));

        // Calling a non-static method using an object
        Day08_Methods obj = new Day08_Methods();
        obj.displayMessage();

        sc.close();
    }
}


