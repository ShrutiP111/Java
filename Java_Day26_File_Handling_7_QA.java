// Java Day 26: File Handling - 7 Questions and Answers
// Topic: Java File I/O using java.io

import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class JavaDay26FileHandling {
    public static void main(String[] args) {

        // Q1. Create a new file.
        File file = new File("day26_sample.txt");
        try {
            if (file.createNewFile()) {
                System.out.println("Q1: File created: " + file.getName());
            } else {
                System.out.println("Q1: File already exists.");
            }
        } catch (IOException e) {
            System.out.println("Q1 Error: " + e.getMessage());
        }

        // Q2. Check whether the file exists.
        System.out.println("Q2: File exists? " + file.exists());

        // Q3. Write text into a file.
        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Hello! This is Java File Handling practice.");
            System.out.println("Q3: Data written successfully.");
        } catch (IOException e) {
            System.out.println("Q3 Error: " + e.getMessage());
        }

        // Q4. Read data using FileReader.
        try (FileReader reader = new FileReader(file)) {
            int character;
            System.out.print("Q4: File content: ");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Q4 Error: " + e.getMessage());
        }

        // Q5. Read a file line by line using BufferedReader.
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("Q5: Reading line by line:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Q5 Error: " + e.getMessage());
        }

        // Q6. Append text to an existing file.
        try (FileWriter writer = new FileWriter(file, true)) {
            writer.write(System.lineSeparator() + "This line is appended.");
            System.out.println("Q6: Data appended successfully.");
        } catch (IOException e) {
            System.out.println("Q6 Error: " + e.getMessage());
        }

        // Q7. Display the file name, path, and size.
        System.out.println("Q7: File name: " + file.getName());
        System.out.println("Q7: Absolute path: " + file.getAbsolutePath());
        System.out.println("Q7: File size: " + file.length() + " bytes");
    }
}

/*
Interview Notes:
1. File handling is used to create, read, write, and manage files.
2. The File class represents a file or directory path.
3. createNewFile() creates a new empty file if it does not exist.
4. FileWriter writes character data to a file.
5. FileReader reads character data from a file.
6. BufferedReader reads text efficiently, commonly line by line.
7. FileWriter(file, true) appends data instead of replacing existing content.
8. try-with-resources automatically closes resources implementing AutoCloseable.
9. IOException is a checked exception commonly handled during file operations.
*/
