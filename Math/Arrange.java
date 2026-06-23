package Math;

import java.util.*;
public class Arrange {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int c = valid(n);
    System.out.println(c);
    }

    private static int valid(int n) {
        int l = 0;
        int in = 1;
        if(n==1) return 1;
        while(l<n){
            l+=in++;
        } 
        if(l%n == 0){
            return in-1;
        }else{
            int d = l - n;
            return in-2;
        }
    }
}