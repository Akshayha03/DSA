package Strings;
import java.util.*;
public class Count_Substrings {
    public static void main(String[] args) { 
        String s = "abcbaa";
        int n = s.length();
        int k = 3;
        int c = 0;
            for(int i=0;i<n;i++){
                String trmp = "";
                for(int j=i;j<n;j++){
                    trmp = trmp+s.charAt(j);
                    if(check(trmp,k)){
                        c++;
                    }
                }
            }
            System.out.println(c);
        }

        private static boolean check(String s , int k){
            HashMap<Character,Integer> map = new HashMap<>();

            for(char c : s.toCharArray()){
                map.put(c,map.getOrDefault(c, 0)+1);
            }

            return map.size() == k;
        }
}
