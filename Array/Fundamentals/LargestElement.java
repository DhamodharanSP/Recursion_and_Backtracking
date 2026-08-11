package Array.Fundamentals;

import java.util.Arrays;

public class LargestElement
{
    public static int bruteForce(int[] arr)
    {
        // Just cloning the original array for reference based sorting
        int[] nums = arr.clone();

        Arrays.sort(nums);
        return nums[nums.length-1];
    }

    public static int optimal(int[] arr)
    {
        int largest = arr[0];
        for(int i = 1; i < arr.length; ++i)
        {
            if(arr[i] > largest)
                largest = arr[i];
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 2, 1, 5, 2};

        // Brute Force: Sort the Array and return the last element which is the largest
        int bruteSoluition = bruteForce(arr);
        System.out.println("Brute solution: "+ bruteSoluition);

        // Optimal Solution: Used a variable to store the current largest element while traversing the array
        int optimalSolution = optimal(arr);
        System.out.println("Optimal solution: "+ optimalSolution);
    }
}
