package Recursion;
import java.util.*;
public class Jump_game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 4;
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int l = valid(a,n);
        System.out.println(l);
    }

    private static int valid(int[] nums,int n) {
     return recursive(nums,0,0);
    }

    private static int recursive(int[] nums, int i, int jumps) {
        int n = nums.length;
        if(i>=n-1) return jumps;
        if(nums[i]==0) return Integer.MAX_VALUE;
        int minimum = Integer.MAX_VALUE;
        for(int id = 1 ; id<nums[i] ; id++){
            minimum = Math.min(minimum, recursive(nums, id+i, jumps+1));
        }
        return minimum;
    }
}