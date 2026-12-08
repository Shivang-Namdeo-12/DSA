
/*
Problem - Remove All Vowels from a String

Pattern: String
Sub-pattern: String Traversal + Character Filtering

Problem:
Given a string s, remove all vowels
(a, e, i, o, u) while preserving the
order of remaining characters.

Approach:
1. Create an empty StringBuilder.
2. Traverse every character of the string.
3. Convert each character to lowercase.
4. Check whether the character is a vowel.
5. If it is not a vowel, append it to result.
6. Return the final string.

Time Complexity: O(n)
Space Complexity: O(n)
*/

package STRING.BASICS;

public class RemoveVowels {

    public static String removeVowels(String s) {

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = Character.toLowerCase(s.charAt(i));

            if (ch != 'a' && ch != 'e' &&
                ch != 'i' && ch != 'o' &&
                ch != 'u') {

                result.append(s.charAt(i));
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s = "Programming";

        String result = removeVowels(s);

        System.out.println("After removing vowels: " + result);
    }
}
