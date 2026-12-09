package Arrays.ArraysRevision;

public class MaximumCircularSubArray {
    public static void main(String [] args){
        // problem , return the maximum sub array in circular array end connects to start
        // optimised formula is max sum - min sum is the circular max
        
        int nums [] = {5,-3,5};

        // int maxCircular = Integer.MIN_VALUE;
        // int n = nums.length;

        // for(int i = 0; i < n; i++) {
        //     int circularSum = 0;

        //     for(int j = 0; j < n; j++) {
        //         int index = (i + j) % n;

        //         circularSum += nums[index];

        //         maxCircular = Math.max(maxCircular, circularSum);
        //     }
        // }


        int sum = 0;
        int max = 0;
        int min = 0;
        int minSum = 0;
        int totalSum = 0;
        for(int i = 0; i < nums.length; i++){
            int add = sum + nums[i]; //5 , 2 , 7

            if(add > sum){ //5 > 0 , 2 > 5 (X),
                sum = add; // 5, 7
                max = add; // 5, 7
            }else if(add > 0){
                sum += nums[i]; // 2
            }else{
                sum = nums[i];
            }

            max = Math.max(max, sum); //5 , 7
            totalSum += nums[i];

            min = Math.min(nums[i], min + nums[i]);
            minSum = Math.min(minSum, min);
        }
        System.out.println(sum);
        System.out.println(max);

        System.out.println("Circular maximum : " + Math.max(max, totalSum - minSum));

    }
}
