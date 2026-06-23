package Greedy;
import java.util.*;
public class Cookies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();                                                             
        int[] children = new int[n];
        int[] mother = new int[m];
        for (int i = 0; i < n; i++) {
            children[i] = sc.nextInt();
        }
        for (int i = 0; i < m; i++) {
            mother[i] = sc.nextInt();
        }

        int response = valid(children,mother);
        System.out.println(response);
    }

    private static int valid(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int n = g.length;
        int x = s.length;
        int i = 0;
        int j = 0;
        int c = 0;
        while(i < n && j < x){
            if(g[i]<=s[j]){
                c++;
                i++;
                j++;
            }else {
            j++;
            }
        }
        return c;
    }
}
