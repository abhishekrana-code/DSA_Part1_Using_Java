package com.DSA;

import java.util.Scanner;

public class MinValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter array element: ");
        for (int m = 0; m < arr.length; m++)
            arr[m] = sc.nextInt();
        System.out.println("Minimum number is :" +minValue(arr));
    }
    static int minValue(int arr[]){
        int n=arr[0];
        for(int i=0; i<arr.length;i++){

            if(arr[i]<n)
                n=arr[i];
        }
        return n;
    }


}
