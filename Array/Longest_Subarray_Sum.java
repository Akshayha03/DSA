package Array;

import java.util.*;

public class Longest_Subarray_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 6;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int k = 3;
        int prefix = 0;
        int leng = 0;
        int maxwell = Integer.MIN_VALUE;
        HashMap<Integer,Integer> mHashMap = new HashMap<>();
        for(int i=0;i<n;i++){
            prefix = prefix + a[i];
            if(prefix == k){
                leng = i + 1;
            }else{
                int check = prefix - k;
                if(mHashMap.containsKey(check)){
                    int v = mHashMap.get(check);
                    leng = i - v;
                }
            }
            maxwell = Math.max(maxwell, leng);
            mHashMap.put(prefix,i);
        }
        System.out.println(maxwell);                            
    }
}