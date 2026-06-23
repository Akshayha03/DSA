import java.util.*;
class SquareRoot_BS {
	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   int n = sc.nextInt();
	   int ans = -1;
	//    int[] a = new int[n];
	//    int maxi = Integer.MIN_VALUE;
	// 	for (int i = 0; i < n; i++) {
	// 		a[i] = sc.nextInt();
	// 	}
	int low = 0, high = n-1;
	while (low <= high) {
		int mid = (low + high) / 2;
		int prod = mid * mid;
		if (prod == n) {
			ans = mid;
			break;
		} else if (prod > n) {
			high = mid - 1;
		} else {
			low = mid + 1;
		}
	}
	System.out.println(ans);
	}
}