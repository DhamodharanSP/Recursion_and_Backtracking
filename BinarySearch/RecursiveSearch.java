package BinarySearch;

public class RecursiveSearch
{
    public static int binarySearch(int[] nums, int target, int start, int end)
    {
        if(start > end) return -1;
        int mid = (start + end)/2;
        if(nums[mid] == target) return mid;
        else if(nums[mid] > target) return binarySearch(nums, target, start, mid-1);
        else return binarySearch(nums, target, mid+1, end);
    }

    public static void main(String[] args) {
        int[] nums = { 1, 4, 6, 8, 9, 12, 15};
        int target = 2;

        int index = binarySearch(nums, target, 0, nums.length-1);

        System.out.println(index);

    }
}
