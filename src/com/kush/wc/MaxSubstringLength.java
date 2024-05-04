package com.kush.wc;
import java.util.HashMap;
import java.util.Map;

public class MaxSubstringLength {
    public static int maxSubstringLength(String s, int k) {
        int n = s.length();
        int left = 0, right = 0, maxLength = 0;
        Map<Character, Integer> charCount = new HashMap<>();

        while (right < n) {
            char c = s.charAt(right);
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
            while (charCount.size() > k) {
                char leftChar = s.charAt(left);
                charCount.put(leftChar, charCount.get(leftChar) - 1);
                if (charCount.get(leftChar) == 0) {
                    charCount.remove(leftChar);
                }
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
            right++;
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String s = "abcdd";
        int k = 2;
        int maxLength = maxSubstringLength(s, k);
        System.out.println("Maximum length of substring with at most " + k + " distinct characters: " + maxLength);
    }
}
