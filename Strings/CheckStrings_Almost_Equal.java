package Strings;
import java.util.*;
public class CheckStrings_Almost_Equal {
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
        int[] af = new int[26];
        int[] bf = new int[26];

        for(char i=0;i<a.length();i++){
             char ch = a.charAt(i);
             af[ch - 'a']++;
        }
        for(char ch=0;ch<b.length();ch++){
             char i = b.charAt(ch);
             bf[i - 'a']++;
        }
        System.out.println(Arrays.toString(af));
        System.out.println(Arrays.toString(bf));
        for(int f=0;f<26;f++){
            int minus = Math.abs(af[f] - bf[f]);
            if(minus>3){
             return false;
            }
        }
        return true;
    }
}
