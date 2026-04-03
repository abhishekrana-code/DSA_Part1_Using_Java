package com.DSA;

import java.util.Scanner;

public class SmallestLetterGreaterThan {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size : ");
        int n=sc.nextInt();
        char[] ar=new char[n];
        System.out.println("enter elements : ");
        for(int m =0;m<ar.length;m++)
            ar[m]= sc.next().charAt(0);
        System.out.println("enter Target element : ");
        char target=sc.next().charAt(0);
        char k=nextGreatestLetter(ar,target);
        System.out.println(k);
    }
    static char nextGreatestLetter(char[] letters, char target)
    {
        if(target>=letters[letters.length-1]||target < letters[0])
            return letters[0];
        int f =0;
        int l=letters.length-1;

        while(f<=l)
        {
            int mid =f + (l-f)/2;

            if (target >= letters[mid])
                f = mid + 1;
            else
                l = mid - 1;
        }
        if (target < letters[f])
            return letters[f];
        else
            return target;
    }
}
