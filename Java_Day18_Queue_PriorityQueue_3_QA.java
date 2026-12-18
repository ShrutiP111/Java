// Java Day 18: Queue and PriorityQueue
// 3 Practice Questions with Answers

import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class Java_Day18_Queue_PriorityQueue_3_QA {
    public static void main(String[] args) {

        // Question 1: Create a Queue, add elements, and display the front element.
        System.out.println("Question 1: Basic Queue Operations");
        Queue<String> tasks = new LinkedList<>();
        tasks.offer("Study Java");
        tasks.offer("Practice SQL");
        tasks.offer("Complete Assignment");

        System.out.println("Queue: " + tasks);
        System.out.println("Front element: " + tasks.peek());

        // Output:
        // Queue: [Study Java, Practice SQL, Complete Assignment]
        // Front element: Study Java


        // Question 2: Remove and display elements from a Queue in FIFO order.
        System.out.println("\nQuestion 2: Remove Queue Elements");
        Queue<Integer> numbers = new LinkedList<>();
        numbers.offer(10);
        numbers.offer(20);
        numbers.offer(30);

        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }

        // Output:
        // 10
        // 20
        // 30


        // Question 3: Use PriorityQueue to display numbers in ascending order.
        System.out.println("\nQuestion 3: PriorityQueue");
        PriorityQueue<Integer> priorities = new PriorityQueue<>();
        priorities.offer(40);
        priorities.offer(10);
        priorities.offer(30);
        priorities.offer(20);

        while (!priorities.isEmpty()) {
            System.out.println(priorities.poll());
        }

        // Output:
        // 10
        // 20
        // 30
        // 40
    }
}

/*
Quick Notes:
1. Queue follows FIFO: First In, First Out.
2. offer() inserts an element into the queue.
3. peek() returns the front element without removing it.
4. poll() returns and removes the front element.
5. isEmpty() checks whether the queue has no elements.
6. PriorityQueue processes elements according to priority.
   By default, numbers are removed in ascending order.
*/
