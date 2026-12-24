// Java Day 25: Date and Time API - 7 Questions and Answers
// Topic: java.time package (Java 8+)

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class JavaDay25DateTimePractice {
    public static void main(String[] args) {

        // Q1. Get the current date.
        LocalDate today = LocalDate.now();
        System.out.println("Q1 - Current Date: " + today);

        // Q2. Create a specific date.
        LocalDate specificDate = LocalDate.of(2026, 12, 24);
        System.out.println("Q2 - Specific Date: " + specificDate);

        // Q3. Get the current time.
        LocalTime currentTime = LocalTime.now();
        System.out.println("Q3 - Current Time: " + currentTime);

        // Q4. Get the current date and time.
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Q4 - Current Date and Time: " + dateTime);

        // Q5. Add days to a date.
        LocalDate nextWeek = today.plusDays(7);
        System.out.println("Q5 - Date After 7 Days: " + nextWeek);

        // Q6. Calculate the difference between two dates.
        LocalDate startDate = LocalDate.of(2025, 1, 1);
        LocalDate endDate = LocalDate.of(2026, 1, 1);
        Period difference = Period.between(startDate, endDate);
        System.out.println("Q6 - Difference: " + difference.getYears()
                + " years, " + difference.getMonths()
                + " months, " + difference.getDays() + " days");

        // Q7. Format a date using DateTimeFormatter.
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedDate = today.format(formatter);
        System.out.println("Q7 - Formatted Date: " + formattedDate);
    }
}

/*
Interview Notes:
1. The java.time package was introduced in Java 8.
2. LocalDate stores a date without time.
3. LocalTime stores a time without a date.
4. LocalDateTime stores date and time without a time zone.
5. Period measures date-based differences (years, months, days).
6. Duration measures time-based differences (hours, minutes, seconds).
7. DateTimeFormatter formats and parses date/time values.
8. Most java.time classes are immutable and thread-safe.
*/
