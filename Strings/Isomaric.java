package Strings;

import java.util.*;

public class Isomaric {
    public static void main(String[] args) {
        String s = "paper";
        String t = "title";

        if (s.length() != t.length()) {
            System.out.println("Invalid");
            return;
        }

        HashMap<Character, Integer> sthing = new HashMap<>();
        HashMap<Character, Integer> tthing = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char sth = s.charAt(i);
            char th = t.charAt(i);
            if (sthing.containsKey(sth)) {
                if (!(sthing.get(sth).equals(tthing.get(th)))) {
                    System.out.println("Invalid");
                    return;
                }
            } else {
                if (tthing.containsKey(th)) {
                    System.out.println("Invalid");
                    return;
                }
                sthing.put(sth, i);
                tthing.put(th, i);
            }
        }
        System.out.println("Valid");
    }
}
