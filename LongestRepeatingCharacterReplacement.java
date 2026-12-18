public class LongestRepeatingCharacterReplacement {

    public static int characterReplacement(String s, int k) {
        if (s == null || k < 0) {
            throw new IllegalArgumentException("s must not be null and k must not be negative");
        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < 'A' || s.charAt(i) > 'Z') {
                throw new IllegalArgumentException("s must contain only uppercase English letters");
            }
        }

        int[] freq = new int[26];
        int i = 0, j = 0, ans = 0, maxFreq = 0;

        while (j < s.length()) {
            freq[s.charAt(j) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(j) - 'A']);

            if (j - i + 1 - maxFreq <= k) {
                ans = Math.max(ans, j - i + 1);
                j++;
            } else {
                freq[s.charAt(i) - 'A']--;
                i++;
                j++;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "ABAB";
        int k = 2;

        System.out.println(characterReplacement(s, k)); // Output: 4
    }
}