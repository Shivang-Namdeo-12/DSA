
/*
LeetCode / GFG - Problem Name

Pattern: String
Sub-pattern: Basic String Traversal

Problem:
Given a string s, reverse the string
and return the reversed string.

Approach:
1. Convert the string into a character array.
2. Initialize left = 0.
3. Initialize right = length - 1.
4. Swap characters at left and right.
5. Increment left and decrement right.
6. Continue until left >= right.
7. Return the reversed string.

Time Complexity: O(n)
Space Complexity: O(n)
*/

package STRING.BASICS;

public class ReverseString {

    public static String reverse(String s) {


        /*
        String result="";
        for(int i=s.length()-1;i>=0;i--){
            result=result+s.charAt(i);
        
        }
        return result;
        
        */
        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }

    public static void main(String[] args) {

        String s = "hello";

        System.out.println(reverse(s));
    }
}
