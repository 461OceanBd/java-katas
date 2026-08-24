package fr.rmrtechs.kata.setmismatch;

class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] freq = new int[nums.length + 1];
        int[] res  = new int[2];

        for (int n : nums) {
            freq[n]++;
        }

        for (int i = 1; i < freq.length; i++) {
            if (freq[i] == 2) res[0] = i; // le doublon
            if (freq[i] == 0) res[1] = i; // le manquant
        }

        return res;

    }
}
