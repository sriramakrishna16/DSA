package Arrays.ArraysRevision;
import java.util.Arrays;

public class ProductOfArrayExceptSelf {
    public static void main(String [] args){

        int [] nums = {1,2,3,4};

        int [] ans = new int [nums.length];

        // brute force 

        // for(int i = 0 ; i < nums.length; i++){
        //     int prod = 1;
        //     for(int j = 0 ; j < nums.length; j++){
        //         if(i == j){
        //             continue;
        //         }
        //         prod *= nums[j];
        //     }
        //     ans[i] = prod;
        // }

        // System.out.println(Arrays.toString(ans));

        // optimised way using prefix and suffix

        int [] prefix = new int[nums.length];

        prefix[0] = 1;

        for(int i = 1; i < nums.length; i++){
            prefix[i] = prefix[i-1] * nums[i-1];
        }

        System.out.println(Arrays.toString(prefix));

        int right = 1;
        for(int i = nums.length - 1; i >= 0 ; i--){
            prefix[i] *= right;
            right = right * nums[i];
        }

        System.out.println(Arrays.toString(prefix));

    }
}
