package Array;
import java.util.*;
public class Bomb {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int[] response = valid(a,n,k);
        for(int i=0;i<n;i++){
            System.out.println(response[i]);
        }
    }

    private static int[] valid(int[] code, int n, int k) {
        int[] response = new int[n];
        if(k==0){
            return response;
        }
        
        for(int i=0;i<n;i++){
            int index = i;
            int tk = k;
            int sum = 0;
            if(k>0){
                while(tk!=0){
                 sum+=code[(index+1)%n];
                 index++;
                 tk--;
                }
            }else{
                while(tk!=0){
                 sum+=code[(index+n-1)%n];
                 index--;
                 tk++;
            }
        }
         response[i] = sum;
    }
       return response;
    }
}
