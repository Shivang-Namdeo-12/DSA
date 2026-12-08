
/*
LeetCode 151 - Reverse Words in a String

Pattern: String
Sub-pattern: String Manipulation + Word Traversal

Problem:
Given a string s, reverse the order of words.
Remove extra spaces and maintain only one
space between consecutive words.

Approach:
1. Remove leading and trailing spaces using trim().
2. Split the string into words using split("\\s+").
3. Create an empty StringBuilder.
4. Traverse the words array from right to left.
5. Append each word to StringBuilder.
6. Add a space between words.
7. Convert StringBuilder into String and return it.

Time Complexity: O(n)
Space Complexity: O(n)
*/

package STRING.BASICS;

public class ReverseWordsInString {

    public static String reverseWords(String s) {

        String[] words = s.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            if (i > 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        String s = "the sky is blue";

        String result = reverseWords(s);

        System.out.println(result);
    }
}
