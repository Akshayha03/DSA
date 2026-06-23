package Strings;
import java.util.*;
public class Determine_Same_Strings {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        boolean valid = Equal(a,b);
        if(valid) {
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }

    private static boolean Equal(String a, String b) {
        int l1 = a.length();
        int l2 = b.length();

        if(l1!=l2) return false;
        int[] ca = new int[26];
        int[] cb = new int[26];
        for(int i=0;i<l2;i++){
            char ch1 = a.charAt(i);
            char ch2 = b.charAt(i);
            int id1 = ch1-'a';
            int id2 = ch2-'a';
            ca[id1]++;
            cb[id2]++;
        }

        for(int i=0;i<26;i++){
            if(ca[i]!=0 && cb[i]!=0) continue;
            if(ca[i]==0 && cb[i]==0) continue;

            return false;
        }
        Arrays.sort(ca);
        Arrays.sort(cb);
        boolean response = Arrays.equals(ca, cb) ? true : false;
        return response;
    }
}
