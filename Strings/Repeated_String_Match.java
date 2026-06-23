package Strings;
import java.util.*;
public class Repeated_String_Match {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        boolean response = Repeated(s);
        System.out.println(response);
    }

    private static boolean Repeated(String s) {
        int n = s.length();
        for(int i = n/2 ; i>=1 ; i--){
            if(n%i==0){
                int t = n/i;
                String st = s.substring(0,i);
                String nst = "";
                while(t!=0){
                    nst+=st;
                    t--;
                }
                if(nst.equals(s)){
                    return true;
                }
            }
        }
        return false;
    }
}