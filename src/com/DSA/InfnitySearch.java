package com.DSA;

import java.util.Scanner;

public class InfnitySearch {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] ar={10,11,12,13,15,22,66,77,88,99,111,122,133};
        System.out.println("enter Target element : ");
        int target=sc.nextInt();
        int k=findRange(ar,target);
        System.out.println(k);

    }
    static int findRange(int[] arr ,int target)
    {
        int f=0;
        int l=1;
        while(target>arr[l])
        {
            int newf = l+1;
            l=l + (l-f +1);
            f=newf;
        }
        return binaryS(arr,target,f,l);
    }
    static int binaryS(int[] arr,int target,int f,int l)
    {
        while (f<=l){
            int mid = f + (l-f)/2;
            if(target<arr[mid]){
                l = mid-1;
            } else if (target > arr[mid]) {
                f=mid+1;
            }
            else
                return mid;
        }
        return -1;
    }
}
