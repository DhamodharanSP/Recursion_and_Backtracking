package Recursion.LeetCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q46_Permutations_V1
{
    public static void permute(int[] nums, List<Integer> list, List<List<Integer>> res, boolean[] set)
    {
        if(list.size() == nums.length)
        {
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=0;i<nums.length;++i)
        {
            if(!set[i])
            {
                list.add(nums[i]);
                set[i] = true;
                permute(nums, list, res, set);
                list.removeLast();
                set[i] = false;
            }
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int[] nums = {1,2,3,4};
        List<List<Integer>> res = new ArrayList<>();
        boolean[] set = new boolean[nums.length];
        permute(nums, new ArrayList<>(), res, set);
        for(List<Integer> ls : res)
        {
            for(int i : ls)
                System.out.print(i+" ");
            System.out.println();
        }
    }
}
