# Diff Array Solution - Explanation

## Problem Summary
Given an array of distinct integers, repeatedly add absolute differences between all pairs until no new elements can be added. Return the k-th smallest element or -1 if fewer than k elements exist.

## Algorithm Approach

### Step-by-Step Process:
1. **Initialize**: Start with the input array in a Set (to avoid duplicates)
2. **Iterate**: Keep finding differences between all pairs
3. **Add New Differences**: If a difference is not in the set and is > 0, add it
4. **Repeat**: Continue until no new elements are added
5. **Sort and Return**: Sort the final set and return the k-th element (1-indexed)

## Solution Code Explanation

```java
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
```

## Test Case Walkthroughs

### Test Case 1: [1, 4, 5], k=4
**Initial**: {1, 4, 5}

**Iteration 1**:
- |1-4| = 3 → Add 3: {1, 4, 5, 3}
- |1-5| = 4 → Already exists
- |4-5| = 1 → Already exists

**Iteration 2** (with {1, 3, 4, 5}):
- |1-3| = 2 → Add 2: {1, 3, 4, 5, 2}
- |1-4| = 3 → Already exists
- |1-5| = 4 → Already exists
- |3-4| = 1 → Already exists
- |3-5| = 2 → Already exists
- |4-5| = 1 → Already exists

**Iteration 3** (with {1, 2, 3, 4, 5}):
- All differences already exist (1, 2, 3, 4)

**Final sorted array**: [1, 2, 3, 4, 5]
**4th smallest**: **4** ✓

### Test Case 2: [2, 8, 10], k=3
**Initial**: {2, 8, 10}

**Iteration 1**:
- |2-8| = 6 → Add 6: {2, 8, 10, 6}
- |2-10| = 8 → Already exists
- |8-10| = 2 → Already exists

**Iteration 2** (with {2, 6, 8, 10}):
- |2-6| = 4 → Add 4: {2, 6, 8, 10, 4}
- |2-8| = 6 → Already exists
- |2-10| = 8 → Already exists
- |6-8| = 2 → Already exists
- |6-10| = 4 → Already exists
- |8-10| = 2 → Already exists

**Iteration 3** (with {2, 4, 6, 8, 10}):
- All differences already exist (2, 4, 6)

**Final sorted array**: [2, 4, 6, 8, 10]
**3rd smallest**: **6** ✓

### Test Case 3: [1, 4, 5], k=10
**Final array**: [1, 2, 3, 4, 5] (same as Test Case 1)
**Size**: 5 < 10
**Result**: **-1** ✓

## Mathematical Insight

The final array contains all multiples of GCD(all elements) up to max(array):
- Test 1: GCD(1,4,5) = 1 → All integers from 1 to 5
- Test 2: GCD(2,8,10) = 2 → All multiples of 2 from 2 to 10

## Complexity Analysis

**Time Complexity**: O(m² × iterations) where m is the final array size
- In worst case, iterations can be O(max_value)
- For practical cases with reasonable values, this is acceptable

**Space Complexity**: O(m) where m is the final array size

## Key Points

1. **Use Set**: Prevents duplicate additions
2. **Snapshot List**: Create a list from set in each iteration to avoid concurrent modification
3. **Check > 0**: Avoid adding 0 (difference of same element)
4. **1-indexed**: k=1 means first smallest, so use `get(k-1)`
5. **Early Exit**: Return -1 if final size < k
