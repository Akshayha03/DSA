package Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;
public class Prefix_common {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int[] b = new int[n];
        for(int i=0;i<n;i++){
            b[i] = sc.nextInt();
        }

        int[] prefixarray = valid(a,b);
        System.out.println(Arrays.toString(prefixarray));
    }

    private static int[] valid(int[] A, int[] B) {
        int n = A.length;
        int c = 0;
        int[] prefixarray = new int[n];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            c = 0;
            map.put(A[i],map.getOrDefault(A[i],0)+1);
            map.put(B[i],map.getOrDefault(B[i],0)+1);
            
            for(int key: map.keySet()){
                if(map.get(key)>1){
                    c++;
                }
            }
            prefixarray[i] = c;
        }
        return prefixarray;
    }
}