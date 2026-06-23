package Math;
import java.util.*;
public class Digit_Add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int valid = adding(x);
        System.out.println(valid);
        }

    private static int adding(int x) {
        int aggregate = 0;
        while(x!=0){
            int edge = x%10;
            aggregate+=edge;
            x/=10;
            if(aggregate>9){
            aggregate = valid(aggregate);
           }
        }
        return aggregate;
    }

    private static int valid(int x) {
        int aggregate = 0;
        while(x!=0){
            int edge = x%10;
            aggregate+=edge;
            x/=10;
        }
        return aggregate;
    }
        
}
