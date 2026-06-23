package Math;
import java.util.*;
public class Gray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> list = (ArrayList<Integer>)valid(n);
        System.out.println(list);
    }

    private static ArrayList<Integer> valid(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        int size = 1 << n;

        for(int i = 0; i < size; i++){
            list.add(i ^ (i >> 1));
        }

        return list;
    }
}
