package dsa;

import java.util.ArrayList;
import java.util.List;

public class printAllCombiSizer {
    static void combination(int[] arr, int r ){
        List<Integer> current = new ArrayList<>();
        include(arr, r,0,current);
    }

    static void include(int arr[] , int r, int idx, List<Integer> current){
        if(current.size() == r){
            System.out.println(current);
            return;
        }

        if(idx>= arr.length){
            return;
        }

        current.add(arr[idx]);
        include(arr, r, idx+1, current);

        current.remove(current.size()-1);
        include(arr, r, idx+1, current);
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4};
        int r =2;

        combination(arr, r);
    }
}
