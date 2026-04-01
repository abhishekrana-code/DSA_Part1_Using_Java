package com.DSA;

public class MountainSearch {
    public static void main(String[] args) {
        int[] ar={10, 11, 12, 13, 15, 22, 66, 77, 88, 66,44,22};
        System.out.println(ar[search(ar)]);
    }
    static int search(int[] arr)
    {
        int f=0;
        int l=arr.length-1;
        while(f<l)
        {
            int mid=f+(l-f)/2;
            if(arr[mid]>arr[mid+1])
                l=mid;
            else
                f=mid+1;
        }
        return f;
    }
}
