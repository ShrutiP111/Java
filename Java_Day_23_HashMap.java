import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

public class Java_Day_23_HashMap {

    // Program 1: Count the frequency of each character in a string
    static void characterFrequency(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println("Character Frequency: " + map);
    }

    // Program 2: Find the first non-repeating character
    static char firstNonRepeatingCharacter(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : str.toCharArray()) {
            if (map.get(ch) == 1) {
                return ch;
            }
        }

        return '\0'; // No non-repeating character found
    }

    // Program 3: Find two array indices whose values add up to the target
    static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int required = target - nums[i];

            if (map.containsKey(required)) {
                return new int[]{map.get(required), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{-1, -1}; // No pair found
    }

    // Program 4: Check whether two strings are anagrams
    static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : first.toLowerCase().toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : second.toLowerCase().toCharArray()) {
            if (!map.containsKey(ch)) {
                return false;
            }

            map.put(ch, map.get(ch) - 1);

            if (map.get(ch) == 0) {
                map.remove(ch);
            }
        }

        return map.isEmpty();
    }

    // Program 5: Count the frequency of each word in a sentence
    static void wordFrequency(String sentence) {
        HashMap<String, Integer> map = new HashMap<>();
        String[] words = sentence.toLowerCase().split("\\s+");

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequency: " + map);
    }

    public static void main(String[] args) {
        System.out.println("JAVA DAY 23 - HASHMAP PROGRAMS");
        System.out.println("--------------------------------");

        characterFrequency("programming");

        char result = firstNonRepeatingCharacter("swiss");
        if (result != '\0') {
            System.out.println("First Non-Repeating Character: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }

        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] indices = twoSum(nums, target);
        System.out.println("Two Sum Indices: " + Arrays.toString(indices));

        System.out.println("Are Anagrams: " + areAnagrams("listen", "silent"));

        wordFrequency("java is easy and java is powerful");
    }
}
