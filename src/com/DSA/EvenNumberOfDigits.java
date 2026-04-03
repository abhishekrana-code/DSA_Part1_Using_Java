package com.DSA;

import java.util.Scanner;
import java.math.*;

public class EvenNumberOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size: ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter array element: ");
        for(int m =0;m<arr.length;m++)
            arr[m]=sc.nextInt();
        int k=Linear(arr);
        System.out.print(k);
    }
    static int Linear(int[] arr){
        if(arr.length == 0)
            return -1;
        int count=0;
        for(int n=0;n<arr.length;n++)
        {
            int digit=0;
            int x=arr[n];
            if(x==0)
            {
                digit++;
            }
            while(x>0)
            {
                x/=10;
                digit++;
            }
            if(digit%2==0)
                count++;
        }
        return count;
    }
    static int digits(int num)
    {
        return (int)(Math.log10(num))+1;
    }
}
