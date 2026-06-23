import java.util.Scanner;

public class Koko_Eating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        // int ans = -1;
           int[] a = new int[n];
           int mini = Integer.MAX_VALUE;
        	for (int i = 0; i < n; i++) {
        		a[i] = sc.nextInt();
        	}
        int low = 1, high = maxi(a,n);
        while (low <= high) {
            int mid = (low + high) / 2;
            int sum = 0;
            for (int i = 0; i < n; i++) {
                sum += (int) Math.ceil((double) a[i] / mid);
            }
            if (sum <= h) {
                mini = Math.min(mid, mini);
            }
             if (sum < h) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        System.out.println(mini);
    }

    public static int maxi(int[] a,int n) {
        int m = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++){
            if (a[i] > m)
                m = a[i];
        }
        return m;
    }
}
