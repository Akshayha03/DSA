package Recursion;

import java.util.*;

public class Kth_Symbol_Grammer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int response = valid(n, k);
        System.out.println(response);
    }

    private static int valid(int n, int k) {
    int total = (int) Math.pow(2, n-1);
    int divide = total/2;
    int x = 0;
    if(n==1 && k==1) return 0;
    if(k<= divide){
        x = valid(n-1,k);
    }else{
         x =  1-valid(n-1, k-divide);
    }
    return x;
    }
}
