package Arrays.ArraysRevision;

public class GasStation {
    public static void main(String [] args){
        int [] gas = {1,2,3,4,5};
        int [] cost = {3,4,5,1,2};

        // own solution

        // for(int i = 0; i < gas.length; i++){ //3
        //     int tank = 0;
        //     tank += gas[i]; //4 , 8 , 7
        //     int start = i;  // 3 , 4, 5, 
        //     while(tank >= cost[start % gas.length]){
        //         tank -= cost[start % gas.length]; //6
        //         tank += gas[(start + 1) % gas.length]; //8
        //         start++;
        //         if(start % gas.length == i){
        //             System.out.println(i);
        //             break;
        //         }
        //     }
        // }

        // optimised one
        int total = 0;
        int start = 0;
        int tank = 0;
        for(int i = 0; i<gas.length; i++){
            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;
            if(tank < 0){
                start = i+1;
                tank = 0;
            }
        }

        if(total >= 0){
            System.out.println(start);
        }else{
            System.out.println(-1);
        }
    }
}
