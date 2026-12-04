package Arrays.ArraysRevision;

public class JumpGame2 {

    // problem given an array that indicates the forward jump , so we can jump and reach the last index n - 1
    // we ahve return how many steps take to reach n - 1
    // problem assumes that we can reach n - 1 with all given test cases.

    // so we have to thing that the steps it take, instead of thinking it can reach last index or not.... that literally 
    // moves in wrong direction and can leads to unefficiet complex code.

    // so only three variable are needed for this solution
    // 1 -> steps actual steps taken
    // 2 -> furtherst what is actual maximum end we can reach after taking step 
    // 2 -> currentEnd after taking the step, what is our end , so that all middle elemnts are accessible without 
    //      incrementing step

    /* example : 4, 3 , 1, 5
            steps = 0 , furtherest = 0, currentEnd = 0
            taking first step , furthest = index + 4 : steps = 0 + 4 = 4 
            currentend -> i is 0 initailly , so currentEnd also 0 , then if i == currentEnd
            step++ -> step = 1, currentEnd = furthest = 4 so all middle elements accessable in one step
            so until we reach currentEnd , we cannot perform step++

            so in one step we can reach n - 1 
    */

    public static void main(String [] args){
        int [] nums = {2,3,1,1,4};

        int steps = 0;
        int currentEnd = 0;
        int furthest = 0;

        for(int i = 0 ; i < nums.length - 1; i++){
            furthest = Math.max(furthest , i + nums[i]);

            if(i == currentEnd){
                if(currentEnd == furthest){
                    steps = -1;
                    break;
                }
                steps++;
                currentEnd = furthest;
            }
        }

        System.out.println(steps);
    }
}
