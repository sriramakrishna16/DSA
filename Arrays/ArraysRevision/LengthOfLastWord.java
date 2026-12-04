package Arrays.ArraysRevision;

public class LengthOfLastWord {
    public static void main(String [] args){
        // find the length of the last word
        
        String s = "   fly   me to    the moon";

        // own solution

        /* 
        int ans = 0;
        int start = s.length() - 1;
        int end = s.length()-1;
        while(s.charAt(end) == ' '){
            end--;
        }
        start = end;
        while(s.charAt(start) != ' '){
            start--;
        }
        ans = end - start;
        System.out.println(ans); */

        // direct solution using prebuilt methods

        String [] a = s.trim().split("\\s+");
        System.out.println(a[a.length-1].length());
    }
}
