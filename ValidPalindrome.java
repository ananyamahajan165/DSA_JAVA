public class ValidPalindrome {
    public boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }
        int left = 0;
        int right = s.length();
        while (left < right) {
            int leftCodePoint = s.codePointAt(left);
            if (!Character.isLetterOrDigit(leftCodePoint)) {
                left += Character.charCount(leftCodePoint);
                continue;
            }

            int rightCodePoint = s.codePointBefore(right);
            if (!Character.isLetterOrDigit(rightCodePoint)) {
                right -= Character.charCount(rightCodePoint);
                continue;
            }

            if (Character.toLowerCase(leftCodePoint) != Character.toLowerCase(rightCodePoint)) {
                return false;
            }

            left += Character.charCount(leftCodePoint);
            right -= Character.charCount(rightCodePoint);
        }
        return true;
    }
}

