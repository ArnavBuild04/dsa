package leetcode.daily;

import java.util.Arrays;

/**
 * =========================================================================================
 * PROBLEM SUITE: SEQUENCE DYNAMIC PROGRAMMING (LCS VARIATION)
 * =========================================================================================
 * Problem: LC 1458. Max Dot Product of Two Subsequences
 * Complexity: Hard
 *
 * *** CRITICAL OBSERVATIONS FOR REVISION ***
 *
 * 1. THE "NON-EMPTY" CONSTRAINT:
 * Unlike standard Longest Common Subsequence (LCS) problems where an empty result returns 0,
 * this problem requires non-empty subsequences. If all pairs result in negative products
 * (e.g., nums1=[-1], nums2=[1]), the answer must be the "least negative" product (max value),
 * not 0.
 *
 * 2. RECURRENCE OPTIONS (At indices i, j):
 * We have four distinct choices at any step to maximize the result:
 * a) TAKE BOTH & STOP: Multiply nums1[i] * nums2[j] and start a new subsequence (ignore previous sum).
 * b) TAKE BOTH & EXTEND: Multiply nums1[i] * nums2[j] and add to the best result from (i+1, j+1).
 * c) SKIP nums1[i]: Move to (i+1, j).
 * d) SKIP nums2[j]: Move to (i, j+1).
 *
 * 3. HANDLING NEGATIVE VALUES:
 * The logic `term + max(0, prev_result)` is implicitly handled by comparing
 * "TAKE BOTH & STOP" vs "TAKE BOTH & EXTEND".
 * If the recursive result from (i+1, j+1) is negative (or the base case),
 * adding it would reduce our value, so we prefer the "STOP" option.
 *
 * 4. COMPLEXITY:
 * - Time: O(M * N) where M and N are lengths of the arrays. We visit every state once.
 * - Space: O(M * N) for the memoization table.
 * =========================================================================================
 */
public class MaxDotProduct {

    // Global cache to store computed states
    // Structure: memo[index_nums1][index_nums2]
    private int[][] memo;
    private int m, n;

    // Use a large negative number as the "unvisited" or "invalid" marker.
    // Since constraints say values are >= -1000 and max length 500,
    // min possible dot product is -1000 * 1000 * 500 = -500,000,000.
    // -1e8 is technically within range, so we use a safe distinct value for initialization.
    private final int INF = -1_000_000_000;

    public static void main(String[] args) {
        MaxDotProduct solution = new MaxDotProduct();

        // Example 1
        int[] nums1_ex1 = {2, 1, -2, 5};
        int[] nums2_ex1 = {3, 0, -6};
        System.out.println("Ex 1 Output: " + solution.maxDotProduct(nums1_ex1, nums2_ex1)); // Expected: 18

        // Example 2
        int[] nums1_ex2 = {3, -2};
        int[] nums2_ex2 = {2, -6, 7};
        System.out.println("Ex 2 Output: " + solution.maxDotProduct(nums1_ex2, nums2_ex2)); // Expected: 21

        // Example 3 (Negative Case)
        int[] nums1_ex3 = {-1, -1};
        int[] nums2_ex3 = {1, 1};
        System.out.println("Ex 3 Output: " + solution.maxDotProduct(nums1_ex3, nums2_ex3)); // Expected: -1
    }

    public int maxDotProduct(int[] nums1, int[] nums2) {
        m = nums1.length;
        n = nums2.length;

        // Initialize memoization table
        // We use Integer.MIN_VALUE / 2 to avoid overflow when adding logic,
        // or a specific large negative number.
        memo = new int[m][n];
        for (int[] row : memo) {
            Arrays.fill(row, INF);
        }

        return solve(nums1, 0, nums2, 0);
    }

    /**
     * Top-Down DP Recursive Solver.
     * Calculates the max dot product for suffixes nums1[i:] and nums2[j:].
     */
    private int solve(int[] nums1, int i, int[] nums2, int j) {
        // Base Case: If we run out of elements in either array, return a value
        // that indicates "invalid path" for summation.
        if (i >= m || j >= n) {
            // We return a sufficiently small number so that the caller's
            // `val_i_j` calculation (term + solve(...)) will be smaller than `val` (term).
            return -2_000_000_000;
        }

        // Return cached result if already computed
        if (memo[i][j] != INF) {
            return memo[i][j];
        }

        // 1. Calculate the product of the current pair
        int term = nums1[i] * nums2[j];

        // 2. Option A: Take the current pair and STOP (treating this as the end of a subsequence)
        // This is crucial for handling cases where extending yields negative results.
        int takeAndStop = term;

        // 3. Option B: Take the current pair and CONTINUE matching remaining elements
        int takeAndExtend = term + solve(nums1, i + 1, nums2, j + 1);

        // 4. Option C: Skip current element of nums1 (move i forward)
        int skipI = solve(nums1, i + 1, nums2, j);

        // 5. Option D: Skip current element of nums2 (move j forward)
        int skipJ = solve(nums1, i, nums2, j + 1);

        // The result for this state is the maximum of all valid choices
        // Note: takeAndExtend will automatically be smaller than takeAndStop if
        // solve(i+1, j+1) hits the base case (returning very small negative).
        int result = Math.max(takeAndStop,
                Math.max(takeAndExtend,
                        Math.max(skipI, skipJ)));

        return memo[i][j] = result;
    }
}