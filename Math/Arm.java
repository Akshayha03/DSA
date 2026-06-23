package Math;
import java.util.Scanner;

public class Arm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;
        int temp = n;
        while(n!=0){
            cnt++;
            n=n/10;
        }
        int sum = power(cnt, temp);
        if(sum == temp){
            System.out.println("True");
        }else{
            System.out.println("False");
        }
    }

    private static int power(int cnt,int n){
        int sum = 0;
        while(n!=0){
            int x = n%10;
            sum += add(x,cnt);
            n=n/10;
        }
        return sum;
    }
    private static int add(int x,int cnt){
        int temp = 1;
        while(cnt!=0){
            temp = temp*x;
            cnt--;
        }
        return temp;
    }
}
