package Heaps;

import java.util.TreeMap;

public class Forming_Groups {
      public static void main(String[] args) {
        int[] hand = {1,2,3,6,2,3,4,7,8};
        int groupSize = 3;

        System.out.println(isPossible(hand, groupSize));
    }

      private static boolean isPossible(int[] hand, int groupSize) {
         int n = hand.length;
        
        if (n % groupSize != 0) return false;

        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int num : hand) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        while (!map.isEmpty()) {
            int first = map.firstKey();
            for (int i = 0; i < groupSize; i++) {
                int curr = first + i;

                if (!map.containsKey(curr)) return false;

                map.put(curr, map.get(curr) - 1);

                if (map.get(curr) == 0) {
                    map.remove(curr);
                }
            }
        }
        return true;
      }
}
