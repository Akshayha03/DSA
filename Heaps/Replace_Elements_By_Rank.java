package Heaps;

import java.util.*;
public class Replace_Elements_By_Rank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PriorityQueue<Integer> minipre = new PriorityQueue<>();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> hashMap = new HashMap<>();
        int c = 1;
        for (int num : a) {
            minipre.add(num);
        }
        while(!minipre.isEmpty()){
            int x = minipre.poll();
            if(!hashMap.containsKey(x)){
                hashMap.put(x, c++);
            }
        }

        for(int i=0;i<n;i++){
            a[i] = hashMap.get(a[i]);
        }
        System.out.println(Arrays.toString(a));
    }
}
