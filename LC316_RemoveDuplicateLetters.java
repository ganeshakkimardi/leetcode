package practise.leetCode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class LC316_RemoveDuplicateLetters {
    public static void main(String[] args) {
        String s = "bcabc";
        System.out.println(removeDuplicateLetters(s));
    }
    public static String removeDuplicateLetters(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), 1);
        }
        StringBuilder sb = new StringBuilder();
        for (Character ch : map.keySet()) {
            sb.append(ch);
        }
        return sb.toString();
    }

}
