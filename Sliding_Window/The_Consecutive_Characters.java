package Sliding_Window;

public class The_Consecutive_Characters {
    public static void main(String[] args) {
        String s = "j";
        int outcome = response(s);
        System.out.println(outcome);
    }

    private static int response(String s) {
        int n = s.length();
        if (n == 1)
            return 1;
        int i = 0;
        int j = 1;
        int c = 1;
        int maxwell = Integer.MIN_VALUE;
        while (j < n) {
            char ch = s.charAt(i);
            if (s.charAt(j) == ch) {
                c++;
            } else {
                i = j;
                c = 1;
            }
            maxwell = Math.max(maxwell, c);
            j++;
        }
        return maxwell;
    }
}
