
/*
Problem - Count Vowels and Consonants

Pattern: String
Sub-pattern: Basic String Traversal + Conditional Checking

Problem:
Given a string s, count the total number
of vowels and consonants.

Approach:
1. Initialize vowels = 0 and consonants = 0.
2. Traverse every character of the string.
3. Convert each character to lowercase.
4. Check whether the character is an alphabet.
5. If it is a vowel, increment vowels.
6. Otherwise, increment consonants.
7. Print both counts.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package STRING.BASICS;

public class CountVowelsAndConsonants {

    public static void count(String s) {

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = Character.toLowerCase(s.charAt(i));

            if (Character.isLetter(ch)) {

                if (ch == 'a' || ch == 'e' ||
                    ch == 'i' || ch == 'o' ||
                    ch == 'u') {

                    vowels++;

                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }

    public static void main(String[] args) {

        String s = "Java123";

        count(s);
    }
}
