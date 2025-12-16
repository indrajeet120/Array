package dsa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class MaxAndMin {
    public static ArrayList<Integer> FindMinAndMax(int arr[]){  //O(nlogn)
        ArrayList<Integer> sorted = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            sorted.add(arr[i]);
        }

        Collections.sort(sorted);

        ArrayList<Integer> result =new ArrayList<>();
        result.add(sorted.get(0));
        result.add(sorted.get(sorted.size()-1));

        return result;
    }
    public static void main(String args[]){
        int arr[] = {3,5,4,1,9};

        ArrayList<Integer> result = FindMinAndMax(arr);
        System.out.println(result.get(0)+" "+  result.get(1));
        
    }
}
