package DynamicProgramming.DPRevision;

public class DecodeWays {
    public static void main(String [] args){

        // problem , to find the total no of ways to decode the given string
        // 1-A, 2-B ..... if string = 12 then two to decode 1 -> AB(1,2) and  2-> L as (single 12)

        String input = "50";

        // brute force approach 
        DecodeWays obj = new DecodeWays();
        int ans = obj.backtrack(input, 0);
        System.out.println(ans);

        // optimised way

        if(input.length() == 0 || input.charAt(0) == '0'){
            System.out.println("Invalid string" + 0 + " ways");
            return;
        }

        int dp [] = new int [input.length() + 1];

        dp[0] = 1;
        dp[1] = 1;

        for(int i = 2 ; i <= input.length(); i++){
            int curr = input.charAt(i-1);
            int prev = input.charAt(i-2);

            if(curr != '0'){
                dp[i] += dp[i-1]; 
            }

            int num = (prev - '0') * 10 + (curr - '0');

            if(num >= 10 && num <= 26){
                dp[i] += dp[i-2];
            }

        }

        System.out.println("dp solution : " + dp[input.length()]);

    }

    public int backtrack(String s, int index){
        if(index == s.length()){
            return 1;
        }

        if(s.charAt(index) == '0'){
            return 0;
        }

        int count = 0;

        count += backtrack(s, index+1);
        
        if(index + 1 < s.length()){
            int num = Integer.parseInt(s.substring(index, index+2));
            if(num <= 26){
                count+= backtrack(s, index+2);
            }
        }

        return count;
    }
}
