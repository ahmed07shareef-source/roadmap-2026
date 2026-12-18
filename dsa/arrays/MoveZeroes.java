// Problem: Move Zeroes (LeetCode 283)
// Topic: Arrays, write index (two pointers)
// Approach: copy each non-zero value to index k and move k forward, then fill the rest with 0
// Time: O(N)   Space: O(1)
// Edge cases: all zeros, no zeros, single element
// Mistake: first version used an extra array and printed instead of modifying nums

import java.util.Arrays;

public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        int N = nums.length;
        int k = 0;

        for (int num : nums) {
            if (num != 0) {
                nums[k] = num;
                k++;
            }
        }

        while (k < N) {
            nums[k] = 0;
            k++;
        }
    }

    public static void main(String[] args) {
        MoveZeroes sol = new MoveZeroes();

        int[] a = {0, 1, 0, 3, 12};
        sol.moveZeroes(a);
        System.out.println(Arrays.toString(a));   // [1, 3, 12, 0, 0]

        int[] b = {0};
        sol.moveZeroes(b);
        System.out.println(Arrays.toString(b));   // [0]

        int[] c = {1, 2, 3, 4};
        sol.moveZeroes(c);
        System.out.println(Arrays.toString(c));   // [1, 2, 3, 4]
    }
}