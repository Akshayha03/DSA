package Sliding_Window;

import java.util.Scanner;
public class Max_Concecutive_Digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int outcome = response(a,k);
        System.out.println(outcome);
    }

    private static int response(int[] nums,int k) {
        int n = nums.length;
        int i=0;
        int j=0;
        int zr = 0;
        int maxwell = Integer.MIN_VALUE;
        while(j<n){
            if(nums[j]==0){
                zr++;
            }
            while(zr>k){
              maxwell = Math.max(maxwell, j-i);
              if(nums[i] == 0) zr--;
              i++;
            }
            if((j==n-1 && zr <= k) || (j==n-1 && zr == 0)){
                maxwell = Math.max(maxwell, j-i+1);
            }
            j++;
        }
        return maxwell;
    }
}