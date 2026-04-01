package com.DSA;

import java.util.Arrays;
import java.util.Scanner;

public class FirstLastOccurenceBS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size : ");
        int n = sc.nextInt();
        int[] ar = new int[n];
        System.out.println("enter elements : ");
        for (int m = 0; m < ar.length; m++)
            ar[m] = sc.nextInt();
        System.out.println("enter Target element : ");
        int target = sc.nextInt();
        int[] k =searchRange(ar,target);
        System.out.println(Arrays.toString(k));


    }
    static int[] searchRange(int arr[],int target) {
        int[] ans={-1,-1};
        ans[0]=firstLast(arr,target,true);
        if(ans[0]!=-1)
        {
            ans[1]=firstLast(arr,target,false);
        }
        return ans;

    }
    static int firstLast(int arr[],int target,boolean firstindex)
    {
        int ans=-1;
        int f =0;
        int l=arr.length-1;
        while(f<=l)
        {
            int mid =f + (l-f)/2;
            if(target<arr[mid])
                l=mid-1;
            else if(target>arr[mid])
                f=mid+1;
            else{
                 ans =mid;
                 if(firstindex)
                 {
                     l=mid-1;
                 }
                 else
                 {
                     f=mid+1;
                 }
            }
        }
        return ans;
    }
}
