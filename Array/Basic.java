package Array;

import java.util.*;

public class Basic {
    public static void main(String[] args) {
        String s = "aaaabaaa";
        int k = 2;
        int response = valid(s, k);
        System.out.println(response);
    }

    private static int valid(String s, int k) {
       if (s == null || s.length() == 0) return 0;

        HashMap<Character, Integer> map = new HashMap<>();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (i == 0 || ch != s.charAt(i - 1)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }
        int count = 0;
        for (int frequency : map.values()) {
            if (frequency == k) {
                count++;
            }
        }
        return count;
    }
}