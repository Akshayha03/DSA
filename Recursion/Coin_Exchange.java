package Recursion;

import java.util.*;

public class Coin_Exchange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();                                                             
        int tar = 6;
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int response = valid(a,n,tar);
        System.out.println(response);
    }
    
    private static int valid(int[] a, int n,int tar) {
        int k = turn(a,0,0,tar,0);
        if(k==Integer.MAX_VALUE){
            return -1;
        } else {
            return k;
        }
    }
    
    private static int turn(int[] nums, int i,int sum,int tar, int s) {
        if(sum==tar){
            return s;
        }
        if(sum > tar || i>=nums.length) return Integer.MAX_VALUE;
        int in = turn(nums,i, sum+nums[i], tar, s+1);
        int ex = turn(nums,i+1, sum, tar, s);
        
        return Math.min(in, ex);
    }
}
