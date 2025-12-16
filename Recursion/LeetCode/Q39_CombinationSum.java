package Recursion.LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Q39_CombinationSum
{
    public static void findSum(int[] nums, List<List<Integer>> res, List<Integer> list, int target, int sum, int pos)
    {
        if(pos == nums.length)
            return;
        list.add(nums[pos]);
        sum += nums[pos];
        if(sum == target)
        {
            res.add(new ArrayList(list));
        }
        else if(sum < target)
            findSum(nums, res, list, target, sum, pos);

        list.removeLast();
        sum -= nums[pos];
        findSum(nums, res, list, target, sum, pos+1);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Size of the Array: ");
        int n = in.nextInt();
        System.out.printf("Enter %d Elements...\n",n);
        int[] nums = new int[n];
        for(int i=0;i<n;++i)
            nums[i] = in.nextInt();

        System.out.print("Enter the sum (target): ");
        int target = in.nextInt();

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        findSum(nums, res, list, target, 0, 0);
        for(List<Integer> ls : res)
        {
            for(int val : ls)
                System.out.print(val+" ");
            System.out.println();
        }
    }
}
