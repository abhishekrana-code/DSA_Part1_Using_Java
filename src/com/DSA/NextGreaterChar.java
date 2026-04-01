package com.DSA;

import java.util.Scanner;

public class NextGreaterChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size:");
        int n = sc.nextInt();
        char[] ch = new char[n];
        System.out.println("Element of Array :");
        for (int i = 0; i < ch.length; i++)
            ch[i] = sc.next().charAt(0);
        System.out.println("enter target: ");
        char target=sc.next().charAt(0);
        System.out.println(binary(ch,target));
    }
    static char binary(char[] arr,char target)
    {
        int f =0;
        int l=arr.length-1;
        while(f<=l)
        {
            int mid =f + (l-f)/2;
            if (target < arr[mid])
                l = mid - 1;
            else
                f = mid + 1;
        }
        return arr[f%arr.length];
    }

}
