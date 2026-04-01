package com.DSA;

import java.util.Scanner;

public class LSStrings {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name;
        System.out.println("enter name: ");
        name=sc.nextLine();
        System.out.println("enter target Character: ");
        char target=sc.next().charAt(0);
        int k=LinearS(name,target);
        if(k==-1)
            System.out.println(target+ " is not found");
        else
            System.out.println(target+ " is found at index " +k);
    }
    static int LinearS(String name,char target){
        if(name.length() == 0)
            return -1;
        /*for(char ch:name.toCharArray())
        {
            if(ch==target)
                return 1;
        }

         */
        for(int i=0;i<name.length();i++)
        {
            char ch=name.charAt(i);
            if(ch==target)
                return i;
        }
        return -1;
    }
}
