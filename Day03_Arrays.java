

import java.util.Arrays;

public class Day03_Arrays {

    // 1. Print all elements of an array
    static void printArray(int[] arr) {
        System.out.println("Array: " + Arrays.toString(arr));
    }

    // 2. Find the sum of array elements
    static int findSum(int[] arr) {
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        return sum;
    }

    // 3. Find the largest element
    static int findLargest(int[] arr) {
        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        return largest;
    }

    // 4. Find the smallest element
    static int findSmallest(int[] arr) {
        int smallest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                smallest = arr[i];
            }
        }

        return smallest;
    }

    // 5. Search for an element (Linear Search)
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // 6. Reverse an array
    static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    // 7. Find the average of array elements
    static double findAverage(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }

        return (double) findSum(arr) / arr.length;
    }

    public static void main(String[] args) {

        int[] numbers = {10, 25, 5, 40, 15};

        System.out.println("JAVA DAY 03 - ARRAYS");
        System.out.println("--------------------");

        // Print array
        printArray(numbers);

        // Sum
        System.out.println("Sum: " + findSum(numbers));

        // Largest
        System.out.println("Largest: " + findLargest(numbers));

        // Smallest
        System.out.println("Smallest: " + findSmallest(numbers));

        // Linear search
        int target = 40;
        int index = linearSearch(numbers, target);

        if (index != -1) {
            System.out.println(target + " found at index: " + index);
        } else {
            System.out.println(target + " not found");
        }

        // Average
        System.out.println("Average: " + findAverage(numbers));

        // Reverse
        reverseArray(numbers);
        System.out.println("Reversed array: " + Arrays.toString(numbers));
    }
}

