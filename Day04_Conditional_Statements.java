// ========================================================
// JAVA DAILY PRACTICE - DAY 04
// Topic: Conditional Statements (if, if-else, else-if, switch)
// File: Day04_Conditional_Statements.java
//
// Compile: javac Day04_Conditional_Statements.java
// Run:     java Day04_Conditional_Statements
// ========================================================

import java.util.Scanner;

public class Day04_Conditional_Statements {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // 1. SIMPLE IF STATEMENT
        // Executes the block only when the condition is true.
        int age = 20;

        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        }

        // 2. IF-ELSE STATEMENT
        // Executes one block if true, otherwise the else block.
        int number = 7;

        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }

        // 3. ELSE-IF LADDER
        // Checks multiple conditions from top to bottom.
        int marks = 78;

        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else if (marks >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }

        // 4. NESTED IF
        // An if statement inside another if statement.
        int userAge = 22;
        boolean hasId = true;

        if (userAge >= 18) {
            if (hasId) {
                System.out.println("Entry allowed.");
            } else {
                System.out.println("Please show your ID.");
            }
        } else {
            System.out.println("Entry not allowed.");
        }

        // 5. SWITCH STATEMENT
        // Selects a block based on the matching case.
        int day = 3;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day number.");
        }

        // 6. TAKE INPUT AND CHECK POSITIVE, NEGATIVE OR ZERO
        System.out.print("Enter a number: ");
        int inputNumber = scanner.nextInt();

        if (inputNumber > 0) {
            System.out.println("Positive number");
        } else if (inputNumber < 0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Number is zero");
        }

        // 7. TAKE INPUT AND FIND THE LARGEST OF TWO NUMBERS
        System.out.print("Enter first number: ");
        int first = scanner.nextInt();

        System.out.print("Enter second number: ");
        int second = scanner.nextInt();

        if (first > second) {
            System.out.println(first + " is greater.");
        } else if (second > first) {
            System.out.println(second + " is greater.");
        } else {
            System.out.println("Both numbers are equal.");
        }

        scanner.close();
    }
}

/*
========================================================
PRACTICE QUESTIONS - TRY THESE YOURSELF
========================================================

Q1. Accept a number and check whether it is even or odd.

Q2. Accept a person's age and check voting eligibility.
    (Age must be 18 or above.)

Q3. Accept marks and display the grade:
    90 and above  -> A+
    75 to 89      -> A
    60 to 74      -> B
    40 to 59      -> C
    Below 40      -> Fail

Q4. Accept three numbers and print the largest number.

Q5. Accept a year and check whether it is a leap year.
    Hint:
    A year is a leap year if it is divisible by 400,
    OR divisible by 4 but not divisible by 100.

Q6. Create a simple calculator using switch.
    Accept two numbers and an operator (+, -, *, /).
    Display the calculated result.
    Handle division by zero.

Q7. Accept a character and check whether it is a vowel
    or consonant.

========================================================
QUICK REVISION
========================================================

1. if:
   Executes code when a condition is true.

2. if-else:
   Selects between two blocks.

3. else-if ladder:
   Checks multiple conditions.

4. Nested if:
   An if statement inside another if statement.

5. switch:
   Selects a case based on an expression.

6. break:
   Exits the current switch case.

7. default:
   Executes when no switch case matches.

END OF DAY 04
========================================================
*/
