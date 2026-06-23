package Sliding_Window;
import java.util.*;
public class Length_Of_Longest_Unique_Substring {
    public static void main(String[] args) {
        String sc = "abcdefgh";
        int response = valid(sc);
        System.out.println("Length is " + response);
    }
    private static int valid(String s) {
        int n = s.length();
        if(n==0) {
            return 0;
        }
        HashMap<Character,Integer> m = new HashMap<>();
        int i=0,j=0;
        int maxilength = Integer.MIN_VALUE;
        while(j<n){
            char ch = s.charAt(j);
            m.put(ch, m.getOrDefault(ch, 0)+1);
            if(m.getOrDefault(ch,0)>1){
                maxilength = Math.max(maxilength, j-i);
                while(m.get(ch)!=1){
                    m.put(s.charAt(i),m.get(s.charAt(i))-1);
                    i++;
                }
            }
            else if(j == n-1){
                    maxilength = Math.max(maxilength, j-i+1);
            }
            j++;
        }
        return maxilength;
    }
}
