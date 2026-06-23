package Math;

import java.util.*;

public class Top_Kfrequent {
    public static void main(String[] args) {
        int[] a = { 1, 11, 12, 18 };
        int k = 1;
        HashMap<Integer, Integer> freqMap = new HashMap<>();
        for (int num : a) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(freqMap.entrySet());

        list.sort(Comparator
                .comparingInt(Map.Entry<Integer, Integer>::getValue)
                .thenComparing(Map.Entry<Integer, Integer>::getKey));

        for (int i = list.size() - 1; i >= list.size()-k; i--) {
            Map.Entry<Integer, Integer> entry = list.get(i);
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
