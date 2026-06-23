package Recursion;
import java.util.*;
public class Permutations {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4};
        List<List<Integer>> res = permute(nums);
        System.out.println(res);
    }

    private static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, used, new ArrayList<>(), result);
        return result;
    }

    private static void backtrack(int[] nums, boolean[] used, ArrayList<Integer> arrayList, List<List<Integer>> result) {
        if(arrayList.size() == nums.length){
            result.add(new ArrayList<>(arrayList));
            return;
        }

        for(int i=0;i<nums.length;i++){
            if(used[i]) continue;

                used[i] = true;
                arrayList.add(nums[i]);

                backtrack(nums, used, arrayList, result);

                used[i] = false;
                arrayList.remove(arrayList.size()-1);
        }
    }
}
