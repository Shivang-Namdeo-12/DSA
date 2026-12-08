/*
LeetCode 1052 - Grumpy Bookstore Owner

Pattern: Sliding Window
Sub-pattern: Fixed Size Window

Problem:
Given customers[] and grumpy[], the owner can use a technique
for 'minutes' consecutive minutes to suppress grumpiness.

Return the maximum number of satisfied customers.

Approach:
1. Calculate already satisfied customers where grumpy[i] == 0.
2. Calculate extra customers that can be satisfied using the technique.
3. Maintain a fixed-size sliding window of length 'minutes'.
4. If grumpy[i] == 1, add customers[i] to windowSum.
5. When window size exceeds minutes, remove the outgoing element
   if it was grumpy.
6. Maintain maximum extra customers using maxExtra.
7. Return satisfied + maxExtra.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package SLIDINGWINDOW.FIXEDSIZE;

public class GrumpyBookstoreOwner {

    public static int maxSatisfied(int[] customers, int[] grumpy, int minutes) {

        int satisfied = 0;
        int windowSum = 0;
        int maxExtra = 0;

        int left = 0;

        for (int right = 0; right < customers.length; right++) {

            // Already satisfied customers
            if (grumpy[right] == 0) {
                satisfied += customers[right];
            }

            // Extra customers inside the window
            if (grumpy[right] == 1) {
                windowSum += customers[right];
            }

            // Maintain fixed window size
            if (right - left + 1 > minutes) {

                if (grumpy[left] == 1) {
                    windowSum -= customers[left];
                }

                left++;
            }

            // Maximum extra customers
            maxExtra = Math.max(maxExtra, windowSum);
        }

        return satisfied + maxExtra;
    }

    public static void main(String[] args) {

        int[] customers = {1, 0, 1, 2, 1, 1, 7, 5};
        int[] grumpy    = {0, 1, 0, 1, 0, 1, 0, 1};

        int minutes = 3;

        int result = maxSatisfied(customers, grumpy, minutes);

        System.out.println("Maximum satisfied customers: " + result);
    }
}