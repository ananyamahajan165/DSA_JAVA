import java.util.*;
import java.util.Scanner;

public class CharacterFreq {
    static void charFrequency(String str) {
       HashMap<Character, Integer> map = new HashMap<>();
    for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);
        map.put(ch, map.getOrDefault(ch, 0) + 1);
    }
    for (Character key : map.keySet()) {
        System.out.println(key + " -> " + map.get(key));
        }
    }
 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine();

        charFrequency(str);
        sc.close();
}
}