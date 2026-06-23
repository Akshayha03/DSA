package Greedy;

public class Jump_Game_2 {
    public static void main(String[] args) {
        int[] a = {7,0,9,6,9,6,1,7,9,0,1,2,9,0,3};
        int response = valid(a);
        System.out.println(response);
    }

    private static int valid(int[] nums) {
        int n = nums.length;
        int maxim = 0;
        int changed = 0;
        int c = 0;
        for (int i = 0; i < n - 1; i++) {
            maxim = Math.max(maxim, nums[i]+i);

            if(i ==  changed){
                c++;
                changed =  maxim;
            }
        }
        return c;
    }
}
