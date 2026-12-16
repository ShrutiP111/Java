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

class Day16Q3 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(
            Arrays.asList("Shruti", "Amit", "Priya", "Rahul")
        );

        names.sort(Comparator.naturalOrder());

        System.out.println(names);
    }
}
