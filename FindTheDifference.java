public class FindTheDifference {
    public char findTheDifference(String s, String t) {
        if (s == null || t == null || t.length() != s.length() + 1) {
            throw new IllegalArgumentException("t must contain exactly one more character than s");
        }

        int freq[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException("Inputs must contain only lowercase English letters");
            }
            freq[ch-'a']++;
        }
        char extra = 0;
        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if (ch < 'a' || ch > 'z') {
                throw new IllegalArgumentException("Inputs must contain only lowercase English letters");
            }
            freq[ch-'a']--;
            if (freq[ch - 'a'] < 0) {
                if (extra != 0) {
                    throw new IllegalArgumentException("t must contain all characters from s plus one extra");
                }
                extra = ch;
            }
        }
        return extra;
    }
}