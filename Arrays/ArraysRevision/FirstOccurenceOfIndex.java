package Arrays.ArraysRevision;

public class FirstOccurenceOfIndex {
    public static void main(String [] args){

        // problem given two strings, so that we have to find the haystack string contains needle and return 
        // the starting index if haystack contains needle else return -1

        String needle = "sad";
        String haystack = "badbutsad";

        // own solution

        // int len = needle.length();
        // int ans = -1;
        // for(int i = 0; i <= haystack.length() - len; i++){
        //     int start = 0;
        //     int j = i;
        //     boolean found = false;
        //     while(needle.charAt(start) == haystack.charAt(j)){
        //         if(start == len-1){
        //             found = true;
        //             ans = i;
        //             break;
        //         }
        //         start++;
        //         j++;
        //     }
        //     if(found) break;
        // }
        // System.out.println(ans);


        // more precised one
        int h = haystack.length();
        int n = needle.length();
        if(n > h) System.out.println(-1);
        int ans = -1;
        for(int start = 0; start <= h-n; start++){
            int j = start;
            int i = 0;
            while(i < n && haystack.charAt(j) == needle.charAt(i)){
                i++;
                j++;
            }
            if(i == n){
                ans = start;
                break;
            };
        }
        System.out.println(ans);
    }
}
