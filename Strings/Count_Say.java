package Strings;
import java.util.*;
public class Count_Say {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 4;
        String response = Count_String(n);
        System.out.println(response);
    }

    private static String Count_String(int n) {
       String str = "";
       int temp = 0;
       while(temp<n){
        str=Rle(str,temp);
        temp++;
       }
       return str;
    }

    private static String Rle(String str,int temp) {
        String rle = "";
        if(temp==0){
            rle = "1";
            return rle;
        }
        int index = 0;
        for(int i=0;i<str.length();i++){
            char x = str.charAt(i);
            int count = 0;
            while(index < str.length() && str.charAt(index++)==x){
                count++;
                i = index+1;
            }
            rle+= x + Integer.toString(count);
        }
        return rle;
    }
}
