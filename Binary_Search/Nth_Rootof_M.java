import java.util.*;

public class Nth_Rootof_M {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int ans = -1;
        //    int[] a = new int[n];
        //    int maxi = Integer.MIN_VALUE;
        // 	for (int i = 0; i < n; i++) {
        // 		a[i] = sc.nextInt();
        // 	}
        int low = 0, high = m - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int pow = pow(mid, n);
            if (pow == m) {
                ans = mid;
                break;
            } else if (pow > m) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(ans);
    }

    public static int pow(int bot, int top) {
        int power = 1;
        while (top != 0) {
            power *= bot;
            top--;
        }
        return power;
    }
}