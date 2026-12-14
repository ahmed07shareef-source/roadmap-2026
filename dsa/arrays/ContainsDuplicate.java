// Problem: Contains Duplicate
// Topic: Arrays, Hashing
// Approach: HashSet. If a number is already in the set, it's a duplicate.
// Time: O(N) average   Space: O(N)
// Brute force: nested loops, O(N^2) time, O(1) space
// Edge cases: empty array, single element, all same values

import java.util.HashSet;

public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num)) {
                return true;
            }
            set.add(num);
        }

        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate sol = new ContainsDuplicate();
        System.out.println(sol.containsDuplicate(new int[]{1, 2, 3, 1}));  // true
        System.out.println(sol.containsDuplicate(new int[]{1, 2, 3, 4}));  // false
        System.out.println(sol.containsDuplicate(new int[]{5}));           // false
    }
}