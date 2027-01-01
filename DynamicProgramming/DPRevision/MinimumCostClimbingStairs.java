package DynamicProgramming.DPRevision;

public class MinimumCostClimbingStairs {
    public static void main(String [] args){
        int [] arr = {1,100,1,1,1,100,1,1,100,1};

        // 1,100, 2, 3, 3, 103, 4, 5, 104, 6
        int [] dp = new int [arr.length];
        dp[0] = arr[0];
        dp[1] = arr[1];

        for(int i = 2; i < arr.length; i++){
            dp[i] = Math.min(arr[i] + dp[i-1], arr[i] + dp[i-2]);
        }

        System.out.println(Math.min(dp[arr.length-1], dp[arr.length-2]));
    }
}
