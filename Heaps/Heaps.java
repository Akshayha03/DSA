package Heaps;
import java.util.*;
public class Heaps {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    PriorityQueue<Integer> minipre = new PriorityQueue<>();
    PriorityQueue<Integer> maxipre = new PriorityQueue<>(Collections.reverseOrder());
    int[] a = new int[n];
    int valid = 3;
    for(int i=0;i<n;i++)
    {
        a[i] = sc.nextInt();
    }

    for(int i=0;i<n;i++){
        minipre.add(a[i]);
        maxipre.add(a[i]);
        if(minipre.size()>valid) minipre.poll();
        if(maxipre.size()>valid) maxipre.poll();
    }

    System.out.println("Maximum element :" + minipre.peek() + "Minimum element :" + maxipre.peek());
  }    
}
