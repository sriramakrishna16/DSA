package Z_LeetCode_Contest.Week534;

public class MaximumReachableLevel {
    public static void main(String [] args){
        int x = 68;
        int fastRate = 2;
        int slowRate = 5;
        int t = 9;
        int maxReach = maxLevel(x, fastRate, slowRate, t);
        System.out.println(maxReach);
    }
    public static int maxLevel(int x , int fastRate, int slowRate, int t){
        if(x > 100){
            return x;
        }

        while(x < 70 && t >= fastRate){
            x = x + 1;
            t -= fastRate;
        }

        while(x < 100 && t >= slowRate){
            x = x + 1;
            t -= slowRate;
        }
        return x;
    }
}
