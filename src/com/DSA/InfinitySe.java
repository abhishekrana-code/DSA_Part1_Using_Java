package com.DSA;

import java.util.Scanner;

public class InfinitySe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] ar = {10, 11, 12, 13, 15, 22, 66, 77, 88, 99, 111, 122, 133};

        System.out.print("Enter Target element: ");
        int target = sc.nextInt();

        int k = Range(ar, target);
        System.out.println("Index: " + k);
    }

    static int Range(int[] arr, int target) {
        int f = 0;
        int l = 1;

        // Expand range safely
        while (l < arr.length && target > arr[l]) {
            int newf = l + 1;
            l = l + (l - f + 1) * 2;
            f = newf;
        }

        // Clamp `l` to array length - 1 to avoid out of bounds
        if (l >= arr.length) {
            l = arr.length - 1;
        }

        return binarySe(arr, target, f, l);
    }

    static int binarySe(int[] arr, int target, int f, int l) {
        while (f <= l) {
            int mid = f + (l - f) / 2;

            if (target < arr[mid])
                l = mid - 1;
            else if (target > arr[mid])
                f = mid + 1;
            else
                return mid; // Found target
        }
        return -1; // Not found
    }
}
