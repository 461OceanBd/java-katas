package fr.rmrtechs.kata.maxconsecutiveones;

public class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int now = 0;
        for (int num : nums) {
            if (num == 1) {
                now++;
                if (now > max) max = now;
            }
            if (num != 1)  now = 0;
        }

        return max;
    }
}
