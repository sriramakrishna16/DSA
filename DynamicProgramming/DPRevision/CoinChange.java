package DynamicProgramming.DPRevision;
import java.util.Arrays;

public class CoinChange {
    public static void main(String [] args){
        int [] coins = {1,3,4};
        int amount = 6;


        // greedy approach working for Indian denomination 
        // but fails for random denomination

        // int count = 0;
        // boolean ans = false;
        // for(int i = coins.length - 1; i >= 0; i--){
        //     while (amount >= coins[i]){
        //         amount -= coins[i];
        //         count++;
        //     }
        //     if(amount == 0){
        //         ans = true;
        //     }
        // }

        // if(ans) System.out.println(count);
        // else System.out.println(-1);

        // dp method works for all types of denomination

        int dp [] = new int [amount + 1];

        Arrays.fill(dp, amount+1);

        dp[0] = 0;

        for(int i = 1; i <= amount; i++){
            for(int coin : coins){
                if(i >= coin){
                    dp[i] = Math.min(dp[i], dp[i-coin]+1);
                }
            }
        }

        int ans = dp[amount];

        if(ans > amount) System.out.println(-1);
        else System.out.println(ans);
    }
}
