package Recursion;

import java.util.*;

public class C_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int find = sc.nextInt();
        int limit = sc.nextInt();
        ArrayList<ArrayList<Integer>> lists = response(limit, find);
        System.out.println(lists);
    }
    // combination sum 2

    // private static ArrayList<ArrayList<Integer>> response(int[] candidates, int
    // target) {
    // Set<ArrayList<Integer>> lArrayList = new HashSet<>();
    // ArrayList<Integer> data = new ArrayList<>();
    // Arrays.sort(candidates);
    // function(candidates, target, lArrayList, data, 0, 0);
    // return new ArrayList<>(lArrayList);
    // }

    // private static void function(int[] a, int k,
    // Set<ArrayList<Integer>> lArrayList,
    // ArrayList<Integer> data,
    // int pos, int currsum) {

    // int n = a.length;
    // if (pos == n) {
    // if (currsum == k) {
    // lArrayList.add(new ArrayList<>(data));
    // }
    // return;
    // }
    // data.add(a[pos]);
    // function(a, k, lArrayList, data, pos + 1, currsum + a[pos]);
    // data.remove(data.size() - 1);
    // function(a, k, lArrayList, data, pos + 1, currsum);
    // }

    // combination sum 3

    private static ArrayList<ArrayList<Integer>> response(int k, int n) {
        int[] a = new int[9];
        int index = 0;
        for (int i = 1; i <= 9; i++) {
            a[index++] = i;
        }
        Set<ArrayList<Integer>> lArrayList = new HashSet<>();
        ArrayList<Integer> data = new ArrayList<>();
        Arrays.sort(a);
        combination_sum(a, n, lArrayList, data, 0, 0, k);
        return new ArrayList<>(lArrayList);
    }

    private static void combination_sum(int[] a, int find, Set<ArrayList<Integer>> lArrayList, ArrayList<Integer> data,
            int pos, int comsum, int k) {
        int n = a.length;
        if (pos == n) {
            if (comsum == find && data.size() == k) {
                lArrayList.add(new ArrayList<>(data));
            }
            return;
        }

        data.add(a[pos]);
        combination_sum(a, find, lArrayList, data, pos + 1, comsum + a[pos], k);
        data.remove(data.size() - 1);
        combination_sum(a, find, lArrayList, data, pos + 1, comsum, k);
    }
}
