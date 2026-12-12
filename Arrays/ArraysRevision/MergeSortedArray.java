package Arrays.ArraysRevision;
import java.util.Arrays;

public class MergeSortedArray {
    public static void main(String [] args){
        int nums1 [] = {1,2,3,0,0,0};
        int m = 3;
        int nums2 [] = {1,5,6};
        int n = 3;

        // direct solution
        
        // int j = 0;
        // for(int i = m ; i < nums1.length; i++){
        //     nums1[i] = nums2[j];
        //     j++;
        // }

        // Arrays.sort(nums1);

        // System.out.println(Arrays.toString(nums1));

        // three pointers approach

        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while(i >= 0 && j >= 0){
            if(nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
            }else{
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }

        while(j >= 0){
            nums1[k] = nums2[j];
            k--;
            j--;
        }

        System.out.println(Arrays.toString(nums1));
    }

    

}
