package Arrays.ArraysRevision;
import java.util.*;

public class MajorityElement {
    public static void main(String [] args){
        int [] arr = {2,2,1,1,1,1,1,1,1,1,1,1,1,2,2};

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            map.put(arr[i], map.getOrDefault(arr[i],0)+1);
        }
        int max = -1;
        int ans = -1;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            int val = entry.getValue();
            if(val > max){
                max = val;
                ans = entry.getKey();
            }
        }
        System.out.println(ans);


        // leetcode gurentees the majority element has repeated n/2 times

        Arrays.sort(arr);
        System.out.println(arr[arr.length/2]);
    }
}
