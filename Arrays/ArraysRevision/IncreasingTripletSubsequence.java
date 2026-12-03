package Arrays.ArraysRevision;

public class IncreasingTripletSubsequence {
    public static void main(String [] args){
        int [] arr = {2,1,5,6};

        //if arr has i , j , k where i < j < k then return true
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for(int num : arr){
            if(num <= first){
                first = num;
            }else if (num <= second){
                second = num;
            }else{
                System.out.println(true);
                break;
            }
        }
    }
}
