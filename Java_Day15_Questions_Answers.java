import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Java_Day15_Collections_Extra_QA {

    public static void main(String[] args) {
        System.out.println("Q1. Find the largest number in an ArrayList:");
        question1();

        System.out.println("\nQ2. Sort an ArrayList in ascending order:");
        question2();

        System.out.println("\nQ3. Count the frequency of each character:");
        question3();

        System.out.println("\nQ4. Check whether an ArrayList contains a value:");
        question4();

        System.out.println("\nQ5. Find common elements in two ArrayLists:");
        question5();
    }

    /*
     * Q1. Write a Java program to find the largest number
     * in an ArrayList.
     *
     * Answer:
     */
    public static void question1() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(25);
        numbers.add(80);
        numbers.add(15);
        numbers.add(60);
        numbers.add(95);

        int largest = numbers.get(0);

        for (int number : numbers) {
            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("Largest number: " + largest);
    }

    /*
     * Q2. Write a Java program to sort an ArrayList
     * in ascending order.
     *
     * Answer:
     */
    public static void question2() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);

        Collections.sort(numbers);

        System.out.println("Sorted list: " + numbers);
    }

    /*
     * Q3. Write a Java program to count the frequency
     * of each character in a string using HashMap.
     *
     * Answer:
     */
    public static void question3() {
        String text = "programming";
        HashMap<Character, Integer> frequency = new HashMap<>();

        for (char ch : text.toCharArray()) {
            frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }

    /*
     * Q4. Write a Java program to check whether an ArrayList
     * contains the number 30.
     *
     * Answer:
     */
    public static void question4() {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        if (numbers.contains(30)) {
            System.out.println("30 is present in the list.");
        } else {
            System.out.println("30 is not present in the list.");
        }
    }

    /*
     * Q5. Write a Java program to find common elements
     * between two ArrayLists.
     *
     * Answer:
     */
    public static void question5() {
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(30);
        list2.add(40);
        list2.add(50);
        list2.add(60);

        HashSet<Integer> common = new HashSet<>(list1);
        common.retainAll(list2);

        System.out.println("Common elements: " + common);
    }
}

