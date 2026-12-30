package DPRevision;

public class LongestCommonSubsequence {
    public static void main(String [] args){
        String s1 = "a";
        String s2 = "aa";


        //own code style
        int [][] matrix = new int [s1.length()][s2.length()]; 

        for(int i = 0 ; i < s1.length(); i++){
            for(int j = 0; j < s2.length() ; j++){
                int val = 0;
                if(s1.charAt(i) == s2.charAt(j)){
                    if(i != 0 && j != 0){
                        matrix[i][j] = matrix[i-1][j-1]+1;
                    }else{
                        matrix[i][j] = 1;
                    }
                }else{
                    int top = (i > 0) ? matrix[i-1][j] : 0;
                    int left = (j > 0) ? matrix[i][j-1] : 0;

                    matrix[i][j] = Math.max(top, left);
                }
            }
        }

        System.out.println(matrix[s1.length() - 1][s2.length() - 1]);


        // more cleaner code
        // by using extra row and column to handle at 0 index.
        
        int m = s1.length();
        int n = s2.length();

        int [][] dp = new int [m + 1][n + 1];

        for(int i = 1; i<=m; i++){
            for(int j = 1; j<= n; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }

        System.out.println(dp[m][n]);
    }
}
