package com.DSA;

import java.util.Scanner;

public class SearchIn2DArray {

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
        System.out.println("enter target element: ");
        int target=sc.nextInt();
        int[] result = linearSearch(arr, target);
        if (result[0] == -1) {
            System.out.println("Target not found");
        } else {
            System.out.println("Target found at row " + result[0] + ", column " + result[1]);
        }
    }
//    static int Linear(int[][] arr,int target){
//        for(int n[]:arr)
//        {
//            for(int x : n)
//            {
//                if(x==target)
//                    return 1;
//            }
//        }
//        return -1;
//    }
      static int[] linearSearch(int[][] arr, int target) {
          for (int i = 0; i < arr.length; i++) {
              for (int j = 0; j < arr[i].length; j++) {
                  if (arr[i][j] == target) {
                      return new int[]{i, j}; // row index, column index
                  }
              }
          }
          return new int[]{-1, -1}; // target not found
      }
}
