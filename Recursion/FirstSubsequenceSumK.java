package Recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FirstSubsequenceSumK
{
    public static  boolean findSubsequence(int[] nums, List<Integer> res, int k, int pos, int sum)
    {
        if(pos == nums.length)
        {
            if(sum == k)
            {
                for(int val : res)
                    System.out.print(val+" ");
                System.out.println();
                return true;
            }
            return false;
        }

        //take
        res.add(nums[pos]);
        sum += nums[pos];
        boolean take = findSubsequence(nums, res, k, pos+1, sum);
        if(take) return true;
        //not take
        res.removeLast();
        sum -= nums[pos];
        boolean notTake = findSubsequence(nums, res, k, pos+1, sum);
        return notTake;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Size of the Array: ");
        int n = in.nextInt();
        System.out.printf("Enter %d Elements...\n",n);
        int[] nums = new int[n];
        for(int i=0;i<n;++i)
            nums[i] = in.nextInt();

        System.out.print("Enter the sum K: ");
        int k = in.nextInt();

        List<Integer> res = new ArrayList<>();
        findSubsequence(nums, res, k, 0, 0);
    }
}
