package Recursion;
import java.util.*;
public class Product_Array_Except {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 4;
        int[] box = new int[n];
        for(int i=0;i<n;i++){
            box[i] = sc.nextInt();
        }
        int[] response = valid(box);
        for(int i=0;i<n;i++){
            System.out.println(response[i]);
        }
    }

    private static int[] valid(int[] nums) {
        int n = nums.length;
        int[] response = new int[n];
        int[] r = new int[n];
        response[0] = 1;
        for(int i=1;i<n;i++){
            int product = response[i-1] * nums[i-1];
            response[i]=product;
        }

        r[n-1] = 1;
        for(int i=n-2;i>=0;i--){
         int product = r[i+1] * nums[i+1];
         r[i] = product;
        }
        for(int i=0;i<r.length;i++){
            nums[i] = response[i] * r[i];
        }
        return nums;
    }
}
