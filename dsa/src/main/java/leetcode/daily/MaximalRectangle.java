package leetcode.daily;

import java.util.*;

/**
 * =========================================================================================
 * PROBLEM SUITE: MONOTONIC STACKS & HISTOGRAMS
 * =========================================================================================
 * This solution builds upon three progressive sub-problems. Understanding the hierarchy
 * is crucial for solving the hard 2D variant.
 *
 * HIERARCHY:
 * 1. BASE: Nearest Smaller Element (Left & Right)
 * - Logic: Find the first element smaller than X to define boundaries.
 * - Tool: Monotonic Stack.
 *
 * 2. INTERMEDIATE: LC 84 - Largest Rectangle in Histogram
 * - Logic: For every bar, if we expand left and right, where do we stop?
 * - We stop at the "Nearest Smaller Element".
 * - Width = (Right_Index - Left_Index - 1).
 * - Area = Height * Width.
 *
 * 3. ADVANCED: LC 85 - Maximal Rectangle
 * - Logic: A 2D binary matrix is just many 1D Histograms stacked on top of each other.
 * - We compress the matrix row by row into a running histogram array.
 *
 * =========================================================================================
 * CRITICAL OBSERVATIONS FOR REVISION
 * =========================================================================================
 *
 * 1. THE "PSEUDO INDEX" CONCEPT:
 * - When looking for a smaller element to the LEFT, if none exists, the boundary is mathematically -1.
 * - When looking for a smaller element to the RIGHT, if none exists, the boundary is mathematically N (length).
 * - This ensures the width calculation (Right - Left - 1) works seamlessly even for edge cases.
 *
 * 2. 2D TO 1D REDUCTION:
 * - Row 0: [1 0 1 0 0] -> Histogram: [1 0 1 0 0] -> Solve LC 84
 * - Row 1: [1 0 1 1 1] -> Histogram: [2 0 2 1 1] -> Solve LC 84
 * - Row 2: [1 1 1 1 1] -> Histogram: [3 1 3 2 2] -> Solve LC 84
 * - Important: If we encounter a '0' in the matrix, the histogram height resets to 0 immediately
 * (because a rectangle cannot float in air over a 0).
 *
 * 3. COMPLEXITY:
 * - Time: O(Rows * Cols). We run the O(N) Histogram logic for every row.
 * - Space: O(Cols). We only store one 1D array representing the current histogram.
 * =========================================================================================
 */
public class MaximalRectangle {

    public static void main(String[] args) {
        MaximalRectangle solver = new MaximalRectangle();

        // Example 1
        char[][] matrix = {
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}
        };
        System.out.println("Maximal Rectangle Area: " + solver.maximalRectangle(matrix)); // Output: 6
    }

    /**
     * MAIN PROBLEM: LC 85 - Maximal Rectangle
     * Strategy:
     * 1. Create a 1D array `heights` to represent the histogram of the current row.
     * 2. Iterate through the matrix row by row.
     * 3. Update the `heights` array:
     * - If matrix[i][j] is '1', add 1 to height.
     * - If matrix[i][j] is '0', reset height to 0.
     * 4. Calculate Maximum Area Histogram (MAH) for this current `heights` array.
     */
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;

        int n = matrix.length;
        int m = matrix[0].length;

        // This array stores the accumulated heights of the "histogram"
        int[] histogramHeights = new int[m];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                // If the current cell is 0, the tower collapses (height becomes 0)
                // If it's 1, we add to the height from the previous row
                if (matrix[i][j] == '0') {
                    histogramHeights[j] = 0;
                } else {
                    histogramHeights[j] += 1;
                }
            }
            // SUB-PROBLEM 2: Calculate max area for this 1D histogram
            maxArea = Math.max(maxArea, largestRectangleArea(histogramHeights));
        }

        return maxArea;
    }

    /**
     * SUB-PROBLEM 2: LC 84 - Largest Rectangle in Histogram
     * Strategy:
     * Area = Height[i] * (RightBoundary - LeftBoundary - 1)
     */
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // Get boundaries using Monotonic Stacks
        int[] leftBoundaries = getNearestSmallerLeft(heights);
        int[] rightBoundaries = getNearestSmallerRight(heights);

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            // Formula: width = right - left - 1
            int width = rightBoundaries[i] - leftBoundaries[i] - 1;
            int area = width * heights[i];

            if (area > maxArea) {
                maxArea = area;
            }
        }
        return maxArea;
    }

    /**
     * SUB-PROBLEM 1 (Part A): Nearest Smaller to Left (NSL)
     * Returns the INDEX of the nearest smaller element to the left.
     * Pseudo-index if not found: -1
     */
    public int[] getNearestSmallerLeft(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int[] left = new int[n];
        int pseudoIndex = -1; // Boundary is virtually before the start of array

        for (int i = 0; i < n; i++) {
            // Remove elements that are greater or equal (we need smaller)
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                left[i] = pseudoIndex;
            } else {
                left[i] = st.peek();
            }

            st.push(i);
        }
        return left;
    }

    /**
     * SUB-PROBLEM 1 (Part B): Nearest Smaller to Right (NSR)
     * Returns the INDEX of the nearest smaller element to the right.
     * Pseudo-index if not found: n (length of array)
     */
    public int[] getNearestSmallerRight(int[] heights) {
        Stack<Integer> st = new Stack<>();
        int n = heights.length;
        int[] right = new int[n];
        int pseudoIndex = n; // Boundary is virtually after the end of array

        // Traverse from Right to Left
        for (int i = n - 1; i >= 0; i--) {
            // Remove elements that are greater or equal
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }

            if (st.isEmpty()) {
                right[i] = pseudoIndex;
            } else {
                right[i] = st.peek();
            }

            st.push(i);
        }
        return right;
    }
}