package fr.rmrtechs.kata.array.finddisappearednumbers;

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int[] freq = new int[nums.length + 1];

        for (int n : nums) {
            freq[n]++;
        }

        List<Integer> res = new ArrayList<>();

        for (int i = 1; i < freq.length; i++) {
            if (freq[i] == 0) {
                res.add(i);
            }
        }

        return res;
    }
}
