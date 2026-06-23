package Array;
import java.util.*;
public class Three {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] response = new int[n];
        for(int i=0;i<n;i++){
            response[i] = sc.nextInt();
        }
        int ha = valid(response);
        System.out.println(ha);
    }

    private static int valid(int[] digits) {
        ArrayList<Integer> list = new ArrayList<>(Collections.nCopies(10, 0));
        ArrayList<Integer> responses = new ArrayList<>();
        for(int num : digits){
           list.set(num, list.get(num)+1);
        }
        for(int i=100;i<=999;i=i+2){
         ArrayList<Integer> numberCount = new ArrayList<>(Collections.nCopies(10, 0));
            int t = i;
            while(t>0){
                int getting = t%10;
                numberCount.set(getting,numberCount.get(getting)+1);
                t=t/10;
            }
        boolean f = true;
        for(int b=0;b<10;b++){
            if(numberCount.get(b) > list.get(b)){
                f=false;
                break;
            }
        }
      
        if(f==true){
        responses.add(i);
        }
    }
    int x = responses.size();
    int[] ha = new int[responses.size()];
    for(int i=0;i<x;i++){
        ha[i] = responses.get(i);
    }
    
    return ha.length;
    }
}
