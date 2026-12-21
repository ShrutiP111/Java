// Java Day 21: Lambda Expressions and Functional Interfaces
// 7 Practice Questions with Answers
// Java 8 or later

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class Java_Day21_Lambda_Functional_Interface_7_QA {
    public static void main(String[] args) {

        // Q1. Print a message using Runnable.
        Runnable message = () -> System.out.println("Welcome to Java");
        System.out.print("Q1: ");
        message.run();
        // Answer: Welcome to Java

        // Q2. Add two numbers using BiFunction.
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("Q2: " + add.apply(10, 20));
        // Answer: 30

        // Q3. Check whether a number is even using Predicate.
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Q3: " + isEven.test(8));
        // Answer: true

        // Q4. Print each name using Consumer.
        List<String> names = Arrays.asList("Amit", "Neha", "Rahul");
        Consumer<String> printName = name -> System.out.println(name);
        System.out.println("Q4:");
        names.forEach(printName);
        // Answer:
        // Amit
        // Neha
        // Rahul

        // Q5. Find the length of a string using Function.
        Function<String, Integer> findLength = text -> text.length();
        System.out.println("Q5: " + findLength.apply("Programming"));
        // Answer: 11

        // Q6. Return a message using Supplier.
        Supplier<String> welcome = () -> "Hello, Java Learner!";
        System.out.println("Q6: " + welcome.get());
        // Answer: Hello, Java Learner!

        // Q7. Sort names alphabetically using a lambda expression.
        List<String> students = Arrays.asList("Riya", "Amit", "Karan", "Neha");
        students.sort((s1, s2) -> s1.compareTo(s2));
        System.out.println("Q7: " + students);
        // Answer: [Amit, Karan, Neha, Riya]
    }
}

/*
Quick Notes:
1. Lambda expressions provide a concise way to implement functional interfaces.
2. Runnable: task with no arguments and no return value.
3. Predicate<T>: tests a condition and returns boolean.
4. Consumer<T>: accepts a value and returns no result.
5. Function<T, R>: accepts a value and returns a result.
6. Supplier<T>: supplies a value without taking an argument.
7. BiFunction<T, U, R>: accepts two arguments and returns a result.
*/
