import java.io.*;
import java.util.*;
import java.lang.Math;

public class Solution {
    public static int diffArray(int n, List<Integer> A, int k) {
        // Use a HashSet to store unique elements
        HashSet<Integer> set = new HashSet<>(A);

        // Keep processing until no new elements are added
        boolean modified = true;
        while (modified) {
            modified = false;
            // Convert to list to iterate over current elements
            List<Integer> currentElements = new ArrayList<>(set);
            int size = currentElements.size();

            // Check all pairs
            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    int diff = Math.abs(currentElements.get(i) - currentElements.get(j));

                    // If diff is not 0 and not already in set, add it
                    if (diff > 0 && !set.contains(diff)) {
                        set.add(diff);
                        modified = true;
                    }
                }
            }
        }

        // Check if we have at least k elements
        if (set.size() < k) {
            return -1;
        }

        // Sort the set and return k-th smallest (1-indexed)
        List<Integer> sortedList = new ArrayList<>(set);
        Collections.sort(sortedList);

        return sortedList.get(k - 1);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = Integer.parseInt(scan.nextLine().trim());
        List<Integer> A = new ArrayList<>(n);
        for (int j = 0; j < n; j++) {
            A.add(Integer.parseInt(scan.nextLine().trim()));
        }
        int k = Integer.parseInt(scan.nextLine().trim());
        int result = diffArray(n, A, k);
        System.out.println(result);
        scan.close();
    }
}
