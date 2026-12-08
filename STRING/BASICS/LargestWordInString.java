
/*
Problem - Find the Largest Word in a String

Pattern: String
Sub-pattern: String Traversal + Word Separation

Problem:
Given a string containing multiple words,
find the longest word.

If multiple words have the same length,
return the first one.

Approach:
1. Create a StringBuilder for the current word.
2. Initialize longestWord as an empty string.
3. Traverse the input string character by character.
4. If the character is not a space, append it.
5. If a space is found, compare word lengths.
6. Update longestWord if the current word is longer.
7. Clear the current word.
8. After the loop, check the last word.
9. Return longestWord.

Time Complexity: O(n)
Space Complexity: O(n)
*/

package STRING.BASICS;

public class LargestWordInString {

    public static String findLargestWord(String s) {

        /*
         * 
         * 
         * String[] words = s.trim().split("\\s+");
         * 
         * String longest = "";
         * 
         * for (String word : words) {
         * if (word.length() > longest.length()) {
         * longest = word;
         * }
         * }
         * 
         */

        StringBuilder currentWord = new StringBuilder();
        String longestWord = "";

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch != ' ') {

                currentWord.append(ch);

            } else {

                if (currentWord.length() > longestWord.length()) {
                    longestWord = currentWord.toString();
                }

                currentWord.setLength(0);
            }
        }

        // Check the last word
        if (currentWord.length() > longestWord.length()) {
            longestWord = currentWord.toString();
        }

        return longestWord;
    }

    public static void main(String[] args) {

        String s = "Java is a programming language";

        String result = findLargestWord(s);

        System.out.println("Largest word: " + result);
    }
}
