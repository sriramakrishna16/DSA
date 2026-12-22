package DPRevision;

public class JumpGame {
    public static void main(String [] args){

        // problem , given array indicates the maximum jump we can perform from index i 
        // /we have to return either we reach end index or not
        
        int [] arr = {3,2,1,1,0,3};


        // own solution time complexity O(n * m)

        boolean [] ans = new boolean [arr.length];

        ans[0] = true;

        for(int i = 0; i < arr.length - 1; i++){
            int val = arr[i];
            if(val > 0 && ans[i] == true){
                int end = i + val;
                if(end >= arr.length){
                    System.out.println(true);
                    return;
                }
                for(int j = i ; j <= end; j++){
                    ans[j] = true;
                }
            } 
        }

        System.out.println(ans[arr.length-1]);


        // we can observe that we dont need to calculate everytime , we can use maxReach variable to find in single pass

        // we only update the maximum jump we can do at every index i and if maxReach reaches arr.length we can return true

        int maxReach = 0;

        for(int i = 0; i < arr.length ; i++){
            if(i > maxReach){
                System.out.println(false);
                return;
            }

            maxReach = Math.max(arr[i] + i, maxReach);

            if(maxReach >= arr.length-1){
                System.out.println(true);
                return;
            }
        }

    }
}
