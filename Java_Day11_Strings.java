
public class Java_Day11_Strings {

    public static void main(String[] args) {

        // 1. Creating strings
        String firstName = "Shruti";
        String message = new String("Welcome to Java");

        System.out.println("First name: " + firstName);
        System.out.println("Message: " + message);

        // 2. Find string length
        System.out.println("Length: " + firstName.length());

        // 3. Access a character using charAt()
        System.out.println("First character: " + firstName.charAt(0));

        // 4. Extract part of a string using substring()
        System.out.println("Substring: " + message.substring(11));

        // 5. Compare strings using equals()
        String a = "Java";
        String b = "Java";
        System.out.println("Are strings equal? " + a.equals(b));

        // 6. Compare strings without checking case
        String c = "JAVA";
        System.out.println("Ignore case comparison: " + a.equalsIgnoreCase(c));

        // 7. Join strings using concat()
        String fullName = firstName.concat(" Pimpalshende");
        System.out.println("Full name: " + fullName);

        // 8. Check whether a string contains a word
        System.out.println("Contains Java? " + message.contains("Java"));

        // 9. Find the position of a character or word
        System.out.println("Index of Java: " + message.indexOf("Java"));

        // 10. Replace characters or words
        String sentence = "I like Python";
        System.out.println(sentence.replace("Python", "Java"));

        // 11. Convert to uppercase and lowercase
        System.out.println(firstName.toUpperCase());
        System.out.println(firstName.toLowerCase());

        // 12. Remove spaces from the beginning and end
        String text = "   Learn Java   ";
        System.out.println("Trimmed: '" + text.trim() + "'");

        // 13. Check whether a string is empty
        String emptyText = "";
        System.out.println("Is empty? " + emptyText.isEmpty());

        // 14. Split a string
        String languages = "Java,Python,SQL";
        String[] languageArray = languages.split(",");

        System.out.println("Languages:");
        for (String language : languageArray) {
            System.out.println(language);
        }

        // 15. StringBuilder: modify a string efficiently
        StringBuilder builder = new StringBuilder("Hello");
        builder.append(" Java");
        System.out.println("After append: " + builder);

        builder.insert(5, " World");
        System.out.println("After insert: " + builder);

        builder.reverse();
        System.out.println("After reverse: " + builder);
    }
}


