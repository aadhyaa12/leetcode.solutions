class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            // Case 1: Odd-length palindrome (center is a single character, e.g., "aba")
            int len1 = expandAroundCenter(s, i, i);
            // Case 2: Even-length palindrome (center is between two characters, e.g., "bb")
            int len2 = expandAroundCenter(s, i, i + 1);
            
            int len = Math.max(len1, len2);

            // If we found a longer palindrome, update the start and end indices
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }

        // substring's end index is exclusive, so use end + 1
        return s.substring(start, end + 1);
    }

    private int expandAroundCenter(String s, int left, int right) {
        // Expand outward as long as we are in bounds and characters match
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Return the length of the palindrome found
        // Note: (right - 1) - (left + 1) + 1 simplifies to right - left - 1
        return right - left - 1;
    }
}