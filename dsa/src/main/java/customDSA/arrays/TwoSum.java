package customDSA.arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode #1: Two Sum
 * https://leetcode.com/problems/two-sum/
 * 
 * PROBLEM:
 * Given an array of integers nums and an integer target, return indices of the
 * two
 * numbers such that they add up to target. Each input has exactly one solution,
 * and you may not use the same element twice.
 * 
 * Example: nums = [2,7,11,15], target = 9 → Output: [0,1] (because 2+7=9)
 * 
 * PATTERN: Hash Map Lookup (Complement Search)
 * 
 * KEY INSIGHT:
 * Instead of checking every pair (O(n²)), for each element x, we check if
 * (target - x)
 * already exists in our map. This trades space for time.
 * 
 * APPROACHES:
 * ┌─────────────────────────────────────────────────────────────────┐
 * │ Approach │ Time │ Space │ Notes │
 * ├───────────────────┼──────────┼──────────┼───────────────────────┤
 * │ Brute Force │ O(n²) │ O(1) │ Check all pairs │
 * │ HashMap (Optimal) │ O(n) │ O(n) │ Store seen elements │
 * │ Sort + Two Ptr │ O(nlogn) │ O(n) │ Need to track indices │
 * └─────────────────────────────────────────────────────────────────┘
 * 
 * SIMILAR PROBLEMS:
 * - LC #167: Two Sum II (sorted array → two pointers)
 * - LC #15: 3Sum (fix one + two sum)
 * - LC #18: 4Sum (fix two + two sum)
 * - LC #560: Subarray Sum Equals K (prefix sum + hashmap)
 */
public class TwoSum {

    /**
     * BRUTE FORCE: Check all pairs
     * Time: O(n²), Space: O(1)
     */
    public int[] twoSumBrute(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }

    /**
     * OPTIMAL: HashMap lookup for complement
     * Time: O(n), Space: O(n)
     * 
     * Logic:
     * 1. For each element, calculate complement = target - nums[i]
     * 2. If complement exists in map, we found our pair
     * 3. Otherwise, store current element with its index
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (seen.containsKey(complement)) {
                return new int[] { seen.get(complement), i };
            }

            seen.put(nums[i], i);
        }

        return new int[] { -1, -1 }; // No solution found
    }

    /**
     * WHY WE ADD TO MAP AFTER CHECKING:
     * - Prevents using the same element twice
     * - Example: nums=[3,3], target=6 → if we add first, we'd wrongly return [0,0]
     * 
     * EDGE CASES TO CONSIDER:
     * - Negative numbers: Still works (complement can be negative)
     * - Duplicates: Works because we check before adding
     * - No solution: Return indication (problem guarantees one exists)
     */

    public static void main(String[] args) {
        TwoSum solution = new TwoSum();

        // Test case 1
        int[] nums1 = { 2, 7, 11, 15 };
        int[] result1 = solution.twoSum(nums1, 9);
        System.out.println("Test 1: [" + result1[0] + ", " + result1[1] + "]"); // [0, 1]

        // Test case 2: duplicates
        int[] nums2 = { 3, 3 };
        int[] result2 = solution.twoSum(nums2, 6);
        System.out.println("Test 2: [" + result2[0] + ", " + result2[1] + "]"); // [0, 1]

        // Test case 3: negative numbers
        int[] nums3 = { -1, -2, -3, -4, -5 };
        int[] result3 = solution.twoSum(nums3, -8);
        System.out.println("Test 3: [" + result3[0] + ", " + result3[1] + "]"); // [2, 4]
    }
}
