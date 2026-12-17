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
