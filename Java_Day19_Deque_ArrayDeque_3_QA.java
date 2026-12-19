import java.util.ArrayDeque;
import java.util.Deque;

public class Java_Day19_Deque_ArrayDeque_3_QA {

    public static void main(String[] args) {

        // Question 1:
        // Insert elements at both ends of a Deque and display the Deque.
        System.out.println("Question 1: Insert at Both Ends");

        Deque<String> animals = new ArrayDeque<>();
        animals.addFirst("Dog");
        animals.addLast("Cat");
        animals.addFirst("Tiger");

        System.out.println(animals);

        // Output:
        // [Tiger, Dog, Cat]


        // Question 2:
        // Remove elements from the front and rear of a Deque.
        System.out.println("\nQuestion 2: Remove from Both Ends");

        Deque<Integer> numbers = new ArrayDeque<>();
        numbers.addLast(10);
        numbers.addLast(20);
        numbers.addLast(30);
        numbers.addLast(40);

        int first = numbers.removeFirst();
        int last = numbers.removeLast();

        System.out.println("Removed from front: " + first);
        System.out.println("Removed from rear: " + last);
        System.out.println("Remaining elements: " + numbers);

        // Output:
        // Removed from front: 10
        // Removed from rear: 40
        // Remaining elements: [20, 30]


        // Question 3:
        // Use Deque as a stack to reverse a word.
        System.out.println("\nQuestion 3: Reverse a Word Using Deque");

        String word = "JAVA";
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : word.toCharArray()) {
            stack.push(ch);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        System.out.println("Original word: " + word);
        System.out.println("Reversed word: " + reversed);

        // Output:
        // Original word: JAVA
        // Reversed word: AVAJ
    }
}

