import java.util.*;
public class Ship_Packages {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int days = sc.nextInt();
        int fd = 0;
           int[] a = new int[n];
           int mini = Integer.MAX_VALUE;
        	for (int i = 0; i < n; i++) {
        		a[i] = sc.nextInt();
        	}
            int low = 1;
            int high = sum(a);
            while(low<=high){
                int mid = (low+high)/2;
                fd = finddays(a,n,mid);
                if(fd<=days){
                    mini = Math.min(mini,mid);
                    high=mid-1;
                }else{
                    low = mid+1;
                }
            }
         System.out.println(mini);
    }
    private static int sum(int[] a){
        int sumation = 0;
        for(int i=0;i<a.length;i++){
            sumation+=a[i];
        }
        return sumation;
    }
    private static int finddays(int[] a , int n , int con){
    int days = 1;      
    int load = 0;

    for(int i = 0; i < n; i++){
        if(load + a[i] > con){
            days++;           
            load = a[i];      
        } else {
            load += a[i]; 
        }
    }
    return days;
    }
}
