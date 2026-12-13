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


