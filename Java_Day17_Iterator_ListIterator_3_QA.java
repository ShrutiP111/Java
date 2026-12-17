// Java Day 17: Iterator and ListIterator
// 3 Practice Questions with Answers
// Save as Java_Day17_Iterator_ListIterator_3_QA.java
// Run with: javac Java_Day17_Iterator_ListIterator_3_QA.java
//            java Java_Day17_Iterator_ListIterator_3_QA

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Java_Day17_Iterator_ListIterator_3_QA {

    public static void main(String[] args) {

        // Question 1:
        // Use an Iterator to display all elements of an ArrayList.
        System.out.println("Question 1: Display elements using Iterator");
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");

        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Output:
        // Apple
        // Banana
        // Mango


        // Question 2:
        // Remove all even numbers from an ArrayList using Iterator.
        System.out.println("\nQuestion 2: Remove even numbers using Iterator");
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(15);
        numbers.add(20);
        numbers.add(25);
        numbers.add(30);

        Iterator<Integer> numberIterator = numbers.iterator();
        while (numberIterator.hasNext()) {
            int number = numberIterator.next();
            if (number % 2 == 0) {
                numberIterator.remove();
            }
        }

        System.out.println(numbers);

        // Output:
        // [15, 25]


        // Question 3:
        // Use ListIterator to move forward and backward through a list.
        System.out.println("\nQuestion 3: Traverse using ListIterator");
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("SQL");

        ListIterator<String> listIterator = languages.listIterator();

        System.out.println("Forward traversal:");
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }

        System.out.println("Backward traversal:");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // Output:
        // Forward traversal:
        // Java
        // Python
        // SQL
        // Backward traversal:
        // SQL
        // Python
        // Java
    }
}

/*
Quick Notes:
1. Iterator is used to traverse a collection in the forward direction.
2. hasNext() checks whether another element is available.
3. next() returns the next element.
4. Iterator.remove() safely removes the current element during iteration.
5. ListIterator works with lists and supports forward and backward traversal.
6. ListIterator also supports add(), set(), and remove().
*/
