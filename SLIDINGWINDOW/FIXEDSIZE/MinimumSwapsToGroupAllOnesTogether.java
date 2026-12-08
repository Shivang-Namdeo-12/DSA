
/*
LeetCode 1151 - Minimum Swaps to Group All 1's Together

Pattern: Sliding Window
Sub-pattern: Fixed Size Window

Problem:
Given a binary array data containing only 0 and 1,
return the minimum number of swaps required to group
all 1's together.

Approach:
1. Count the total number of 1's in the array.
2. This count represents the required window size.
3. Maintain a fixed-size sliding window of length k.
4. Count the number of 1's inside the current window.
5. Find the maximum number of 1's in any window.
6. The remaining zeros inside that window need to be
   replaced by 1's using swaps.
7. Return k - maxOnes.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package SLIDINGWINDOW.FIXEDSIZE;

public class MinimumSwapsToGroupAllOnesTogether {

    public static int minSwaps(int[] data) {
        int k=0;
        for(int num :data){
            if(num==1){
                k++;
            }
        }
        if(k<=1){
            return 0;
        }
        
        int windowOnes=0;
        int maxOnes=0;
        int left=0;

        for(int i=0;i<data.length;i++){
            if(data[i]==1){
                windowOnes++;
            }

            if(i-left+1>k){
                if(data[left]==1){
                    windowOnes--;
                }
                left++;
            }
            maxOnes=Math.max(maxOnes,windowOnes);
        }
        return k-maxOnes;
    }

    public static void main(String[] args) {

        int[] data = {1, 0, 1, 0, 1};

        int result = minSwaps(data);

        System.out.println("Minimum swaps required: " + result);
    }
}
