package Array;

import java.util.Arrays;

public class reversearray {
    public static void main (String[]args) {
      int [] nums ={1,2,3,4,5,6};
      System.out.println(Arrays.toString(nums));
      reverse(nums);
     System.out.println(Arrays.toString(nums));
    }
    static void reverse(int[] nums ){
        int start =0;
        int end = nums.length -1;

        while(start < end ){
            swap (nums,start,end);
            start ++;
            end--;
        }
    }
    static void swap(int[]nums,int i , int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;

    }
    
}
// Time complexity = o(n)
//space complixity = o(1)