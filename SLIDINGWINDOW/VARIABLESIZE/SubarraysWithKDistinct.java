/*
LEETCODE PROBLEM NUMBER 992

Title:

Subarrays with K Different Integers

Pattern:

Sliding Window

Sub-pattern:

Array -> Variable Size Window

Problem:

Given an integer array nums and an integer k, return the number
of good subarrays.

A subarray is good if it contains exactly k different integers.

Example 1:

Input:
nums = [1,2,1,2,3]
k = 2

Output:
7

Example 2:

Input:
nums = [1,2,1,3,4]
k = 3

Output:
3
*/

package SLIDINGWINDOW.VARIABLESIZE;

import java.util.HashMap;

public class SubarraysWithKDistinct {

    public static int subarraysWithKDistinct(int[] nums, int k) {

        return atMost(nums, k) - atMost(nums, k - 1);
    }

    public static int atMost(int[] nums, int k) {

        if (k == 0) {
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>();

        int left = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {

            // Add current element
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            // Too many distinct elements
            while (map.size() > k) {

                map.put(nums[left], map.get(nums[left]) - 1);

                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }

                left++;
            }

            // Number of valid subarrays ending at right
            count += right - left + 1;
        }

        return count;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 1, 2, 3};
        int k = 2;

        System.out.println(subarraysWithKDistinct(nums, k));
    }
}