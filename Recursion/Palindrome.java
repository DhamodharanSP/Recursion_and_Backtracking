package Recursion;

import java.util.Scanner;

public class Palindrome
{
    public static boolean isPali1(String s, int pos)
    {
        if(pos >= s.length()/2)
            return true;
        if(s.charAt(pos)!=s.charAt(s.length()-1-pos))
            return false;
        return isPali1(s, pos+1);
    }

    public static boolean isPali2(String s, int pos)
    {
        if(pos >= s.length()/2)
            return true;
        return (s.charAt(pos)==s.charAt(s.length()-1-pos)) && isPali2(s, pos+1);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a String to check if its a Palindrome or not...");
        String s = in.nextLine();
        System.out.println("Simple Recursion...");
        if(isPali1(s, 0))
            System.out.println(s+" is a Palindrome");
        else System.out.println(s+" is not a Palindrome");

        System.out.println("Multiple Recursion...");
        if(isPali2(s, 0))
            System.out.println(s+" is a Palindrome");
        else System.out.println(s+" is not a Palindrome");
    }
}
