import java.util.HashSet;
import java.util.Set;
public class IsIsogram {
    static boolean isIsogram(String str) {
        if (str == null) {
            throw new IllegalArgumentException("str must not be null");
        }

        Set<Integer> seen = new HashSet<>();

        for (int offset = 0; offset < str.length();) {
            int codePoint = Character.toLowerCase(str.codePointAt(offset));
            if (Character.isLetter(codePoint) && !seen.add(codePoint)) {
                return false;
            }
            offset += Character.charCount(codePoint);
        }

        return true;
}
}
