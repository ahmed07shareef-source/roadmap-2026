// Problem: Merge Sorted Array (LeetCode 88)
// Topic: Arrays, three pointers, merge from the end
// Approach: i = last valid element of nums1, j = last element of nums2, k = last index of nums1.
//           Put the larger of nums1[i] and nums2[j] at index k, then move that pointer and k left.
// Why from the end: the empty space is at the end of nums1, so we never overwrite
//           a value we still need. Merging from the front would overwrite nums1 elements.
// Time: O(m + n)   Space: O(1)
// Edge cases: n = 0, m = 0, every nums2 value smaller than nums1
// Note: loop runs while j >= 0, because leftover nums1 elements are already in place

import java.util.Arrays;

public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }

    public static void main(String[] args) {
        MergeSortedArray sol = new MergeSortedArray();

        int[] a = {1, 2, 3, 0, 0, 0};
        sol.merge(a, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(a));   // [1, 2, 2, 3, 5, 6]

        int[] b = {1};
        sol.merge(b, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(b));   // [1]

        int[] c = {0};
        sol.merge(c, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(c));   // [1]

        int[] d = {4, 5, 6, 0, 0, 0};
        sol.merge(d, 3, new int[]{1, 2, 3}, 3);
        System.out.println(Arrays.toString(d));   // [1, 2, 3, 4, 5, 6]
    }
}