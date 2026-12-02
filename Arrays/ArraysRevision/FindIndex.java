package Arrays.ArraysRevision;

// pivot index is total sum left to the pivot is equal to total sum right to the pivot

public class FindIndex {
    public static void main(String [] args){
        
        // prefix method
        int nums [] = {1,7,3,6,5,6};
        /* int prefix [] = new int [nums.length + 1];
        for(int i = 0 ; i < nums.length ; i++){
            prefix[i+1] = nums[i] + prefix[i];
        }
        System.out.println(Arrays.toString(prefix));
        boolean index = false;
        int ans = 0;
        for(int i = 0; i < nums.length ; i++){
            int left = prefix[i];
            int right = prefix[nums.length] - prefix[i+1];
            if(left == right){
                ans = i;
                index = true;
            }
        }
        if(index) System.out.println(ans);
        else System.out.println(-1); */

        // total sum method

        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        int left = 0;
        for(int i = 0 ; i < nums.length; i++){
            int right = sum - left - nums[i];  //at 0, 1-> left 0 , right tot - nums[i]
            if(left == right){
                System.out.println(i);
            }
            left += nums[i];
        }
    }
}
