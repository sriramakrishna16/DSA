package Arrays.ArraysRevision;
import java.util.Arrays;

public class KidsWithGreatestCandies {

    // problem given array indicates ith kid has array[i] candies
    // if each children is given all extra candies , give true to the each kid which has highest candies among all.
    
    public static void main(String [] args){
        int [] candies = {4,2,1,1,2};
        int extraCandies = 1;

        boolean [] ans = new boolean [candies.length];
        int max = candies[0];
        for(int cand : candies){
            max = Math.max(cand, max);
        }

        for(int i = 0 ; i < candies.length; i++){
            int current = candies[i] + extraCandies;
            if(current >= max){
                ans[i] = true;
            }
        }

        System.out.println(Arrays.toString(ans));
    }
}
