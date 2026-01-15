package leetcode.daily;

import java.util.*;

/**
 * =========================================================================================
 * PROBLEM: LC 3453 – Separate Squares I
 * =========================================================================================
 *
 * You are given multiple axis-aligned squares.
 * Find the MINIMUM y-coordinate of a horizontal line such that:
 *
 * (Total area of squares BELOW the line)
 * = (Total area of squares ABOVE the line)
 *
 * IMPORTANT:
 * - Squares may overlap (overlaps are counted multiple times).
 * - Answer is a REAL NUMBER.
 * - Answers within 1e-5 precision are accepted.
 *
 * =========================================================================================
 * *** CRITICAL OBSERVATIONS FOR REVISION ***
 * =========================================================================================
 *
 * 1. "EQUAL SPLIT" ⇒ BINARY SEARCH ON ANSWER
 * ---------------------------------------------------------
 * If we draw a line at y=K:
 * - As K increases, the area BELOW the line STRICTLY increases (or stays same).
 * - As K increases, the area ABOVE the line STRICTLY decreases.
 *
 * This monotonicity is the signature of Binary Search.
 * We are not searching for an index; we are searching for a geometric coordinate `y`.
 *
 * 2. CONTINUOUS SEARCH SPACE (REAL NUMBERS)
 * ---------------------------------------------------------
 * Unlike standard binary search on arrays (int mid), here `mid` is a double.
 * - Loop Condition: `while (high - low > epsilon)`
 * - Epsilon: 1e-7 (tighter than 1e-5 to avoid boundary errors).
 * - Update: `high = mid` or `low = mid` (no `mid + 1` logic).
 *
 * 3. GEOMETRY: CLAMPING INTERSECTIONS
 * ---------------------------------------------------------
 * To calculate how much of a square `[y, y+l]` is below a line `cutY`:
 *
 * Height Below = Math.min(cutY, topY) - bottomY
 *
 * We must clamp this value between [0, l] to handle cases where the
 * square is fully above or fully below.
 *
 * Contribution = width * Math.max(0, Math.min(cutY, topY) - bottomY)
 *
 * 4. NUMERIC STABILITY & OVERFLOW
 * ---------------------------------------------------------
 * - Input `l` is int, but `l * l` can be 10^18.
 * - ALWAYS cast to `double` or `long` BEFORE squaring.
 * - `totalArea` must be `double` to handle partial divisions.
 *
 * 5. SEARCH BOUNDS
 * ---------------------------------------------------------
 * - Low: Minimum y-coordinate among all squares.
 * - High: Maximum (y + l) coordinate among all squares.
 *
 * =========================================================================================
 * FINAL TAKEAWAY (REUSABLE PATTERN)
 * =========================================================================================
 *
 * Whenever you see:
 * - "Find a value X such that Metric(X) == Target"
 * - "Metric(X) is monotonic"
 * - "Precision tolerance (10^-5)"
 *
 * THINK:
 * 👉 Binary Search on Answer (Real Numbers)
 * 👉 Iterate for fixed times (e.g., 60-100) OR until epsilon diff.
 *
 * =========================================================================================
 */
public class SeparateSquares {

    public static void main(String[] args) {
        SeparateSquares solution = new SeparateSquares();

        System.out.println("--- LC 3453: Separate Squares I ---");

        // Example 1
        // Squares: [0,0,1], [2,2,1]
        // Total Area = 1*1 + 1*1 = 2. Half = 1.
        // Gap between y=1 and y=2. Any line in [1,2] works. Min is 1.0.
        int[][] squares1 = {{0, 0, 1}, {2, 2, 1}};
        System.out.printf("Ex 1 Output: %.5f (Expected: 1.00000)\n", solution.separateSquares(squares1));

        // Example 2
        // Squares: [0,0,2], [1,1,1]
        // Square A: y[0, 2], x[0, 2], Area 4
        // Square B: y[1, 2], x[1, 2], Area 1
        // Total Area = 5. Target Below = 2.5.
        int[][] squares2 = {{0, 0, 2}, {1, 1, 1}};
        System.out.printf("Ex 2 Output: %.5f (Expected: 1.16667)\n", solution.separateSquares(squares2));
    }

    /**
     * Finds the minimum Y coordinate that splits the total area in half.
     * T.C: O(N * log(Range / Epsilon)) -> N squares, log(2*10^9 / 1e-7) ≈ 60 iterations.
     * S.C: O(1)
     */
    public double separateSquares(int[][] squares) {
        double totalArea = 0.0;
        double minY = 2e9; // Initialize with value larger than max possible coordinate
        double maxY = 0.0;

        // 1. Pre-calculate Total Area and Search Bounds
        for (int[] sq : squares) {
            double y = sq[1];
            double l = sq[2]; // Promote to double immediately to avoid int overflow

            totalArea += (l * l);
            minY = Math.min(minY, y);
            maxY = Math.max(maxY, y + l);
        }

        // 2. Binary Search for the Answer
        double low = minY;
        double high = maxY;
        double targetArea = totalArea / 2.0;

        // Run until the interval is small enough (1e-7 for safety)
        // Alternatively, running a fixed loop of 100 iterations is also a standard competitive programming trick.
        while (high - low > 1e-7) {
            double mid = low + (high - low) / 2.0;

            if (getAreaBelow(squares, mid) >= targetArea) {
                // We have enough (or too much) area below.
                // The split line could be here or lower.
                // Try to minimize Y -> move high down.
                high = mid;
            } else {
                // Not enough area below.
                // We must move the line up to capture more area.
                low = mid;
            }
        }

        // Return 'high' or 'low' (they are virtually identical)
        return high;
    }

    /**
     * Helper to calculate the total area of squares strictly BELOW the line `y`.
     * Uses clamping logic to handle partial intersections cleanly.
     */
    private double getAreaBelow(int[][] squares, double cutY) {
        double currentArea = 0.0;

        for (int[] sq : squares) {
            double bottomY = sq[1];
            double l = sq[2];
            double topY = bottomY + l;

            // Math.min(cutY, topY) -> The effective top of the square *below the cut*.
            // Subtract bottomY -> The height of the portion below the cut.
            // Math.max(0, ...) -> Ensures we don't add negative area if square is fully above cutY.
            double heightBelow = Math.max(0.0, Math.min(cutY, topY) - bottomY);

            currentArea += (heightBelow * l);
        }

        return currentArea;
    }
}