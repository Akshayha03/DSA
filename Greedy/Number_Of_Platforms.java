package Greedy;

public class Number_Of_Platforms {
    public static void main(String[] args) {
        int n = 2;
        int[] a = { 1020, 1020 };
        int[] d = { 1050, 1050 };
        int response = valid(n, a, d);
        System.out.println(response);
    }

    private static int valid(int n, int[] a, int[] d) {
        int i = 1;
        int j = 0;
        int c = 1;
        while (i < n) {
            if (a[i] > d[j]) {
                i++;
                j++;
            } else {
                i++;
                c++;
            }
        }
        return c;
    }
}