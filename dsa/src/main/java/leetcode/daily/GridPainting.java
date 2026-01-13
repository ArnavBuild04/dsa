package leetcode.daily;

import java.util.*;

/**
 * =========================================================================================
 * PROBLEM SUITE: GRID PAINTING (Profile Dynamic Programming)
 * =========================================================================================
 * 1. LC 1931: Painting a Grid With Three Different Colors (General Case: m x n)
 * 2. LC 1411: Number of Ways to Paint N x 3 Grid (Specific Case: 3 x n)
 *
 * *** CRITICAL OBSERVATIONS FOR REVISION ***
 *
 * 1. THE "PROFILE" CONCEPT:
 * Instead of filling the grid cell-by-cell (which is O(3^(m*n))), we fill it
 * column-by-column (or strip-by-strip). We view a whole column as a single "state".
 *
 * 2. STATE SPACE MATH (The 3 * 2^(m-1) Rule):
 * - The first cell in a column has 3 choices.
 * - Every subsequent cell in that column has 2 choices (must differ from top neighbor).
 * - Total valid patterns for a column of height m: 3 * 2^(m-1).
 * - For m=5, that's only 48 states. This makes the approach feasible.
 *
 * 3. THE SYMMETRY TRICK (LC 1411 vs LC 1931):
 * - A 3xN grid is mathematically identical to a Nx3 grid.
 * - LC 1411 asks for "Rows", but we can solve it as "Columns" by rotating the grid 90°.
 * - Adjacency rules (No Same Neighbors) are symmetric in all directions.
 *
 * 4. PERFORMANCE OPTIMIZATION (Orientation Matters):
 * - Complexity is dominated by the WIDTH (m) of the strip because of the 2^m term.
 * - Always orient the grid so the recursion happens over the LONGER dimension,
 * keeping the "profile" (strip width) as the SMALLER dimension.
 *
 * 5. REUSE:
 * - Logic for "Red, Green, Blue" is identical to "Red, Yellow, Green". The labels don't matter.
 * =========================================================================================
 */
public class GridPainting {

    // Global cache to store computed states
    // Structure: memo[remaining_columns][index_of_previous_column_pattern]
    private int[][] memo;
    private List<String> columnStates = new ArrayList<>();

    private final int MOD = 1_000_000_007;
    private final char[] COLORS = new char[]{'R', 'G', 'B'};

    public static void main(String[] args) {
        GridPainting solution = new GridPainting();

        System.out.println("--- LC 1931: General m x n Grid ---");
        // Case 1: 1x1 Grid (Output: 3)
        System.out.println("m=1, n=1 -> " + solution.colorTheGrid(1, 1));

        // Case 2: 1x2 Grid (Output: 6)
        System.out.println("m=1, n=2 -> " + solution.colorTheGrid(1, 2));

        // Case 3: 5x5 Grid (Output: 580986)
        System.out.println("m=5, n=5 -> " + solution.colorTheGrid(5, 5));

        System.out.println("\n--- LC 1411: Specific 3 x N Grid ---");
        // Case 4: 3x1 Grid (Output: 12) - Effectively m=3, n=1
        System.out.println("N=1 (3x1) -> " + solution.numOfWays(1));
    }

    /**
     * LC 1931: Solves for any m x n grid.
     * * T.C: O(n * S * S * m) where S = 3 * 2^(m-1)
     * For m=5, S=48. This is roughly O(n * 2304 * 5) which is very fast.
     * S.C: O(n * S) for memoization.
     */
    public int colorTheGrid(int m, int n) {

        // OPTIMIZATION:
        // Profile DP complexity depends on 2^m. We MUST ensure m is the smaller dimension.
        // If m is large (e.g., 1000) and n is small (e.g., 5), rotate the grid.
        if (m > n) {
            return colorTheGrid(n, m);
        }


        // Step 1: Pre-compute all valid column patterns of height 'm'.
        // This ensures we never waste time considering invalid individual columns.
        columnStates.clear();
        generateColumns("", '#', 0, m);

        int numPatterns = columnStates.size();

        // Step 2: Initialize Memoization Table
        // We need to store [ColumnsRemaining][PreviousPatternIndex]
        memo = new int[n + 1][numPatterns];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        // Step 3: Iterate through all possible patterns for the FIRST column.
        // We act as if we are starting fresh (n columns remaining).
        int ans = 0;
        for (int i = 0; i < numPatterns; i++) {
            // We pass 'n-1' because we just picked the first column (i).
            ans = (ans + solve(i, n - 1, m)) % MOD;
        }

        return ans;
    }

    /**
     * LC 1411: Solves for N x 3 grid.
     * * Uses the Symmetry Observation:
     * Painting an N x 3 grid row-by-row is identical to painting a 3 x N grid column-by-column.
     * We just call our general solver with width m=3.
     */
    public int numOfWays(int n) {
        return colorTheGrid(3, n);
    }

    // =========================================================================
    // HELPER METHODS
    // =========================================================================

    /**
     * Recursive Backtracking to generate valid column strips.
     * Constraint Check: Vertical adjacency (prevColor != color).
     */
    private void generateColumns(String currentStr, char prevColor, int currentLen, int targetLen) {
        if (currentLen == targetLen) {
            columnStates.add(currentStr);
            return;
        }

        for (char color : COLORS) {
            if (prevColor == color) continue; // Skip invalid vertical neighbors
            generateColumns(currentStr + color, color, currentLen + 1, targetLen);
        }
    }

    /**
     * DP Transition Logic.
     * Determines how many ways to complete the grid given the 'prevColIdx' configuration.
     */
    private int solve(int prevColIdx, int remCols, int rows) {
        // Base Case: Successfully filled all columns
        if (remCols == 0) {
            return 1;
        }

        // Memoization Check
        if (memo[remCols][prevColIdx] != -1) {
            return memo[remCols][prevColIdx];
        }

        int totalWays = 0;
        String prevPattern = columnStates.get(prevColIdx);

        // Try to attach every possible valid column pattern next to the previous one
        for (int i = 0; i < columnStates.size(); i++) {
            String currPattern = columnStates.get(i);
            boolean valid = true;

            // Horizontal Constraint Check
            // Verify no two adjacent cells in the same row share a color
            for (int k = 0; k < rows; k++) {
                if (currPattern.charAt(k) == prevPattern.charAt(k)) {
                    valid = false;
                    break;
                }
            }

            // If compatible, move to the next column
            if (valid) {
                totalWays = (totalWays + solve(i, remCols - 1, rows)) % MOD;
            }
        }

        return memo[remCols][prevColIdx] = totalWays;
    }
}