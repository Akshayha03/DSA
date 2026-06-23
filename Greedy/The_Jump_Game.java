package Greedy;

import java.util.*;

public class The_Jump_Game {
    public static void main(String[] args) {
        int[] a = {3,2,1,0,4};
        boolean response = valid(a);
        System.out.println(response);
    }

    private static boolean valid(int[] nums) {
        int n = nums.length;
        if(n==1) return true;
        int maxim = 0;
        for(int i=0;i<=n-1;i++){
            if(i > maxim) return false;
            int right = nums[i] + i;
            maxim = Math.max(maxim, right);
        }
        return true;
    }
}
