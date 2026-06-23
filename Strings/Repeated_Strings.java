package Strings;
import java.util.*;
public class Repeated_Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.nextLine();
        String b = sc.nextLine();
        int response = Repeated(a,b);
        System.out.println(response);
    }

    private static int Repeated(String a,String b) {
       int response = -1;
       StringBuilder s = new StringBuilder(a);
       int c = 1;
       while(s.length()<b.length()){
        s.append(a);
        System.out.println(s);
        c++;
       }

       if(s.toString().contains(b)){
        response = c;
       }else if(s.append(a).toString().contains(b))
       {
        response = c+1;
       }

       return response;
    }
}