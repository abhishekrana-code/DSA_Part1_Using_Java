package com.DSA;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter array size: ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter array element: ");
        for(int m =0;m<arr.length;m++)
            arr[m]=sc.nextInt();
        System.out.println("enter target element: ");
        int target=sc.nextInt();
        int k=Linear(arr,target);
        if(k==1)
            System.out.println(target+ " is found");
        else
            System.out.println(target+ " is not found");
    }
    static int Linear(int[] arr,int target){
        if(arr.length == 0)
            return -1;
        for(int n:arr)
        {
            if(n==target)
                return 1;
        }
        return -1;
    }
}
