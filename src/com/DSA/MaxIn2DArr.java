package com.DSA;

import java.util.Scanner;

public class MaxIn2DArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();

        int[][] arr = new int[r][]; // column size not fixed

        // Input
        for (int i = 0; i < r; i++) {
            System.out.print("Enter number of columns for row " + i + ": ");
            int c = sc.nextInt();

            arr[i] = new int[c]; // assign size for each row

            System.out.println("Enter elements:");
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int result = max(arr);
        System.out.println("Maximum = "+result);

    }
    static int max(int[][] arr){
        int max=Integer.MIN_VALUE;
        for(int n[]:arr)
        {
            for(int x : n)
            {
                if(x>max)
                    max=x;
            }
        }
        return max;
    }
}
