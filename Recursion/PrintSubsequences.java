package Recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrintSubsequences // TC : O((2^n) * n) , SC : O(N)
{
    public static void permute(int[] nums, List<Integer> res, int pos)
    {
        if(pos == nums.length)
        {
            for(int val : res)
                System.out.print(val+" ");
            System.out.println();
            return;
        }
        // take or pick the particular index into subsequence
        res.add(nums[pos]);
        permute(nums, res, pos+1);

        // not take or not pick the particular index into subsequence
        res.removeLast();
        permute(nums, res, pos+1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Size of the Array: ");
        int n = in.nextInt();
        System.out.printf("Enter %d Elements...\n",n);
        int[] nums = new int[n];
        for(int i=0;i<n;++i)
            nums[i] = in.nextInt();

        List<Integer> res = new ArrayList<>();
        permute(nums, res, 0);
    }
}
