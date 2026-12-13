package Arrays.ArraysRevision;
import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray2 {
    public static void main(String [] args){
        // keep at most 2 duplicate elements and remove remaing and update inplace

        int [] arr = {0,0,1,1,1,1,2,2,3,4,4};

        int j = 2;
        for(int i = 2; i < arr.length ; i++){
            if(arr[i] != arr[j-2]){
                arr[j] = arr[i];
                j++;
            }
        }

        System.out.println(j);
        System.out.println(Arrays.toString(arr));
    }
}
