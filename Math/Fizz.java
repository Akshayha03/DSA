package Math;

import java.util.*;

public class Fizz {
    public static void main(String[] args) {
        int n = 5;
        ArrayList<String> li = new ArrayList<>();
        li = (ArrayList<String>) fb(n);
        System.out.println(li);
    }

    private static List<String> fb(int n) {
        ArrayList<String> li = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                li.add("FizzBuzz");
            } else if (i % 3 == 0) {
                li.add("Fizz");
            } else if (i % 5 == 0) {
                li.add("Buzz");
            } else {
                li.add(Integer.toString(i));
            }
        }
        return li;
    }
}