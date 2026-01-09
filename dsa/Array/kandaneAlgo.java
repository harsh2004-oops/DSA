package Array;

//Kadane’s Algorithm

public class kandaneAlgo {
    public static void main (String[]args){
         int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum = kadane(nums);
        System.out.println("Maximum Subarray Sum = " + maxSum);
    }

    static int kadane(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;

    }
}
// Time complexity = o(n)
//space complixity = o(1)