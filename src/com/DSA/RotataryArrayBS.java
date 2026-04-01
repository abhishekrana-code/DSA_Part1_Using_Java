package com.DSA;

public class RotataryArrayBS {
    public static void main(String[] args) {
        int[] nums={2,9,2,2,2,2};
        int target=9;
        int ans=searchBS(nums,target);
        System.out.println(ans);

    }
    static int searchBS(int nums[],int target)
    {
        int pivot=findPivot(nums);
        if(pivot==-1)
        {
            binaryRotSearch(nums,target,0, nums.length-1);
        }
        if(nums[pivot]==target)
            return pivot;
        if(target>=nums[0]) {
            return binaryRotSearch(nums, target, 0, pivot - 1);
        }
        return binaryRotSearch(nums,target,pivot+1, nums.length);
    }
    static int binaryRotSearch(int arr[],int target,int s,int e)
    {
        while(s<=e)
        {
            int mid=s+(e-s)/2;
            if(arr[mid]<target)
                s=mid+1;
            else if(arr[mid]>target)
                e=mid-1;
            else
                return mid;
        }
        return -1;
    }
    static int findPivot(int arr[]){
        int f=0;
        int l=arr.length-1;
        while(f<=l){
            int mid=f+(l-f)/2;
            if(mid<l && arr[mid]>arr[mid + 1])
                return mid;
            if(mid>f && arr[mid]<arr[mid-1])
                return mid-1;
            /*if(arr[mid]<=arr[f])
                l=mid-1;
            else
                f=mid+1;*/
            if(arr[mid]==arr[f]&&arr[mid]==arr[l])
            {
                if(arr[f]>arr[f+1]) {
                    return f;
                }
                f++;
                if(arr[l]<arr[l-1]) {
                    return l-1;
                }
                l--;
            }
            else if(arr[f]<arr[mid]|| (arr[f]==arr[mid]&&arr[mid]>arr[l]))
            {
                f=mid+1;
            }
            else {
                l=mid-1;
            }
        }
        return -1;
    }
}
