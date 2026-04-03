package com.DSA;

import java.util.Scanner;

public class Palindrome{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter Target element : ");
        int target=sc.nextInt();
        boolean check = isPalindrome(target);
        System.out.print(check);
    }
    static boolean isPalindrome(int x)
    {
        long reverse =0;
        int n=x;
        while(n>0)
        {
            reverse = reverse * 10 + (n % 10);
            n/=10;
        }
        return reverse==x;
    }
}
