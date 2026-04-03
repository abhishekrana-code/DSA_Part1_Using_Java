package com.DSA;

import java.util.Arrays;
import java.util.Scanner;

public class TwoSumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("enter array element: ");
        for (int m = 0; m < arr.length; m++)
            arr[m] = sc.nextInt();
        System.out.println("enter target element: ");
        int target = sc.nextInt();
        int[] k = twoSum(arr, target);
        if (k[0] == -1)
            System.out.println("not found");
        else
            System.out.println(Arrays.toString(k));
    }
    static int[] twoSum(int[] nums, int target) {
        for(int i = 0;i<nums.length;i++)
        {
            int f = nums[i];
            for(int j=0;j<nums.length;j++)
            {
                int k=nums[j];
                int sum = f + k;
                if(target==sum&&i!=j)
                    return new int[]{i,j};
            }
        }
        return new int[]{-1,-1};
    }

}
