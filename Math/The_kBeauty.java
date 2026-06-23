package Math;

import java.util.*;
public class The_kBeauty {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int k = 2;
    int c = valid(n,k);
    System.out.println(c);
    }

    private static int valid(int num, int k) {
        int i = 0;
        int j = 1;
        String s = Integer.toString(num);
        int c=0;
        while(i<=s.length() && j<=s.length()){
            int le = j-i;
            if(le == k){
                int a = Integer.parseInt(s.substring(i, j));
                if(a!=0){
                if(num%a==0) c++;
                }
            }else if(le > k){
                i++;
                int b = Integer.parseInt(s.substring(i, j));
                if(b!=0){
                if(num%b==0) c++;
                }
            }
            j++;
        }
        return c;
    }
    
}
