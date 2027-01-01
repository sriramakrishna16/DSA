package DynamicProgramming.DPRevision;

public class MaximumProductSubArray {
    public static void main(String [] args){
        int [] arr = {2,-3,4,-2};

        int prev = 1;
        int curr = 1;

        int max = Integer.MIN_VALUE;
        for(int i = 0 ; i < arr.length; i++){
            int num = arr[i];

            int tempMax = Math.max(num, Math.max(prev * num , curr * num));
            int tempMin = Math.min(num, Math.min(prev * num, curr * num));

            curr = tempMax; //4, 48
            prev = tempMin; //-24, 

            max = Math.max(curr, max);
        }

        System.out.println(max);
    }
}
