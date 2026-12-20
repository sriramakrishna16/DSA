package DynamicProgramming.DPRevision;

public class CombinationSum4 {

    int count = 0;
    public static void main(String [] args){
        // we have to find the total no of combinations using nums that add up to target
        // in brute force , we try every combination like target 4 , we start with 1 -> 4-1 = 3
        // remaining 3 , for 3 we can again start with 1,2 and 3 respective to given numbers
        // ex : again 1 -> 3 - 1 = 2 , again 1 -> 2-1 , again 1 , 1-1 -> 0 -> one combination 0-1 , negtive, return
        // when we return one step back , 1 remians , try 2 , again negative , 3 also same -> backtrack
        // now 2 -> try 2 -> 2-2 = 0, another combination found, try agin 1, 2, 3 -> remians negative backtarck
        // now 3 -> try 3 -> 3-3 = 0 , another one found
        // so starting at 1 is done , now start with 2 and same steps repeated

        // in brute force we can observe that , when we start with 1 , we also finding 2 and 3 as starts
        // again we repeatedly do the same by starting at 2 and starting 3

        // so we can use dp version to store the already computed ones
        // in bottom to up dp solution , we find no of combinations for 1,2,3 and 4 as target 4
        // we use 0 as base case dp[0] = 1

        // for dp[1](total combinations for target 1) , using given nums -> 1,2,3 
        //     1 - 1 = 0 , found, dp[0] = 1 and 1 - 2 negative not possible to use 2 and 3 too
        // for dp[2], 2- 1 = 1 , dp[1] = 1, another combination 2 - 2 = 0 , dp[0] = 1, 3 fails
        //    so for dp[2] =  dp[1] + dp[0] = 2

        //  for dp[3], 3 - 1 = 2 -> dp[2] = 2 ways, 3 - 2, dp[1] = 1, 3-3 = dp[0] = 1 way
        //  total 2 + 1 + 1 = 4 ways
        
        // for dp[4], 4-1=3-> 4ways, 4-2= dp[3] 2ways, 4-3=dp[1]->1way -> total 7ways

        // so we build bottom to up
        
        int [] nums = {1,2,3};
        int target = 4;

        int dp [] = new int [target + 1];

        dp[0] = 1;

        for(int i = 1; i <= target; i++){
            for(int num : nums){
                if(i >= num){
                    dp[i] += dp[i-num];
                }
            }
        }
        
        System.out.println(dp[target]);

        // brute force approach
        CombinationSum4 obj = new CombinationSum4();
        int ans = obj.combinationSumIV(nums, target);
        System.out.println("Brute force : " + ans);

    }

    public int combinationSumIV(int nums[], int target){
        backtrack(nums, target);
        return count;
    }

    public void backtrack(int nums[] , int target){
        if(target == 0){
            count++;
            return;
        }

        if(target<0){
            return;
        }

        for(int num : nums){
            backtrack(nums, target-num);
        }
    }
}
