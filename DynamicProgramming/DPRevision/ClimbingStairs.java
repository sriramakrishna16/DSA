package DynamicProgramming.DPRevision;

public class ClimbingStairs {
    public static void main(String [] args){

        // we can take step from current n to n+1 or n+2, 2 steps are allowed
        // so to reach nth step we need n-2 + n-1 mean n-2 ways + n-1 ways

        // base dp[1] = 1 , dp[2] = 2(second step has two ways 1 + 1, direct 2)
        // now dp[3] = ways from step 1 + step2 + step3, or step2 to step 3 or step 1 to step 3(total 3)
        //  we can simple calculate this with no of ways from n-1 and n-2 
        // we take 2 ways to reach step 2 and 1 way to reach step 1
        //  for step 3 -> 2 ways + 1 way = 3 ways

        int n = 3;

        int dp [] = new int [n + 1];

        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2; i <= n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        System.out.println(dp[n]);

        // we are only using last two values in dp , so we can optimise the space to O(1)

        int prev1 = 2; //step2
        int prev2 = 1; //step1

        for(int i = 3; i <= n; i++){
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }

        System.out.println(prev1);
    }
}
