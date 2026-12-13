/*
 * Java Day 14: Exception Handling
 *
 * Topics:
 * 1. try, catch and finally
 * 2. Multiple catch blocks
 * 3. throw and throws
 * 4. Checked and unchecked exceptions
 * 5. Custom exceptions
 * 6. Try-with-resources
 *
 * PRACTICE QUESTIONS WITH ANSWERS
 */

// --------------------------------------------------
// Example 1: Basic try-catch-finally
// --------------------------------------------------
class BasicExceptionExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } finally {
            System.out.println("Finally block always executes.");
        }
    }
}

// --------------------------------------------------
// Example 2: Multiple catch blocks
// --------------------------------------------------
class MultipleCatchExample {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            int result = arr[1] / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of range.");
        } catch (Exception e) {
            System.out.println("Something went wrong.");
        }
    }
}

// --------------------------------------------------
// Example 3: Custom exception using throw
// --------------------------------------------------
class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

class CustomExceptionExample {
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
        System.out.println("Eligible to vote.");
    }

    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
====================================================
PRACTICE QUESTIONS WITH ANSWERS
====================================================

Q1. Write a Java program to handle division by zero
    using try-catch.

Answer:
----------------------------------------------------
class Question1 {
    public static void main(String[] args) {
        try {
            int a = 20;
            int b = 0;
            int result = a / b;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        }
    }
}

Output:
Cannot divide by zero.


Q2. Write a Java program using multiple catch blocks
    to handle ArithmeticException and
    ArrayIndexOutOfBoundsException.

Answer:
----------------------------------------------------
class Question2 {
    public static void main(String[] args) {
        try {
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index.");
        } catch (Exception e) {
            System.out.println("Some other error occurred.");
        }
    }
}

Output:
Invalid array index.

Note:
The array access is executed first and causes
ArrayIndexOutOfBoundsException. So the later division
statement is not executed.


Q3. Create a custom exception to check whether a
    person is eligible to vote. A person must be
    18 years or older.

Answer:
----------------------------------------------------
class UnderAgeException extends Exception {
    UnderAgeException(String message) {
        super(message);
    }
}

class Question3 {
    static void checkVotingAge(int age) throws UnderAgeException {
        if (age < 18) {
            throw new UnderAgeException("Not eligible to vote.");
        } else {
            System.out.println("Eligible to vote.");
        }
    }

    public static void main(String[] args) {
        try {
            checkVotingAge(17);
        } catch (UnderAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}

Output:
Not eligible to vote.


IMPORTANT INTERVIEW POINTS
----------------------------------------------------
1. try contains code that may cause an exception.
2. catch handles the exception.
3. finally usually executes whether an exception occurs or not.
4. throw is used to explicitly throw an exception.
5. throws declares exceptions that a method may pass to its caller.
6. Catch specific exceptions before the general Exception class.
7. Checked exceptions are checked at compile time.
8. Unchecked exceptions occur at runtime.
*/
