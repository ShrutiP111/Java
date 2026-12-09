// Java Practice - Day 9
// Topic: Arrays and Basic Problem Solving

import java.util.Arrays;

public class JavaDay9 {

    // 1. Find the largest element in an array
    static int findLargest(int[] arr) {
        int largest = arr[0];
        for (int num : arr) {
            if (num > largest) {
                largest = num;
            }
        }
        return largest;
    }

    // 2. Find the smallest element in an array
    static int findSmallest(int[] arr) {
        int smallest = arr[0];
        for (int num : arr) {
            if (num < smallest) {
                smallest = num;
            }
        }
        return smallest;
    }

    // 3. Calculate the sum of array elements
    static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    // 4. Count even and odd numbers
    static void countEvenOdd(int[] arr) {
        int even = 0;
        int odd = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        System.out.println("Even numbers: " + even);
        System.out.println("Odd numbers: " + odd);
    }

    // 5. Reverse an array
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

    // 6. Search for an element in an array
    static int searchElement(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    // 7. Find the second largest distinct element
    static int secondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num > second && num != largest) {
                second = num;
            }
        }

        return second == Integer.MIN_VALUE ? -1 : second;
    }

    // 8. Copy one array into another
    static int[] copyArray(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    // 9. Check whether an array is sorted in ascending order
    static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    // 10. Remove duplicates from a sorted array (print unique values)
    static void printUnique(int[] arr) {
        if (arr.length == 0) {
            return;
        }

        System.out.print("Unique elements: " + arr[0] + " ");
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {12, 5, 8, 20, 5, 14};

        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Largest: " + findLargest(numbers));
        System.out.println("Smallest: " + findSmallest(numbers));
        System.out.println("Sum: " + sumArray(numbers));

        countEvenOdd(numbers);

        int[] reversed = copyArray(numbers);
        reverseArray(reversed);
        System.out.println("Reversed array: " + Arrays.toString(reversed));

        int target = 20;
        System.out.println("Index of " + target + ": " + searchElement(numbers, target));
        System.out.println("Second largest: " + secondLargest(numbers));
        System.out.println("Is sorted: " + isSorted(numbers));

        int[] sortedNumbers = {1, 2, 2, 3, 4, 4, 5};
        printUnique(sortedNumbers);
    }
}
