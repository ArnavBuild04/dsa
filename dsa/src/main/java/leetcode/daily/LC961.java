package leetcode.daily;

import java.util.Arrays;

public class LC961 {

    public static void main(String[] args) {
        LC961 solution = new LC961();

        // Case 1: Adjacent Duplicates (The most common case)
        // The repeated element '3' appears next to itself.
        int[] input1 = {1, 2, 3, 3};
        System.out.println("Input: " + Arrays.toString(input1) + " -> Output: " + solution.repeatedNTimes(input1));

        // Case 2: Gap of 1 (Distance 2)
        // The repeated element '2' is separated by one unique number (2, 1, 2).
        int[] input2 = {2, 1, 2, 5, 3, 2};
        System.out.println("Input: " + Arrays.toString(input2) + " -> Output: " + solution.repeatedNTimes(input2));

        // Case 3: Edge Case (Smallest Array N=2)
        // The repeated element '4' is at the absolute start and end [4, 1, 2, 4].
        // The loop might finish without finding it, forcing the fallback return.
        int[] input3 = {4, 1, 2, 4};
        System.out.println("Input: " + Arrays.toString(input3) + " -> Output: " + solution.repeatedNTimes(input3));
    }

    /**
     * Solves "N-Repeated Element in Size 2N Array".
     *
     * Strategy: Sliding Window (Size 3) & Pigeonhole Principle.
     *
     * Why O(1) Space works (The Math):
     * 1. We have N repeating elements in 2N total slots (50% density).
     * 2. To hide these duplicates from each other, we would need to place
     * TWO unique numbers between every pair of duplicates (e.g., X, a, b, X).
     * 3. But we only have N unique numbers total. We run out of "padding".
     * 4. Therefore, it is mathematically guaranteed that the repeated number
     * will appear within a distance of 1 (adjacent) or 2 (gap of 1) somewhere.
     */
    public int repeatedNTimes(int[] nums) {

        // Iterate through the array, stopping 2 spots before the end
        // to prevent ArrayIndexOutOfBounds when checking i+2.
        for (int i = 0; i < nums.length - 2; i++) {

            // We examine a "Window" of 3 elements: [i, i+1, i+2]

            // Check 1: Is the duplicate at distance 1? (e.g., [X, X, ...])
            // Check 2: Is the duplicate at distance 2? (e.g., [X, y, X])
            if (nums[i] == nums[i + 1] || nums[i] == nums[i + 2]) {
                return nums[i];
            }

            // Check 3: Do the last two elements in this window match?
            // (e.g., [y, X, X]). This is technically an adjacency check
            // shifted by one index.
            else if (nums[i + 1] == nums[i + 2]) {
                return nums[i + 1];
            }
        }

        // Fallback: The "Edge Case"
        // If the loop finishes without returning, the repeated element MUST be
        // at the very end of the array (and involved in the very first index).
        // Example: [4, 1, 2, 4] -> Loop checks indices 0,1 but misses the wrap-around logic.
        // By Pigeonhole principle, if we haven't found it yet, the last number is the answer.
        return nums[nums.length - 1];
    }
}
