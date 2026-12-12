package Arrays.ArraysRevision;

public class MaximumSumSubArray {
    public static void main(String [] args){
        int nums [] = {-2,1,-3,4,-1,2,1,-5,4};
        int currentSum = 0;
        int maxSum = 0;
        for(int i = 0 ; i < nums.length ; i++){
            currentSum = Math.max(currentSum + nums[i], nums[i]);

            if(currentSum > maxSum){
                maxSum = currentSum;
            }
        }

        System.out.println(maxSum);
    }
}
