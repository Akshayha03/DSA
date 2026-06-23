package Strings;

import java.util.*;

public class B_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        boolean valid = Equal(a, b);
         if (valid) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }
    }  

    private static boolean Equal(String s, String goal) {
        int c=0;
        HashMap<Character, Integer> box = new HashMap<>();
        if(s.length()!=goal.length()) return false;
        for (int ch = 0; ch < goal.length(); ch++) {
            box.put(goal.charAt(ch), ch);
        }
        int in = 0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)!=goal.charAt(i)) {
                in = i;
                break;
            }
        }
        for (int i=in; i < s.length()-1; i++) {
            char ch = s.charAt(i);
            if(box.containsKey(ch)){
                int indexA = box.get(ch);
                if (indexA != i) {
                    s = Swap(s, indexA, i);
                    c++;
                    if(c==1) break;
                }
            }else{
                return false;
            }
            if(i==s.length()-2 && c==0){
                s = Swap(s, i, i+1);
            }
        }
        if(s.equals(goal)){
            return true;
        }else{
            return false;
        }
    }

    private static String Swap(String temp, int indexA, int i) {
        char[] a = temp.toCharArray();
        char ch = a[i]; 
        a[i] = a[indexA];
        a[indexA] = ch;
        return new String(a);
    }
}
