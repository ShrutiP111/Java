

public class Day07_Strings {
    public static void main(String[] args) {

        String name = "Shruti";
        String city = "Chandrapur";

        System.out.println("Name: " + name);
        System.out.println("City: " + city);

        /*
        -------------------------------------------------
        2. STRING LENGTH
        -------------------------------------------------
        length() returns the number of characters.
        */

        String language = "Java";
        System.out.println("Length: " + language.length());

        /*
        -------------------------------------------------
        3. toUpperCase() AND toLowerCase()
        -------------------------------------------------
        */

        String message = "Hello Java";

        System.out.println(message.toUpperCase());
        System.out.println(message.toLowerCase());

        /*
        -------------------------------------------------
        4. charAt()
        -------------------------------------------------
        Returns the character at the given index.
        Index starts from 0.
        */

        String word = "Programming";

        System.out.println("First character: " + word.charAt(0));
        System.out.println("Fourth character: " + word.charAt(3));

        /*
        -------------------------------------------------
        5. substring()
        -------------------------------------------------
        substring(start) returns characters from start index.
        substring(start, end) excludes the end index.
        */

        String text = "HelloWorld";

        System.out.println(text.substring(5));
        System.out.println(text.substring(0, 5));

        /*
        -------------------------------------------------
        6. contains(), startsWith(), endsWith()
        -------------------------------------------------
        */

        String sentence = "Java is easy to learn";

        System.out.println(sentence.contains("easy"));
        System.out.println(sentence.startsWith("Java"));
        System.out.println(sentence.endsWith("learn"));

        /*
        -------------------------------------------------
        7. equals() VS ==
        -------------------------------------------------
        equals() compares String content.
        == compares object references.
        */

        String first = new String("Java");
        String second = new String("Java");

        System.out.println(first.equals(second)); // true
        System.out.println(first == second);      // false

        /*
        -------------------------------------------------
        8. concat() AND replace()
        -------------------------------------------------
        */

        String firstName = "Shruti";
        String lastName = "Pimpalshende";

        System.out.println(firstName.concat(" " + lastName));

        String oldText = "I like Python";
        System.out.println(oldText.replace("Python", "Java"));

        /*
        -------------------------------------------------
        9. indexOf() AND lastIndexOf()
        -------------------------------------------------
        */

        String fruit = "banana";

        System.out.println(fruit.indexOf('a'));
        System.out.println(fruit.lastIndexOf('a'));

        /*
        -------------------------------------------------
        10. TRIM AND isEmpty()
        -------------------------------------------------
        */

        String value = "   Hello Java   ";

        System.out.println(value.trim());
        System.out.println(value.isEmpty());

        /*
        -------------------------------------------------
        11. REVERSE A STRING USING LOOP
        -------------------------------------------------
        */

        String original = "Java";
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }

        System.out.println("Reversed: " + reversed);

        /*
        -------------------------------------------------
        12. CHECK PALINDROME STRING
        -------------------------------------------------
        A palindrome reads the same forward and backward.
        Example: madam, level
        */

        String palindrome = "madam";
        String reverse = "";

        for (int i = palindrome.length() - 1; i >= 0; i--) {
            reverse = reverse + palindrome.charAt(i);
        }

        if (palindrome.equals(reverse)) {
            System.out.println(palindrome + " is a palindrome");
        } else {
            System.out.println(palindrome + " is not a palindrome");
        }

        /*
        -------------------------------------------------
        13. COUNT VOWELS IN A STRING
        -------------------------------------------------
        */

        String input = "Programming";
        int vowelCount = 0;

        for (int i = 0; i < input.length(); i++) {
            char ch = Character.toLowerCase(input.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }

        System.out.println("Vowel count: " + vowelCount);

        /*
        -------------------------------------------------
        14. STRINGBUILDER
        -------------------------------------------------
        StringBuilder can modify its content.
        It is useful when many String changes are needed.
        */

        StringBuilder builder = new StringBuilder("Hello");
        builder.append(" Java");
        builder.insert(5, " World");
        System.out.println(builder);

        builder.reverse();
        System.out.println("StringBuilder reverse: " + builder);
    }
}


