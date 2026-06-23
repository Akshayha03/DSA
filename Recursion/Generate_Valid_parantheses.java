package Recursion;
import java.util.*;

public class Generate_Valid_parantheses {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> outcome = response(n);
        System.out.println(outcome);
    }

    private static ArrayList<String> response(int n) {
        ArrayList<String> lArrayList = new ArrayList<String>();
        parantheses(n,0,0,"",lArrayList);
        return lArrayList;
    }

    private static void parantheses(int n, int le, int ri, String string, ArrayList<String> lArrayList) {
        int overall = 2 * n;
        if(string.length() == overall){
            lArrayList.add(string);
            return;
        }
        if(le<n){
            parantheses(n, le+1, ri, string+"(", lArrayList);
        }
        if(ri<le){
            parantheses(n, le, ri+1, string+")", lArrayList);
        }
    }
}
