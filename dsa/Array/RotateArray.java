package  Array;

//Rotate Array

import java.util.Arrays;

public class RotateArray {
    public static void main (String[]args){
        int []nums ={1,2,3,4,5,6,7,8,9};
        int k=3;
        System.out.println("Array Before Change"+Arrays.toString(nums));
        rotate(nums,k);
        System.out.println("Array After Change"+Arrays.toString(nums));
    }

    static void rotate(int[]nums,int k){
        k = k % nums.length;   

        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    static void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;

    }
}
}

// Time complexity = o(n)
//space complixity = o(1)   