package fr.rmrtechs.kata.smallestmissingmultipleofk;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Solution {
    public int missingMultiple(int[] nums, int k) {
        Arrays.sort(nums);

        for (int multiple = k; ; multiple += k) {
            if (Arrays.binarySearch(nums, multiple) < 0) {
                return multiple;
            }
        }
    }

    public int missingMultiple2(int[] nums, int k) { // plus performant O(n) vs O(n log n)
        Set<Integer> numbers = new HashSet<>();

        for (int n : nums) {
            numbers.add(n);
        }

        for (int multiple = k; ; multiple += k) {
            if (!numbers.contains(multiple)) {
                return multiple;
            }
        }
    }
}
