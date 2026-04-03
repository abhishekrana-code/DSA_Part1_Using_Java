package com.DSA;

import java.util.Scanner;

public class GreaterOrEqual {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter size : ");
        int n=sc.nextInt();
        int[] ar=new int[n];
        System.out.println("enter elements : ");
        for(int m =0;m<ar.length;m++)
            ar[m]=sc.nextInt();
        System.out.println("enter Target element : ");
        int target=sc.nextInt();
        int k=binary(ar,target);
        if(k==-1)
            System.out.println(target+ " is not found");
        else
            System.out.println( "Greater or equal is found at index " +k);

    }
    static int binary(int[] arr,int target) {
        if(target>arr[arr.length-1])
            return -1;
        int f = 0;
        int l = arr.length - 1;
        while (f <= l) {
            int mid = f + (l - f) / 2;
            if (target < arr[mid])
                l = mid - 1;

            else if (target > arr[mid]){
                f = mid + 1;
                int mid2 = f + (l - f) / 2;
                if(target<arr[mid2])
                    return mid2;
            }
            else
                return mid;
        }
        return -1;

    }

    //time complexity
    //worstcase --> log n (base 2)
}
