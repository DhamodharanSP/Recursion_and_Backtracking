package Recursion;

import java.util.Scanner;

public class SumOfN
{
    public static int findSum1(int n, int sum)
    {
        if(n < 1)
            return sum;
        return findSum1(n-1, sum + n);
    }

    public static int findSum2(int n)
    {
        if(n < 1)
            return 0;
        return n + findSum2(n-1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println("Parameterized recursive SUM: "+ findSum1(n, 0));

        System.out.println("Functional recursive SUM: "+ findSum2(n));
    }
}
