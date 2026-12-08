
/*
LeetCode 125 - Valid Palindrome

Pattern: String
Sub-pattern: Two Pointers + Character Filtering

Problem:
Given a string s, determine whether it is a palindrome.
Ignore all non-alphanumeric characters and differences
between uppercase and lowercase letters.

Approach:
1. Initialize two pointers: left = 0 and right = s.length() - 1.
2. Move left forward while the character is not a letter or digit.
3. Move right backward while the character is not a letter or digit.
4. Convert both characters to lowercase and compare them.
5. If both characters are different, return false.
6. If they match, move both pointers towards the center.
7. If all characters match, return true.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package STRING.BASICS;

public class ValidPalindrome {

    public static boolean isPalindrome(String s) {

        int left=0;
        int right=s.length()-1;

        while(left<right){
            while(left<right && !Character.isLetterOrDigit(left)){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(right)){
                right--;
                      }


                      if(Character.toLowerCase(left)!=Character.toLowerCase(right)){
                        return false;
                      }
                      left++;
                      right--;
        }
        return true;
    }

    public static void main(String[] args) {

        String s = "A man, a plan, a canal: Panama";

        boolean result = isPalindrome(s);

        System.out.println(result);
    }
}
