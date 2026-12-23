import java.util.HashMap;

public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        if (s == null) {
            throw new IllegalArgumentException("s must not be null");
        }

        int left = 0;
        int ans = 0;
        int index = 0;
        HashMap<Integer, Integer> lastSeen = new HashMap<>();

        for (int offset = 0; offset < s.length(); index++) {
            int codePoint = s.codePointAt(offset);
            Integer previous = lastSeen.put(codePoint, index);
            if (previous != null && previous >= left) {
                left = previous + 1;
            }
            ans = Math.max(ans, index - left + 1);
            offset += Character.charCount(codePoint);
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println(lengthOfLongestSubstring(s)); // Output: 3
    }
}