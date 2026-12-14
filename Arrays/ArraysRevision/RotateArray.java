package Arrays.ArraysRevision;
import java.util.Arrays;

public class RotateArray {
    public static void main(String [] args){
        // problem , rotate array k times

        // optimised solution
        // first reverse the entire array -> 7,6,5,4,3,2,1
        // next reverse from k to n -> 7,6,5,1,2,3,4
        // next reverse 0 to k - 1 -> 5,6,7,1,2,3,4


        int [] arr = {1,2,3,4,5,6,7};
        int k = 3;

        // O(n) space solution

        // int [] ans = new int [arr.length];
        // k %= arr.length;
        // for(int i = 0 ; i < arr.length; i++){
        //     ans[(i+k)%arr.length] = arr[i];
        // }
        // System.out.println(Arrays.toString(ans));

        // O(1) space solution

        // first reverse the entire array

        for(int i = 0; i < arr.length/2 ; i++){
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        System.out.println(Arrays.toString(arr));

        // reverse the 0 to k elements 

        for(int i = 0 ; i < k / 2; i++){
            int temp = arr[i];
            arr[i] = arr[k-i-1];
            arr[k-i-1] = temp;
        }

        // reveser the remaining part
        int j = arr.length - 1;
        for(int i = k; i < (arr.length + k) / 2; i++){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--;
        }

        System.out.println(Arrays.toString(arr));
    }
}
