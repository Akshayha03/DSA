package Strings;
import java.util.*;
public class Longest_Consecutive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        String[] a = new String[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.next();
        }
        String result = longestCommonPrefix(a);
        if(!result.isEmpty()){
        System.out.println(result);
        }else{
            System.out.println("\"\"");
        }
    }
    private static String longestCommonPrefix(String[] a){
        Arrays.sort(a);
        String st = a[0];
        String ed = a[a.length-1];
        String sub="";
        for(int i=0;i<a.length;i++){
            if(st.charAt(i)!=ed.charAt(i)) break;

            sub+=st.charAt(i);
        }
        return sub;
    }
}
