package Strings;
import java.util.*;
public class Minimum_Window_Substring {
    public static void main(String[] args) {
    
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    String t = sc.nextLine();
    String ans = Min(s,t);
    System.out.println(ans);
    }

    private static String Min(String s, String t) {
        int n = s.length();
        int m = t.length();
        int l=0,r=0;
        int c = 0;
        int st = -1;
        int mini = Integer.MAX_VALUE;
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0 )+1);
        }
        while(r<n){
            char storing = s.charAt(r);
            if (map.containsKey(storing)) {
                if(map.get(storing)>0){
                  c = c + 1;
                }
            map.put(s.charAt(r), map.get(s.charAt(r)) - 1);
        }
        while(c == m){
            if(r-l+1<mini){
                mini = r-l+1;
                st = l;
            }
            char lstoring = s.charAt(l);
            if(map.containsKey(lstoring)){
            map.put(lstoring,map.get(lstoring)+1);
            if(map.get(lstoring)>0){
                c = c-1;
            }
        }
            l=l+1;
        }
        r=r+1;
        }
        if(st==-1){
            return "";
        }else{
            return s.substring(st, st+mini);
        }
    }
}
