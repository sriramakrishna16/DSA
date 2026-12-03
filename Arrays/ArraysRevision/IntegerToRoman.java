package Arrays.ArraysRevision;

public class IntegerToRoman {
    public static void main(String [] args){
        int num = 3999;
        // problem given number that we have to convert into roman symbola
        // constraint num can be upto 3999
        
        int [] values = {1000,900,500,400,100,90,50,40,10,9,5,4,1};
        String [] symbols = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i < values.length; i++){
            while(num >= values[i]){
                sb.append(symbols[i]);
                num -= values[i];
            }
        }
        System.out.println(sb.toString());

    }
}
