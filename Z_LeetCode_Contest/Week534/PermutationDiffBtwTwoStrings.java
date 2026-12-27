package Z_LeetCode_Contest.Week534;

import java.util.ArrayList;

public class PermutationDiffBtwTwoStrings {

    // permutation diff is if a occured at index 1 in s and 3 in t then difference is 3 - 1 = 2
    //  now we have to combine all calculations to find permutation difference

    // and a can occur in more than one time , so we list and count to find which char we calculating

    // example , a - 0, 1 in string s and a - 1, 3 in t
    // while calculating we use count , intially 0 , trigers 0 in s and 1 in t because arr[a].get(count[a]) we use
    //  so diff is 1-0 = 1 and next time count for a increases to 1
    // now, a - 1 in s and a- 3 in t because arr[a].get(count[a]) here is 1 
    //  so diff is 3 - 1 = 2 and total for a is 2 + 1 = 3

    // in this way we can handle the duplicate occurences
    
    public static void main(String [] args){
        String s = "abc";
        String t = "bac";

        long ans = findDiff(s, t);
        System.out.println(ans);
    }

    public static long findDiff(String s , String t){
        ArrayList<Integer> [] arr = new ArrayList[26];

        for(int i = 0 ; i < 26; i++){
            arr[i] = new ArrayList<>();
        }

        for(int i = 0; i < s.length(); i++){
            arr[s.charAt(i) - 'a'].add(i);
        }

        int [] count = new int [26];

        long ans = 0;

        for(int j = 0; j < t.length(); j++){
            int ch = t.charAt(j)-'a';

            int i = arr[ch].get(count[ch]);

            ans += Math.abs(i - j);

            count[ch]++;
        }

        return ans;
    }
}
