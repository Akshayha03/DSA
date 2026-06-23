import java.util.*;

public class blomms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int k = sc.nextInt();
        int ans = -1;
        int[] a = new int[n];
        int[] count = new int[n];
        //    int mini = Integer.MAX_VALUE;
        	for (int i = 0; i < n; i++) {
        		a[i] = sc.nextInt();
        	}
        int low = 1, high = maxi(a,n);
        while (low <= high) {
            int mid = (low + high) / 2;
            int box[] = countofarray(a, count, mid);
            int sum = 0;
            for (int i = 0; i < box.length; i++) {
                sum += box[i];
            }
            if (sum >= k*m) {
                if (hasMPairs(box, n, m, k)) {
                    ans = mid;
                }
                high = mid - 1;
            } else {
                low = mid + 1;
            }  
        }
        System.out.println(ans);
    }

    private static int[] countofarray(int[] a, int[] count,int mid) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] <= mid) {
                count[i] = 1;
            } else {
                count[i] = 0;
            }
        }
        return count;
    }

    private static int maxi(int[] a, int n) {
        int m = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (a[i] > m)
                m = a[i];
        }
        return m;
    }
    private static boolean hasMPairs(int box[], int n, int m, int k) {
    int count = 0;
    int groups = 0;

    for (int i = 0; i < n; i++) {
        if (box[i] == 1) {
            count++;

            if (count == k) {
                groups++;
                count = 0; 
            }
        } else {
            count = 0;
        }
    }

    return groups >= m;
}
}
