package Strings;
import java.util.*;
public class Reverse_Word {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    int spaces = space(s);
    String[] a = new String[spaces];
    String k = "";
    int index = 0;
    String temp = "";
    for(int c=0;c<s.length();c++){
        if(s.charAt(c) == ' '){
            if(!temp.isEmpty()){
            a[index++]=temp;
            temp = "";
        }
        }else{
            temp+=s.charAt(c);
        }
    }
    if(!temp.isEmpty()){
    a[index] = temp;
    }
    for(int i=a.length-1;i>=0;i--){
        k+=a[i]+" ";
    }
    System.out.print(k.trim());
    }
    private static int space(String s){
        int c = 1;
        for(int i=0 ; i<s.length();i++){
        if(s.charAt(i) == ' '){
            c++;
        }
    }
    return c;
    }
}
