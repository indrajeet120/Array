package dsa;

import java.util.HashSet;

public class paireSum {
//   public static boolean pair(int arr[] , int target){
//     HashSet<Integer> set = new HashSet<>();

//     for(int i=0; i<arr.length; i++){
//         int dif =  target - arr[i];

//         if(set.contains(dif)){
//             return true;
//         }
//         set.add(arr[i]);
//     }
//     return false;

//}

//two pointer approach---------------------
    public static boolean pair(int arr[], int target){
        int n = arr.length;
        int i;
        for(i=0; i<arr.length-1; i++){

           if(arr[i]> arr[i+1]){
            break;
           }
        }
           int l = (i+1)%n;
            int r = i;
            while (l!=r) {
                if(arr[l]+arr[r] == target){
                    return true;
                }
                if(arr[l]+arr[r]< target){
                    l = (l+1)%n;
                }else{
                    r = (r-1+n)%n;
                }
                
            }

        
        return false;
    }

    public static void main(String[] args) {
        int arr[] = {11,15,6,8,9,10};
        int target = 16;

        if(pair(arr, target)){
            System.out.println("true");
        }else{
            System.out.println("false");
        }

    }
}
