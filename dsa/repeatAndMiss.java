package dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.*;

public class repeatAndMiss {

    
 

    public static ArrayList<Integer> repeatedNumber(List<Integer> A) {
        int n = A.size();
        int[] freq = new int[n + 1];

        int repeated = -1, missing = -1;

        // Step 1: count frequency of numbers
        for (int x : A) {
            freq[x]++;
        }

        // Step 2: find repeated and missing
        for (int i = 1; i <= n; i++) {
            if (freq[i] == 2) {
                repeated = i;
            }
            if (freq[i] == 0) {
                missing = i;
            }
        }

        ArrayList<Integer> result = new ArrayList<>();
        result.add(repeated);
        result.add(missing);
        return result;
    }

    public static void main(String[] args) {

        // Example input
        List<Integer> A = Arrays.asList(3, 1, 2, 5, 3);

        ArrayList<Integer> ans = repeatedNumber(A);

        System.out.println("Repeated = " + ans.get(0));
        System.out.println("Missing  = " + ans.get(1));
    }
}
