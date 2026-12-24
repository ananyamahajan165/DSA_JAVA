public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {

        if (s == null || t == null) {
            return false;
        }

        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char sChar = Character.toLowerCase(s.charAt(i));
            char tChar = Character.toLowerCase(t.charAt(i));
            if (sChar < 'a' || sChar > 'z' || tChar < 'a' || tChar > 'z') {
                return false;
            }
            freq[sChar - 'a']++;
            freq[tChar - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String s1 = "anagram";
        String t1 = "nagaram";

        String s2 = "rat";
        String t2 = "car";

        System.out.println(isAnagram(s1, t1)); // true
        System.out.println(isAnagram(s2, t2)); // false
    }
}