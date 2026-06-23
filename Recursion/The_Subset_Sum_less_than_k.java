package Recursion;
import java.util.*;
public class The_Subset_Sum_less_than_k {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 4;
        int[] a = new int[n];
        int sum = 2;
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int count = valid(a,0,0,sum,n);
        System.out.println(count);
    }

    private static int valid(int[] a,int i, int csum, int sum,int n) {
        if(i==n){
            if(csum == sum) {
                return 1;
            }else{
                return 0;
            }
        }

        int p = valid(a,i+1, csum+a[i], sum, n);
        int q = valid(a,i+1, csum, sum, n);
        return p+q;
    }
    
}
