
/*
GFG - First Non-Repeating Character

Pattern: String
Sub-pattern: Frequency Counting + String Traversal

Problem:
Given a string s, find the first character
that appears exactly once.

If no non-repeating character exists,
return '$'.

Approach:
1. Create a frequency array of size 256.
2. Traverse the string and count each character.
3. Traverse the string again.
4. Check the frequency of each character.
5. Return the first character having frequency 1.
6. If no such character exists, return '$'.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package STRING.BASICS;

import java.util.HashMap;
public class FirstNonRepeatingCharacter {

    public static char firstNonRepeating(String s) {

       /*  int[] freq = new int[256];

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        // Step 2: Find first non-repeating character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (freq[ch] == 1) {
                return ch;
            }
        }

        return '$';

        */

          HashMap<Character, Integer>map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        int a=0;
        for(int i=0;i<s.length();i++){
            if(map.get(s.charAt(i))==1){
                return s.charAt(i);
            }
        }
        return '$';
        
    }

    public static void main(String[] args) {

        String s = "swiss";

        char result = firstNonRepeating(s);

        System.out.println("First non-repeating character: " + result);
    }
}
