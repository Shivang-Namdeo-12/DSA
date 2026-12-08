/*
LEETCODE PROBLEM NUMBER 1358

Title:

Number of Substrings Containing All Three Characters

Pattern:

Sliding Window

Sub-pattern:

String -> Variable Size Window

Problem:

Given a string s consisting only of characters 'a', 'b', and 'c',
return the number of substrings containing at least one occurrence
of all three characters.

Example 1:

Input:
s = "abcabc"

Output:
10

Example 2:

Input:
s = "aaacb"

Output:
3

Example 3:

Input:
s = "abc"

Output:
1

Approach:

1. Use a variable-size sliding window.
2. Use HashMap to store the frequency of characters in the window.
3. Move right and add characters to the window.
4. When map.size() == 3, the window contains a, b, and c.
5. For the current right, all substrings ending at positions
   from right to n-1 will also contain a, b, and c.
6. Therefore, add (n - right) to count.
7. Then shrink the window from the left.
8. Continue while all three characters are present.

Important Formula:

count += n - right

Time Complexity:

O(n)

Space Complexity:

O(1)
*/

package SLIDINGWINDOW.VARIABLESIZE.STRING;

import java.util.HashMap;

public class NumberOfSubstringsContainingAllThreeCharacters {

    public static int numberOfSubstrings(String s) {



        /*  int count=0;
        int left=0;
        int freq[]=new int[3];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;

            while(freq[0]>0 && freq[1]>0 && freq[2]>0){

                count+=s.length()-i;

                freq[s.charAt(left)-'a']--;
                left++;
            }

        }
        return count;
        */



        

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int count = 0;
        int n = s.length();

        for (int right = 0; right < n; right++) {

            char ch = s.charAt(right);

            map.put(ch, map.getOrDefault(ch, 0) + 1);

            while (map.size() == 3) {

                // All three characters are present
                count += n - right;

                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        String s = "abcabc";

        int ans = numberOfSubstrings(s);

        System.out.println(ans);
    }
}