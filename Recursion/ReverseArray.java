package Recursion;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray
{
    public static void reverse(int[] nums, int l, int r)
    {
        if(l >= r)
            return;
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
        reverse(nums, l+1, r-1);
    }

    public static void reverse1pos(int[] nums, int pos)
    {
        if(pos >= nums.length/2)
            return;
        int temp = nums[pos];
        nums[pos] = nums[nums.length-1-pos];
        nums[nums.length-1-pos] = temp;
        reverse1pos(nums, pos+1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter Size of the Array: ");
        int n = in.nextInt();
        System.out.printf("Enter %d Elements...\n",n);
        int[] nums = new int[n];
        for(int i=0;i<n;++i)
            nums[i] = in.nextInt();

        System.out.println("Reversed Array...");
//        reverse(nums, 0, n-1);
//        System.out.println("Using l and r -> "+Arrays.toString(nums));

        reverse1pos(nums, 0);
        System.out.println("Using single position index -> "+Arrays.toString(nums));

    }
}
