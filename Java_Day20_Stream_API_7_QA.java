import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Java_Day20_Stream_API_7_QA {

    public static void main(String[] args) {

        // Q1. Print only even numbers from a list.
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenNumbers = numbers1.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Q1: " + evenNumbers);
        // Answer: [2, 4, 6]


        // Q2. Find the square of every number in a list.
        List<Integer> numbers2 = Arrays.asList(2, 3, 4, 5);
        List<Integer> squares = numbers2.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
        System.out.println("Q2: " + squares);
        // Answer: [4, 9, 16, 25]


        // Q3. Count the names that start with the letter 'A'.
        List<String> names = Arrays.asList("Amit", "Rahul", "Anita", "Priya", "Arjun");
        long count = names.stream()
                .filter(name -> name.startsWith("A"))
                .count();
        System.out.println("Q3: " + count);
        // Answer: 3


        // Q4. Sort numbers in ascending order.
        List<Integer> numbers4 = Arrays.asList(50, 10, 40, 20, 30);
        List<Integer> sortedNumbers = numbers4.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Q4: " + sortedNumbers);
        // Answer: [10, 20, 30, 40, 50]


        // Q5. Find the maximum number from a list.
        List<Integer> numbers5 = Arrays.asList(15, 75, 25, 90, 40);
        int maximum = numbers5.stream()
                .max(Integer::compareTo)
                .orElseThrow(() -> new IllegalArgumentException("List is empty"));
        System.out.println("Q5: " + maximum);
        // Answer: 90


        // Q6. Calculate the sum of all numbers in a list.
        List<Integer> numbers6 = Arrays.asList(10, 20, 30, 40);
        int sum = numbers6.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Q6: " + sum);
        // Answer: 100


        // Q7. Remove duplicate elements from a list.
        List<Integer> numbers7 = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> uniqueNumbers = numbers7.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Q7: " + uniqueNumbers);
        // Answer: [1, 2, 3, 4, 5]
    }
}
