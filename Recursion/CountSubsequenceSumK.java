package Recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CountSubsequenceSumK
{
    public static int countSubsequence(int[] nums, int k, int sum, int pos)
    {
        if(pos == nums.length)
            return (sum == k) ? 1 : 0;
        sum += nums[pos];
        int take = countSubsequence(nums, k, sum, pos+1);
        sum -= nums[pos];
        int notTake = countSubsequence(nums, k, sum, pos+1);
        return take + notTake;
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

        int count = countSubsequence(nums, k, 0, 0);
        System.out.printf("Total Subsequences with sum %d is %d",k, count);
    }
}
