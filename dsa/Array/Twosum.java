package  Array;

public class Twosum {
    public static void main(String[]args){
       int [] nums ={2,3,45,5,8,9,10}; 
       int target = 50;

       for(int i=0; i< nums.length; i++){
          for(int j=i+1;j<nums.length; j++){

          if( target == nums[i] + nums[j]){
             System.out.println(target);
          }
          }         
       }
    }
}

// Time complexity = o(n^2)
//space complixity = o(1)