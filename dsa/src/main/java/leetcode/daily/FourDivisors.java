package leetcode.daily;

import java.util.Arrays;

/**
 * =========================================================================================
 * PROBLEM SUITE: MATHEMATICAL OPTIMIZATIONS (Divisors & Primes)
 * =========================================================================================
 * 1. LC 1390: Four Divisors
 *
 * *** CRITICAL OBSERVATIONS FOR REVISION ***
 *
 * 1. BRUTE FORCE vs. SQRT DECOMPOSITION:
 * - A brute force check from 1 to N takes O(N). For 10^4 numbers up to 10^5,
 * total ops ~ 10^9 -> TLE (Time Limit Exceeded).
 * - Optimization: Divisors always come in pairs. If 'i' divides 'n', then 'n/i'
 * also divides 'n'. We only need to iterate up to sqrt(n).
 * - New Complexity: O(N * sqrt(V)). For V=10^5, sqrt(V)~316.
 * Total ops ~ 3.16 * 10^6 -> PASS.
 *
 * 2. HANDLING PERFECT SQUARES:
 * - When i * i == n (e.g., 5 * 5 = 25), the divisors 'i' and 'n/i' are the same number.
 * - We must count this as only ONE divisor, not two.
 *
 * 3. EARLY EXIT OPTIMIZATION:
 * - The problem asks specifically for numbers with EXACTLY 4 divisors.
 * - If at any point inside the loop count > 4, we can immediately return 0.
 * - This prunes the search for highly composite numbers (like 12, 24, 36, etc.).
 *
 * 4. WHAT KIND OF NUMBERS HAVE EXACTLY 4 DIVISORS?
 * - Case A: The product of two distinct prime numbers (p * q).
 * Divisors: 1, p, q, p*q.
 * - Case B: A prime number cubed (p^3).
 * Divisors: 1, p, p^2, p^3.
 * (Note: This math insight isn't strictly needed if using the sqrt approach,
 * but it's good for understanding the underlying theory).
 * =========================================================================================
 */
public class FourDivisors {

    public static void main(String[] args) {
        FourDivisors solution = new FourDivisors();

        // Case 1: Mixed numbers
        // 21 -> 1, 3, 7, 21 (Count: 4, Sum: 32) -> Valid
        // 4  -> 1, 2, 4 (Count: 3) -> Invalid
        // 7  -> 1, 7 (Count: 2) -> Invalid
        int[] input1 = {21, 4, 7};
        System.out.println("Input: " + Arrays.toString(input1) + " -> Output: " + solution.sumFourDivisors(input1));

        // Case 2: Multiples of same number
        // Both are 21, so we sum the result twice (32 + 32 = 64)
        int[] input2 = {21, 21};
        System.out.println("Input: " + Arrays.toString(input2) + " -> Output: " + solution.sumFourDivisors(input2));

        // Case 3: Primes and small composites
        // 1(1), 2(2), 3(2), 4(3), 5(2) -> None have exactly 4 divisors.
        int[] input3 = {1, 2, 3, 4, 5};
        System.out.println("Input: " + Arrays.toString(input3) + " -> Output: " + solution.sumFourDivisors(input3));
    }

    /**
     * Solves LC 1390: Four Divisors.
     *
     * Strategy:
     * Iterate through each number and compute its divisors using the Sqrt(N) method.
     * Maintain a running sum of valid answers.
     *
     * T.C: O(N * sqrt(M)), where N = nums.length, M = max(nums[i]).
     * S.C: O(1)
     */
    public int sumFourDivisors(int[] nums) {
        int totalSum = 0;

        for (int num : nums) {
            totalSum += getSumIfFourDivisors(num);
        }

        return totalSum;
    }

    /**
     * Helper Method: Calculates the sum of divisors for 'n'.
     * Returns the sum ONLY IF the count of divisors is exactly 4.
     * Otherwise, returns 0.
     */
    private int getSumIfFourDivisors(int n) {
        int sum = 0;
        int count = 0;

        // OPTIMIZATION: Iterate only up to sqrt(n)
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                // Found a divisor 'i'

                // Check for Perfect Square (e.g., 25 has divisor 5)
                if (i * i == n) {
                    count++;       // Count 'i' once
                    sum += i;
                } else {
                    // Standard pair (e.g., for 21: pairs are (1,21) and (3,7))
                    count += 2;    // Count both 'i' and 'n/i'
                    sum += (i + (n / i));
                }
            }

            // Early Exit: If we exceed 4 divisors, this number is invalid.
            // Returning 0 immediately saves processing time.
            if (count > 4) {
                return 0;
            }
        }

        // Final check: Did we find exactly 4?
        return (count == 4) ? sum : 0;
    }
}
