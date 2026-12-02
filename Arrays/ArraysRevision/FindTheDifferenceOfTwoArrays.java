package Arrays.ArraysRevision;
import java.util.*;

// return distinct elements of nums1 and nums2 (unique which are not present in another array)

public class FindTheDifferenceOfTwoArrays {
    public static void main(String [] args){

        // hashset method

        int num1 [] = {1,2,3};
        int num2 [] = {2,4,6};

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for(int num : num1){
            set1.add(num);
        }

        for(int num : num2){
            set2.add(num);
        }

        List<List<Integer>> ans = new ArrayList<>();
        ans.add(new ArrayList<>());
        for(int i = 0; i < num1.length; i++){
            if(!set2.contains(num1[i])){
                ans.get(0).add(num1[i]);
            }
        }

        ans.add(new ArrayList<>());
        for(int i = 0; i < num2.length; i++){
            if(!set1.contains(num2[i])){
                ans.get(1).add(num2[i]);
            }
        }

        System.out.println(ans);

    }
}
