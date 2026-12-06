package Arrays.ArraysRevision;

public class LongestCommonPrefix {

    // problem to find the common prefix in the array of strings
    public static void main(String [] args){

        String words[] = {"flower","flow","flight"};

        boolean found = false;

        for(int i = 0; i < words[0].length(); i++){
            char ch = words[0].charAt(i);
            for(int j = 1 ; j < words.length; j++){
                if(i == words[j].length() || ch != words[j].charAt(i)){
                    System.out.println(words[0].substring(0,i));
                    found = true;
                }
            }
            if(found) break;
        }
    }
}
