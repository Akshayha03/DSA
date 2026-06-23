import java.util.*;

public class Gas_Station_Distance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
           int[] a = new int[n];
        	for (int i = 0; i < n; i++) {
        		a[i] = sc.nextInt();
        	}
        double dis = minimumdistance(a,n,k);
        System.out.println(dis);
    }

    private static double minimumdistance(int[] a,int n,int k){
        int[] track = new int[n-1];

          PriorityQueue<Pair> pq = new PriorityQueue<>(
                (x, y) -> Double.compare(y.dist, x.dist) 
        );

        for(int i=0;i<n-1;i++){
            pq.add(new Pair((a[i+1]-a[i]),i));
        }

        for(int i=1;i<=k;i++){
            Pair top = pq.poll();
            int index = top.index;
            track[index]++;
            double ini = a[index+1] - a[index];
            double sec = ini / (track[index] + 1);
            pq.add(new Pair(sec,index));
        }
        return pq.peek().dist;
    }

    static class Pair{
        double dist;
        int index;

        Pair(double dist,int index){
            this.dist = dist;
            this.index= index;
        }
    }
}
