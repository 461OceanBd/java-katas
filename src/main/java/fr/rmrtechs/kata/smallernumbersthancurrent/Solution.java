package fr.rmrtechs.kata.smallernumbersthancurrent;

public class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] res = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int smallerNumber = 0;
            for (int num : nums) {
                if (num < nums[i]) smallerNumber++;
            }
            res[i] = smallerNumber;
        }
        return res;
    }

    // OPTI
//    public int[] smallerNumbersThanCurrent(int[] nums) {
//        int[] freq = new int[101];
//
//        // 1. Compter les occurrences de chaque valeur
//        for (int n : nums) {
//            freq[n]++;
//        }
//
//        // 2. Transformer en somme cumulée
//        // freq[i] contiendra le nombre d'éléments strictement < i
//        for (int i = 1; i <= 100; i++) {
//            freq[i] += freq[i - 1];
//        }
//
//        // 3. Pour chaque élément, la réponse est freq[nums[i]-1]
//        int[] res = new int[nums.length];
//        for (int i = 0; i < nums.length; i++) {
//            res[i] = nums[i] == 0 ? 0 : freq[nums[i] - 1];
//        }
//
//        return res;
//    }

}
