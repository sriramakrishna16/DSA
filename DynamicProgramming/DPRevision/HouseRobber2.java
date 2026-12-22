package DPRevision;

public class HouseRobber2 {
    public static void main(String [] args){
        int [] houses = {1,2,3,4,5};

        int len = houses.length - 1;

        int case1 = robhouse(houses, 0, len-1);
        int case2 = robhouse(houses, 1, len);

        int ans = Math.max(case1, case2);
        System.out.println(ans);
    }

    public static int robhouse(int [] houses, int start , int end){
        int len = end - start + 1;

        int dp [] = new int [len];

        dp[0] = houses[start];
        dp[1] = Math.max(houses[start+1], dp[start]);

        for(int i = 2 ; i < len ; i++){
            int index = start + i;
            dp[i] = Math.max(dp[i-2] + houses[index], houses[index]);
        }

        return dp[len-1];
    } 
}
