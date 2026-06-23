package Strings;

import java.util.ArrayList;
import java.util.Scanner;

public class Rotation_Of_Another_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = "abcde";
        String b = "cdeab";

        if(a.length()!=b.length()) {
            System.out.println("False");
            return;
        }

        String rotate = "";
        for(int i=0;i<a.length();i++){
            rotate = Srotate(a,i);
            if(rotate.equals(b)){
                System.out.println("True");
                return;
            }
        }
        System.out.println("False");
    }

    private static String Srotate(String a, int i) {
        ArrayList<Character> list = new ArrayList<>();
        String z = "";
        int k=0;
        for (char c : a.toCharArray()) {
             list.add(c);
        }
        // for(int k=0;k<i;k++){
        //     char temp = a.charAt(k);
        //     list.remove(0);
        //     list.add(temp);
        // }
        while(k<i){
            char temp = a.charAt(k);
            list.remove(0);
            list.add(temp);
            k++;
        }
        StringBuilder sc = new StringBuilder();
        for(char c : list){
            sc.append(c);
        }
        z=sc.toString();
        return z;
    }
}
