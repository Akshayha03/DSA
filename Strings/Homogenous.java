package Strings;

import java.util.*;
public class Homogenous{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        // String b = sc.nextLine();
        int count = Homo_count(a);
        System.out.println(count);
    }

    private static int Homo_count(String a) {
        long count = 1;
        long ln = 1;
        for(int i=1;i<a.length();i++){
            if(a.charAt(i-1) == a.charAt(i)){
                ln++;
            }else{
                ln = 1;
            } 
            count = (count + ln) % 1000000007;
        }
        return (int)count;
    }
}