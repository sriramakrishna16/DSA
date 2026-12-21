package DPRevision;

public class DominoTriminoTrailing {
    public static void main(String [] args){
        
        // problem , no of possible ways to fit domino and trimino tiles in 2 * n board
        // we use dp, initially base cases dp[1] = 1 , dp[2] = 2 because two horizontal dominos and two vertical dominos are
        //   possible but trimino L shaped tile doesnt fit in 2 * 2 board 
        // now for dp[3] -> from i-1 last column -> insert one vertical domino or horizontal domino possible
        //  so 2 * dp[i-1]
        
        // and now after 2 , there is possiblity to place trimino also , we need exactly 3 columns to place L shape tiles
        //  so dp[i-3]
        
        // it becomes dp[i] = dp[i-1] * 2 + dp[i-3]

        int n = 4;

        int dp[] = new int [n+1];

        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2;
        for(int i = 3; i <= n; i++){
            dp[i] = (2 * dp[i-1] + dp[i-3]); 
        }
        
        System.out.println(dp[n]);
    }
}
