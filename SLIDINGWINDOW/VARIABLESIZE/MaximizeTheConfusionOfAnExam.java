
/*
LeetCode 2024 - Maximize the Confusion of an Exam

Pattern: Sliding Window
Sub-pattern: Variable Size Window

Problem:
Given a string answerKey consisting of 'T' and 'F',
and an integer k, we can change at most k answers.

Return the maximum length of consecutive identical
answers after performing at most k changes.

Approach:
1. Maintain two counters: countT and countF.
2. Expand the window by moving right.
3. If answerKey[right] == 'T', increment countT.
4. Otherwise, increment countF.
5. Calculate the minimum changes required:
   Math.min(countT, countF).
6. If minimum changes exceed k, shrink the window
   by moving left and update the counters.
7. Calculate the maximum valid window length.
8. Return maxLength.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package SLIDINGWINDOW.VARIABLESIZE;

public class MaximizeTheConfusionOfAnExam {

    public static int maxConsecutiveAnswers(String answerKey, int k) {

        int countT = 0;
        int countF = 0;

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < answerKey.length(); right++) {

            // Expand the window
            if (answerKey.charAt(right) == 'T') {
                countT++;
            } else {
                countF++;
            }

            // Shrink if changes exceed k
            while (Math.min(countT, countF) > k) {

                if (answerKey.charAt(left) == 'T') {
                    countT--;
                } else {
                    countF--;
                }

                left++;
            }

            // Update maximum valid window
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String answerKey = "TFFT";
        int k = 1;

        int result = maxConsecutiveAnswers(answerKey, k);

        System.out.println("Maximum consecutive answers: " + result);
    }
}
