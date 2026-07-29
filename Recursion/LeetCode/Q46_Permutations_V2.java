package Recursion.LeetCode;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q46_Permutations_V2
{
    public static void swap(int[] nums, int i, int j)
    {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void permute(int[] nums, List<List<Integer>> res, int pos)
    {
        if(pos == nums.length)
        {
            List<Integer> list = new ArrayList<>();
            for(int i : nums)
                list.add(i);
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=pos;i<nums.length;++i)
        {
            swap(nums, pos, i);
            permute(nums, res, pos+1);
            swap(nums, pos, i);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int[] nums = new int[n];
        for(int i=0;i<n;++i)
            nums[i] = in.nextInt();

        List<List<Integer>> res = new ArrayList<>();
        permute(nums, res, 0);

        for(List<Integer> ls : res)
        {
            for(int i : ls)
                System.out.print(i+" ");
            System.out.println();
        }
    }
}
