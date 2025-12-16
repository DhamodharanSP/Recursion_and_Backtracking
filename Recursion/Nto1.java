package Recursion;

import java.util.Scanner;

public class Nto1
{
    public static void print1toN(int i, int n)
    {
        if(i > n)
            return;
        System.out.print(i+" ");
        print1toN(i+1, n);
    }

    public static void printNto1(int n)
    {
        if(n < 1)
            return;
        System.out.print(n+" ");
        printNto1(n-1);
    }

    public static void print1toNTail(int n)
    {
        if(n < 1)
            return;
        print1toNTail(n-1);
        System.out.print(n+" ");
    }

    public static void printNto1Tail(int i, int n)
    {
        if(i > n)
            return;
        printNto1Tail(i+1, n);
        System.out.print(i+" ");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        //1 to N using recursion
        print1toN(1, n);
        System.out.println();
        //N to 1 using recursion
        printNto1(n);
        System.out.println();
        //Using Back tracking...
        //1 to N using tail recursion
        System.out.println("Using Backtracking...");
        print1toNTail(n);
        System.out.println();
        //N to 1 using tail recursion
        printNto1Tail(1, n);
        System.out.println();
    }
}
