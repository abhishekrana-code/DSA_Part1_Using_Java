package com.DSA;

import java.util.Scanner;

public class OrderAgnosticBS {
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
            System.out.println(target+ " is found at index " +k);

    }
    static int binary(int[] arr,int target)
    {
        int f =0;
        int l=arr.length-1;
        boolean isaccendind = arr[f]<arr[l];
        while(f<=l)
        {
            int mid =f + (l-f)/2;
            if(arr[mid]==target)
                return mid;
            if(isaccendind) {
                if (target < arr[mid])
                    l = mid - 1;
                else
                    f = mid + 1;
            }
            else {
                if (target > arr[mid])
                    l = mid - 1;
                else
                    f = mid + 1;
            }
        }
        return -1;
    }
}

