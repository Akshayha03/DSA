package Math;
import java.util.*;

public class Squares {
    public static void main(String[] args) {
        int n = 68;
        ArrayList<Integer> li = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            int valid = ps(i);
            li.add(valid);
        }

        System.out.println(li);
    }

    private static int ps(int n) {

        int[] dp = new int[n + 1];
         Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j*j <= i; j++){
                int sq = squareof(j);
                dp[i] = Math.min(dp[i], 1 + dp[i - sq]);
            }
        }

        return dp[n];
    }

    private static int squareof(int i){
        return i*i;
    }
}