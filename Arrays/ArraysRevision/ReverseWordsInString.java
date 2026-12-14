package Arrays.ArraysRevision;

public class ReverseWordsInString {
    public static void main(String [] args){
        String text = "   the sky is blue   ";
        text = text.trim();

        // direct way using split into array
        // String [] arr = text.split("\\s+");
        // System.out.println(text);

        // StringBuilder sb = new StringBuilder();
        // for(int i = arr.length - 1; i >=0 ; i--){
        //     sb.append(arr[i]);
        //     sb.append(" ");
        // }
        // System.out.println(sb);

        int i = text.length() - 1;
        String ans = "";
        while(i >= 0){
            while(i >= 0 && text.charAt(i) == ' '){
                i--;
            }
            int j = i;
            while(j >= 0 && text.charAt(j) != ' '){
                j--;
            }
            if (i >= 0){
                ans += text.substring(j+1, i+1);
                ans += " ";
                i = j;
            }
        }
        System.out.println(ans);
    }
}
