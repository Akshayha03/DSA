package Math;
import java.util.*;
public class Highest_Occuring {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer,Integer> box = new HashMap<>();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
        	a[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++){
            box.put(a[i],box.getOrDefault(a[i],0)+1);
        }
        int min = 0;
        int num = 0;
        for(Map.Entry<Integer, Integer> o : box.entrySet()){
            min = Math.max(o.getValue(), min);

            if(o.getValue()==min){
                num = o.getKey();
            }
        }
        System.out.println(num + " " +min);
    }
}
