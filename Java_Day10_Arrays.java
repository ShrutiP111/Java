/*
 * =========================================================
 * JAVA DAY 10: ARRAYS
 * Topics: Array Declaration, Initialization, Traversal,
 *         Searching, Sum, Average, Min, Max, Reverse
 * File name: Java_Day10_Arrays.java
 * =========================================================
 */

import java.util.Arrays;

public class Java_Day10_Arrays {

    public static void main(String[] args) {

        // 1. Declare and initialize an array
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original Array: " + Arrays.toString(numbers));

        // 2. Access array elements using index
        System.out.println("First Element: " + numbers[0]);
        System.out.println("Last Element: " + numbers[numbers.length - 1]);

        // 3. Find the length of an array
        System.out.println("Array Length: " + numbers.length);

        // 4. Traverse an array using a for loop
        System.out.println("\nArray Elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        // 5. Traverse an array using an enhanced for loop
        System.out.println("\nUsing Enhanced For Loop:");
        for (int number : numbers) {
            System.out.println(number);
        }

        // 6. Calculate the sum of array elements
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        System.out.println("\nSum: " + sum);

        // 7. Calculate the average
        double average = (double) sum / numbers.length;
        System.out.println("Average: " + average);

        // 8. Find the maximum element
        int max = numbers[0];
        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }
        System.out.println("Maximum Element: " + max);

        // 9. Find the minimum element
        int min = numbers[0];
        for (int number : numbers) {
            if (number < min) {
                min = number;
            }
        }
        System.out.println("Minimum Element: " + min);

        // 10. Search for an element (Linear Search)
        int searchValue = 30;
        int foundIndex = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchValue) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println(searchValue + " found at index " + foundIndex);
        } else {
            System.out.println(searchValue + " not found");
        }

        // 11. Reverse an array
        int[] reversed = new int[numbers.length];

        for (int i = 0; i < numbers.length; i++) {
            reversed[i] = numbers[numbers.length - 1 - i];
        }

        System.out.println("Reversed Array: " + Arrays.toString(reversed));

        // 12. Sort an array
        int[] unsorted = {50, 10, 40, 20, 30};
        Arrays.sort(unsorted);
        System.out.println("Sorted Array: " + Arrays.toString(unsorted));

        // 13. Copy an array
        int[] copied = Arrays.copyOf(numbers, numbers.length);
        System.out.println("Copied Array: " + Arrays.toString(copied));

        // 14. Compare two arrays
        int[] anotherArray = {10, 20, 30, 40, 50};
        System.out.println("Arrays are equal: "
                + Arrays.equals(numbers, anotherArray));
    }
}

/*
 * =========================================================
 * PRACTICE QUESTIONS
 * =========================================================
 *
 * Q1. Create an integer array of 5 elements and print all
 *     elements using a for loop.
 *
 * Q2. Find the sum of all elements in an array.
 *
 * Q3. Find the average of array elements.
 *
 * Q4. Find the largest element in an array.
 *
 * Q5. Find the smallest element in an array.
 *
 * Q6. Search for a given number using linear search.
 *
 * Q7. Reverse an array without using another array.
 *
 * Q8. Count how many even and odd numbers are present.
 *
 * Q9. Sort an array in ascending order using Arrays.sort().
 *
 * Q10. Find the second-largest element in an array.
 *
 * =========================================================
 * END OF JAVA DAY 10
 * =========================================================
 */
