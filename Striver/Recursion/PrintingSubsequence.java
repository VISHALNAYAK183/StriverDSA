
import java.util.*;

class Solution {

    public void printSubsequences(int ind, int[] arr, List<Integer> ds) {

        // Base condition
        if (ind >= arr.length) {
            System.out.println(ds);
            return;
        }

        // Take
        ds.add(arr[ind]);
        printSubsequences(ind + 1, arr, ds);

        // Backtrack (remove the last added element)
        ds.remove(ds.size() - 1);

        // Not Take
        printSubsequences(ind + 1, arr, ds);
    }
}

public class PrintingSubsequence {

    public static void main(String[] args) {

        Solution sol = new Solution();

        int[] arr = {3, 1, 2};

        sol.printSubsequences(0, arr, new ArrayList<>());
    }
}
