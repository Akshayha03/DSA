package Strings;

import java.util.*;

public class Max_Min_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "aabcbaa";
        int ct = 0;
        for (int i = 0; i < str.length(); i++) {
            for (int j = i; j < str.length(); j++) {
                ct += CountOfPairs(str.substring(i, j+1));
                    System.out.println(str.charAt(i) + " " + str.charAt(j));
            }
        }
        //ct+=CountOfPairs(str.substring(0,str.length()));
        System.out.println(ct);
    }

    private static int CountOfPairs(String st) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < st.length(); i++) {
            map.put(st.charAt(i), map.getOrDefault(st.charAt(i), 0) + 1);
        } 
        if(map.isEmpty()) return 0;
            int maximum = Integer.MIN_VALUE;
            int minimum = Integer.MAX_VALUE;

            for (int c : map.values()) {
                if (c > maximum)
                    maximum = c;
                if (c < minimum)
                    minimum = c;
            }
            int response = maximum - minimum;
            return response;
    }
}
