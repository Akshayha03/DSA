package Recursion;
import java.util.*;;
public class The_kth_index {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        char response = valid(n);
        System.out.println(response);
    }

    private static char valid(int n) {
        String x = "a";
        x = responses(x,n);
        char r = x.charAt(n-1);
        return r;
    }

    private static String responses(String x, int n) {
        String t = "";
       if(x.length()>=n){
       return x;
       }
       for(int i=0;i<x.length();i++){
        int a = x.charAt(i) - 'a';
        a++;
        char ch = (char) ((char)a + 'a');
        t+=ch;
       }
       return responses(x+t, n);
    }
}
