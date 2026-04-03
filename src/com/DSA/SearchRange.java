package com.DSA;

import java.util.Arrays;
import java.util.Scanner;

public class SearchRange {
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
        int[] k = binary(ar, target);
        if (k[0] == -1)
            System.out.println(Arrays.toString(k));
        else
            System.out.println(Arrays.toString(k));

    }
    static int[] binary(int[] nums,int target) {
        int[] result={-1,-1};
        int start=search(nums,target,true);
        int end=search(nums,target,false);

        result[0]=start;
        result[1]=end;

        return result;
    }
    static int search(int[] ar,int target,boolean findStartValue)
    {
        int ans = -1;
        int f = 0;
        int l = ar.length - 1;
        while (f <= l) {
            int mid = f + (l - f) / 2;
            if (target < ar[mid])
                l = mid - 1;
            else if (target > ar[mid])
                f = mid + 1;
            else
            {
                ans=mid;
                if(findStartValue){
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
