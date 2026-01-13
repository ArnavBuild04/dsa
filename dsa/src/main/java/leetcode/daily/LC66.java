package leetcode.daily;
import java.util.Arrays;

public class LC66 {

    public static void main(String[] args) {
        LC66 solution = new LC66();

        // Case 1: Simple Increment (End is not 9)
        int[] input1 = {1, 2, 3};
        System.out.println("Input: [1, 2, 3] -> Output: " + Arrays.toString(solution.plusOne(input1)));

        // Case 2: Carry Over (End is 9)
        int[] input2 = {1, 2, 9};
        System.out.println("Input: [1, 2, 9] -> Output: " + Arrays.toString(solution.plusOne(input2)));

        // Case 3: All 9s (Array resizing needed)
        int[] input3 = {9, 9, 9};
        System.out.println("Input: [9, 9, 9] -> Output: " + Arrays.toString(solution.plusOne(input3)));
    }

    /**
     * Solves the "Plus One" problem.
     * Strategy: School Addition logic (Right to Left).
     *
     * Why not convert to int/long?
     * Because the array length can be 100 digits long!
     * Converting it to a number would crash the program (Integer Overflow).
     */
    public int[] plusOne(int[] digits) {

        // Loop backwards: Start from the last digit (the ones place)
        for (int i = digits.length - 1; i >= 0; i--) {

            // Case A: The current digit is NOT 9 (e.g., 0-8)
            // This is the easy case. We just add 1 and we are done.
            if (digits[i] < 9) {
                digits[i]++;
                return digits; // Return immediately, no need to check other digits
            }

            // Case B: The current digit IS 9
            // We cannot just add 1 because 9 + 1 = 10.
            // So, we set this digit to 0 and loop again to "carry over" the 1 to the left.
            digits[i] = 0;
        }

        // Case C: The "All Nines" Case (e.g., [9, 9, 9])
        // If the code reaches here, it means the loop finished without returning.
        // This only happens if EVERY digit was a 9 and turned into a 0.
        // Current state of 'digits' is [0, 0, 0].
        // We need to resize the array to hold one extra digit (1000).

        int[] result = new int[digits.length + 1];
        result[0] = 1;

        // Note: In Java, the rest of the new array is automatically filled with 0s.
        // So result is now [1, 0, 0, 0].

        return result;
    }
}
