package Greedy;

import java.util.*;

public class Lemon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        boolean response = valid(a);
        System.out.println(response);
    }

    private static boolean valid(int[] bills) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = bills.length;
        for (int i = 0; i < n; i++) {
            int c = bills[i] - 5;
            if (c == 0) {
                map.put(bills[i], map.getOrDefault(bills[i],0)+1);
                continue;
            }
            if (map.containsKey(c)) {
                map.put(c, map.get(c) - 1);
            } else {
                int val = map.getOrDefault(5, 0);
                if (val > 0) {
                    c = c - 5;
                    map.put(5, map.get(5) - 1);
                    if (map.containsKey(c) && map.get(c)!=0) {
                        map.put(c, map.get(c) - 1);
                    } else {
                          return false;
                    }
                } else {
                    return false;
                }
            }
            map.put(bills[i], map.getOrDefault(bills[i],0)+1);
        }
        return true;
    }
}