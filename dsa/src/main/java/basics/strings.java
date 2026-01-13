package basics;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class strings {

    public static void main(String[] args) {
        // Test String
        String s = "Arnav Anant";

        strings str = new strings();

        System.out.println("--- ANALYSIS ---");
        str.printASCII(s);
        str.countTypes(s);
        str.countVowels(s);

        System.out.println("\n--- MANIPULATION ---");
        str.reverseCase(s);
        str.insertChar(s, 'X', 2);
        str.removeChar(s, 2);

        System.out.println("\n--- SEARCH & LOGIC ---");
        str.generateAllSubstrings(s);
        str.firstAndLastIndexes(s);
        str.isPanagram(s);
        str.mostAndLeastOccurringCharacter(s);
        str.check2or3consecutive(s);
        str.checkIfConatins(s,"t");
        str.removeSpaces(s);
    }

    // 1. Print ASCII Values
    private void printASCII(String s) {
        for (char ch : s.toCharArray()) {
            System.out.println("ASCII for " + ch + " : " + (int) ch);
        }
    }

    // 2. Count Letters, Numbers, Special Chars
    private void countTypes(String s) {
        int nums = 0, letters = 0, specialchars = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isLetter(ch)) letters++;
            else if (Character.isDigit(ch)) nums++;
            else specialchars++;
        }
        System.out.println("Letters: " + letters + " | Numbers: " + nums + " | Special: " + specialchars);
    }

    // 3. Count Vowels vs Consonants
    private void countVowels(String s) {
        int vowels = 0, consonants = 0;
        // Logic: Convert to lowercase to simplify checking
        String lower = s.toLowerCase();

        for (char ch : lower.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) vowels++;
                else consonants++;
            }
        }
        System.out.println("Vowels: " + vowels + " | Consonants: " + consonants);
    }

    // 4. Reverse Case (Upper <-> Lower)
    private void reverseCase(String s) {
        StringBuilder sb = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (Character.isUpperCase(ch)) sb.append(Character.toLowerCase(ch));
            else if (Character.isLowerCase(ch)) sb.append(Character.toUpperCase(ch));
            else sb.append(ch); // Keep non-letters as is
        }
        System.out.println("Original: " + s + " | Reversed: " + sb.toString());
    }

    // 5. Insert Character at First, Last, and Kth
    private void insertChar(String s, char ch, int idx) {
        StringBuilder sb = new StringBuilder(s);

        // Insert at Kth (Check bounds carefully)
        if (idx >= 0 && idx <= sb.length()) {
            sb.insert(idx, ch);
        }

        // Insert at First and Last
        sb.insert(0, ch);
        sb.insert(sb.length(), ch);

        System.out.println("After Insertion: " + sb.toString());
    }

    // 6. Remove Character at First, Last, and Kth
    private void removeChar(String s, int idx) {
        StringBuilder sb = new StringBuilder(s);

        // Remove Kth (Must use < length, not <=)
        if (idx >= 0 && idx < sb.length()) {
            sb.deleteCharAt(idx);
        }

        // Remove First and Last (Check if string is not empty)
        if (sb.length() > 0) sb.deleteCharAt(0);
        if (sb.length() > 0) sb.deleteCharAt(sb.length() - 1);

        System.out.println("After Removal: " + sb.toString());
    }

    // 7. Generate All Substrings
    private void generateAllSubstrings(String s) {
        int length = s.length();
        System.out.println("Substrings for: " + s);
        for (int i = 0; i < length; i++) {
            // j starts at i+1 to avoid empty strings cause s.substring(x,x) is always an empty string
            for (int j = i + 1; j <= length; j++) {
                System.out.println(s.substring(i, j)); // IMPORTANT - i is inclusive and j is exclusive
            }
        }
    }

    // 8. First and Last Indices (Using Map)
    private void firstAndLastIndexes(String s) {
        Map<Character, List<Integer>> indexMap = new HashMap<>();
        for (char ch : s.toCharArray()) {
            if (!indexMap.containsKey(ch)) {
                ArrayList<Integer> temp = new ArrayList<>();
                temp.add(s.indexOf(ch));
                temp.add(s.lastIndexOf(ch));
                indexMap.put(ch, temp);
            }
        }

        System.out.println("First and Last Indices: " + indexMap);
    }

    // 9. Check Pangram (A-Z)
    private void isPanagram(String s) {
        // Fix: Must convert to lowercase to match 'a'-'z'
        String lower = s.toLowerCase();

        for (char ch = 'a'; ch <= 'z'; ch++) {
            if (lower.indexOf(ch) == -1) {
                System.out.println("Result: Not a Pangram (Missing '" + ch + "')");
                return;
            }
        }

        System.out.println("Result: It IS a Pangram");
    }

    // 10. Most and Least Occurring Character
    private void mostAndLeastOccurringCharacter(String s) {
        int[] freq = new int[256];

        // Loop 1: Fill Frequency Array completely
        for (char ch : s.toCharArray()) {
            freq[ch]++;
        }

        int maxF = -1;
        char maxC = ' ';
        int minF = Integer.MAX_VALUE;
        char minC = ' ';

        // Loop 2: Scan to find Min/Max
        // Fix: Using two loops ensures we know the final counts before comparing
        for (char ch : s.toCharArray()) {
            if (freq[ch] > maxF) {
                maxF = freq[ch];
                maxC = ch;
            }
            // Check > 0 to ignore non-existent characters
            if (freq[ch] < minF && freq[ch] > 0) {
                minF = freq[ch];
                minC = ch;
            }
        }
        System.out.println("Most Occurring: " + maxC + " (" + maxF + ") | Least Occurring: " + minC + " (" + minF + ")");
    }

    // 11. Check Consecutive Characters
    private void check2or3consecutive(String s) {
        boolean twoConsecutive = false, threeConsecutive = false;

        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                twoConsecutive = true;
                // Check bounds for 3rd char
                if (i + 2 < s.length() && s.charAt(i) == s.charAt(i + 2)) {
                    threeConsecutive = true;
                }
            }
        }

        // Priority Logic: Check 3 before 2
        if (threeConsecutive) System.out.println("Result: 3 Consecutive Found");
        else if (twoConsecutive) System.out.println("Result: 2 Consecutive Found");
        else System.out.println("Result: No Consecutive Found");
    }

    private void checkIfConatins(String s , String x){
        if(s.contains(x)) System.out.println("The string : " + s + " contains : " + x + " at the index " + s.indexOf(x));
        else System.out.println("The string : " + s + " does not contains : " + x);
    }

    private void removeSpaces(String s){
        if(s == null || s.trim().length() == 0) System.out.println("Empty or null string");

        String trimmedString = s.trim().replaceAll("\\s+","");
        System.out.println("Trimmed string : " + trimmedString);
    }
}