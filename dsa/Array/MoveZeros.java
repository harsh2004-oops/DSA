package  Array;

//move zeros

import java.util.Arrays;

public class MoveZeros {
    public static void main (String[]args){
        int [] nums ={1,0,3,4,0,4};
        System.out.println("Original Array = "+Arrays.toString(nums));
        movezero (nums);
        System.out.println("MOve Zero Array = "+Arrays.toString(nums));
    }
    
    static void movezero(int[]nums){
        int index =0;

        for(int i=0; i<nums.length; i++){
            if (nums[i] !=0 ){
                nums[index] = nums[i];
                index ++;
            }
        }
        
        while(index< nums.length){
            nums[index]=0;
            index++;
        }        

    }
}
// Time complexity = o(n)
//space complixity = o(1)   