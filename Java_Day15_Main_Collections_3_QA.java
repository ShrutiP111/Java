/*
 * JAVA DAY 15: COLLECTIONS FRAMEWORK
 * Topics: ArrayList, HashSet, HashMap
 *
 * Save as: Java_Day15_Collections_Main.java
 */

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;

public class Java_Day15_Collections_Main {

    public static void main(String[] args) {
        System.out.println("Q1. ArrayList - Display names");
        question1();

        System.out.println("\nQ2. HashSet - Remove duplicates");
        question2();

        System.out.println("\nQ3. HashMap - Store student marks");
        question3();
    }

    // Q1. Create an ArrayList, add five names, and display them.
    // Answer:
    public static void question1() {
        ArrayList<String> names = new ArrayList<>();

        names.add("Amit");
        names.add("Sneha");
        names.add("Rahul");
        names.add("Priya");
        names.add("Neha");

        for (String name : names) {
            System.out.println(name);
        }
    }

    // Q2. Remove duplicate numbers from an ArrayList using HashSet.
    // Answer:
    public static void question2() {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);

        System.out.println("Original list: " + numbers);
        System.out.println("Unique numbers: " + uniqueNumbers);
    }

    // Q3. Store student names and marks using HashMap and display them.
    // Answer:
    public static void question3() {
        HashMap<String, Integer> students = new HashMap<>();

        students.put("Amit", 85);
        students.put("Sneha", 92);
        students.put("Rahul", 78);
        students.put("Priya", 88);

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println("Student: " + entry.getKey()
                    + ", Marks: " + entry.getValue());
        }
    }
}

/*
 * IMPORTANT NOTES:
 * 1. ArrayList maintains insertion order and allows duplicates.
 * 2. HashSet stores unique elements; it does not guarantee insertion order.
 * 3. HashMap stores key-value pairs; keys are unique.
 * 4. Common methods: add(), get(), remove(), contains(), size(), put().
 * 5. HashSet and HashMap display order may vary.
 */
