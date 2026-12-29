// Java Day 27: Multithreading - 7 Questions and Answers
// Topic: Creating and managing threads in Java

class NumberThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread class: " + i);
        }
    }
}

class MessageTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable interface: " + i);
        }
    }
}

public class JavaDay27Multithreading {

    public static void main(String[] args) {

        // Q1. Create a thread by extending the Thread class.
        NumberThread thread1 = new NumberThread();
        thread1.start();

        // Q2. Create a thread by implementing the Runnable interface.
        Thread thread2 = new Thread(new MessageTask());
        thread2.start();

        // Q3. Display the current thread name.
        System.out.println("Q3 - Current thread: "
                + Thread.currentThread().getName());

        // Q4. Set and get a thread name.
        Thread thread3 = new Thread(() ->
                System.out.println("Q4 - Running named thread"));
        thread3.setName("MyWorkerThread");
        System.out.println("Q4 - Thread name: " + thread3.getName());
        thread3.start();

        // Q5. Use sleep() to pause the current thread.
        Thread thread4 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Q5 - Count: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Thread was interrupted.");
                    return;
                }
            }
        });
        thread4.start();

        // Q6. Use join() to wait for a thread to finish.
        Thread thread5 = new Thread(() ->
                System.out.println("Q6 - Task completed"));
        thread5.start();

        try {
            thread5.join();
            System.out.println("Q6 - Main thread continues after thread5.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        }

        // Q7. Check whether a thread is alive.
        Thread thread6 = new Thread(() -> {
            System.out.println("Q7 - Checking thread status.");
        });
        thread6.start();
        System.out.println("Q7 - Is thread alive? " + thread6.isAlive());

        try {
            thread6.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Q7 - Is thread alive after completion? "
                + thread6.isAlive());
    }
}

/*
Interview Notes:
1. Multithreading allows multiple threads to execute concurrently.
2. A thread is a lightweight unit of execution within a process.
3. A thread can be created by extending Thread or implementing Runnable.
4. start() starts a new thread and then the JVM invokes its run() method.
5. Calling run() directly does not start a new thread.
6. sleep() pauses the currently executing thread for a specified time.
7. join() makes the current thread wait for another thread to finish.
8. isAlive() checks whether a thread has started and has not yet terminated.
9. Thread scheduling means output order can vary between program runs.
*/
