import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;

public class Java_Day15_Collections {

    public static void main(String[] args) {
        System.out.println("----- Q1: ArrayList -----");
        question1();

        System.out.println("\n----- Q2: HashSet -----");
        question2();

        System.out.println("\n----- Q3: HashMap -----");
        question3();
    }

    /*
     * Q1. Write a Java program to create an ArrayList of names,
     * add five names, and display all names.
     *
     * Answer:
     */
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

    /*
     * Q2. Write a Java program to remove duplicate numbers
     * from an ArrayList using HashSet.
     *
     * Answer:
     */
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
        System.out.println("Without duplicates: " + uniqueNumbers);
    }

    /*
     * Q3. Write a Java program to store student names and marks
     * using HashMap, then display each student's name and marks.
     *
     * Answer:
     */
    public static void question3() {
        HashMap<String, Integer> students = new HashMap<>();

        students.put("Amit", 85);
        students.put("Sneha", 92);
        students.put("Rahul", 78);
        students.put("Priya", 88);

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(
                "Student: " + entry.getKey()
                + ", Marks: " + entry.getValue()
            );
        }
    }
}

