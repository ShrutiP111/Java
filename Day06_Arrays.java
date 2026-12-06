

import java.util.Scanner;
import java.util.Arrays;

public class Day06_Arrays {

    public static void main(String[] args) {

        // 1. ARRAY DECLARATION AND INITIALIZATION
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("---- Array Elements ----");

        // Access array elements using index.
        System.out.println("First element: " + numbers[0]);
        System.out.println("Third element: " + numbers[2]);

        // Print all elements using a for loop.
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // 2. ENHANCED FOR LOOP
        System.out.println("\n---- Enhanced For Loop ----");

        for (int value : numbers) {
            System.out.print(value + " ");
        }
        System.out.println();

        // 3. FIND THE SUM AND AVERAGE
        int sum = 0;

        for (int value : numbers) {
            sum += value;
        }

        double average = (double) sum / numbers.length;

        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);

        // 4. FIND THE LARGEST AND SMALLEST ELEMENT
        int largest = numbers[0];
        int smallest = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }

            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("\nLargest element: " + largest);
        System.out.println("Smallest element: " + smallest);

        // 5. SEARCH FOR AN ELEMENT
        int searchValue = 30;
        boolean found = false;

        for (int value : numbers) {
            if (value == searchValue) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("\n" + searchValue + " found in array.");
        } else {
            System.out.println("\n" + searchValue + " not found.");
        }

        // 6. REVERSE AN ARRAY
        int[] values = {1, 2, 3, 4, 5};

        System.out.println("\n---- Reversed Array ----");

        for (int i = values.length - 1; i >= 0; i--) {
            System.out.print(values[i] + " ");
        }
        System.out.println();

        // 7. SORT AN ARRAY
        int[] unsorted = {40, 10, 50, 20, 30};

        Arrays.sort(unsorted);

        System.out.println("\n---- Sorted Array ----");
        System.out.println(Arrays.toString(unsorted));

        // 8. TWO-DIMENSIONAL ARRAY
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("\n---- 2D Array ----");

        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + " ");
            }
            System.out.println();
        }

        // 9. TAKE ARRAY INPUT FROM USER
        Scanner scanner = new Scanner(System.in);

        System.out.print("\nEnter the size of the array: ");
        int size = scanner.nextInt();

        if (size > 0) {
            int[] userArray = new int[size];

            System.out.println("Enter " + size + " elements:");

            for (int i = 0; i < size; i++) {
                userArray[i] = scanner.nextInt();
            }

            System.out.println("Your array: "
                    + Arrays.toString(userArray));
        } else {
            System.out.println("Array size must be positive.");
        }

        scanner.close();
    }
}


