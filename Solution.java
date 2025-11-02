import java.io.*;
import java.util.*;
import java.lang.Math;

public class Solution {
    public static int diffArray(int n, List<Integer> A, int k) {
        // Use a set to store unique elements
        Set<Integer> resultSet = new HashSet<>(A);
        
        // Keep adding differences until no new elements are added
        boolean modified = true;
        while (modified) {
            modified = false;
            List<Integer> currentList = new ArrayList<>(resultSet);
            int size = currentList.size();
            
            // Check all pairs
            for (int i = 0; i < size; i++) {
                for (int j = i + 1; j < size; j++) {
                    int diff = Math.abs(currentList.get(i) - currentList.get(j));
                    
                    // If difference is not 0 and not already in set, add it
                    if (diff > 0 && !resultSet.contains(diff)) {
                        resultSet.add(diff);
                        modified = true;
                    }
                }
            }
        }
        
        // Convert set to sorted list
        List<Integer> finalArray = new ArrayList<>(resultSet);
        Collections.sort(finalArray);
        
        // Return k-th smallest (1-indexed) or -1
        if (finalArray.size() < k) {
            return -1;
        }
        
        return finalArray.get(k - 1);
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
