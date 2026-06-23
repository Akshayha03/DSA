package Array;
import java.util.*;
public class Subarray_sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3;
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int sum = 0;
        int maxisum = Integer.MIN_VALUE;
        int m = -1;
        int e = -1;
        int towards = 0;
        for(int i=0;i<n;i++){
           if(sum==0){
            towards = i;
           }
           sum += a[i];
           if(sum > maxisum){
            maxisum = sum;
            e = i;
            m = towards;
           }
           if(sum < 0){
            sum = 0;
           }
        }
        ArrayList<Integer> listofsubarray = new ArrayList<>();
        for(int i=m;i<=e;i++){
            listofsubarray.add(a[i]);
        }
        System.out.println(maxisum + " " + listofsubarray);
    }
}
