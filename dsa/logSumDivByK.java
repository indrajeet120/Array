package dsa;

import java.util.HashMap;

public class logSumDivByK { // tc = O(n*2)
    // public static int langestsubarr(int arr[] , int k){
    //     int n= arr. length;
    //     int res =0;
    //     for(int i=0; i<n ; i++){
    //         int sum =0;
    //         for(int j=i; j<n; j++){
    //             sum =  (sum+arr[j])%k;

    //             if(sum == 0){
    //                 res =  Math.max(res, j-i+1);
    //             }
    //         }
    //     }
    //     return res;
    // }



    // another methods-------
    public static int langestsubarr(int arr[] , int k){
     HashMap<Integer, Integer> map = new HashMap<>();
    map.put(0, -1); // remainder 0 at index -1

    int prefix = 0, maxLen = 0;

    for (int i = 0; i < arr.length; i++) {
        prefix += arr[i];
        int rem = prefix % k;

        // Handle negative remainders
        if (rem < 0)
            rem += k;

        // If remainder seen before → subarray found
        if (map.containsKey(rem)) {
            maxLen = Math.max(maxLen, i - map.get(rem));
        } else {
            // store first occurrence of this remainder
            map.put(rem, i);
        }
    }
    return maxLen;
}
    public static void main(String[] args) {
        int arr[] = {2,7,6,1,4,5};
        int k = 3;
        System.out.println(langestsubarr(arr, k));
    }
}
