/*
Java Day 16: Comparable and Comparator
3 Questions with Answers
Topic: Sorting objects in Java

Q1. Create a Student class and sort students by their marks using Comparable.

Answer:
*/

import java.util.*;

class Student implements Comparable<Student> {
    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks); // Ascending order
    }

    @Override
    public String toString() {
        return id + " " + name + " " + marks;
    }
}

class Day16Q1 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Asha", 85));
        students.add(new Student(2, "Rahul", 72));
        students.add(new Student(3, "Priya", 91));

        Collections.sort(students);

        for (Student student : students) {
            System.out.println(student);
        }
    }
}

/*
Output:
2 Rahul 72
1 Asha 85
3 Priya 91

Q2. Sort a list of employees by salary in descending order using Comparator.

Answer:
*/

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

class Day16Q2 {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Amit", 45000));
        employees.add(new Employee(102, "Neha", 60000));
        employees.add(new Employee(103, "Ravi", 52000));

        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));

        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}

/*
Output:
102 Neha 60000.0
103 Ravi 52000.0
101 Amit 45000.0

Q3. Sort a list of names alphabetically using Comparator.

Answer:
*/

class Day16Q3 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
            Arrays.asList("Shruti", "Amit", "Priya", "Rahul")
        );

        names.sort(Comparator.naturalOrder());

        System.out.println(names);
    }
}

/*
Output:
[Amit, Priya, Rahul, Shruti]

Quick Notes:
1. Comparable is used for a class's natural/default ordering.
2. Comparable uses the compareTo() method.
3. Comparator is used to define custom sorting rules.
4. Comparator commonly uses compare() or a lambda expression.
5. Collections.sort(list) sorts using the natural ordering when the
   list elements implement Comparable.

Note:
Save this file as Java_Day16_Comparable_Comparator_3_QA.java.
For easy execution, each Day16Q1, Day16Q2, and Day16Q3 class can be
run separately. Only one class in a Java file should be public.
*/
