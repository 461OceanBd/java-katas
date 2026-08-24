package fr.rmrtechs.kata.shufflethearray;

public class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[nums.length];
        for (int i = 0; i < n; i++) {
            res[2 * i] = nums[i];       // élément de la 1ère partie
            res[2 * i + 1] = nums[i + n];   // élément de la 2ème partie
        }
        return res;
    }
}
