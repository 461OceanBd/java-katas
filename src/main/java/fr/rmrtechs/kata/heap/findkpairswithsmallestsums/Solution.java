package fr.rmrtechs.kata.heap.findkpairswithsmallestsums;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(
                Comparator.comparingInt(pair -> pair[0])
        );

        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < Math.min(k, nums1.length); i++) {
            heap.add(new int[]{
                    nums1[i] + nums2[0],
                    i,
                    0
            });

            IO.println("Added pair in heap: " + nums1[i] + ", " + nums2[0]);
        }

        while (result.size() < k && !heap.isEmpty()) {

            int[] pair = heap.poll();

            int i = pair[1];
            int j = pair[2];

            result.add(List.of(nums1[i], nums2[j]));
            IO.println("Added pair in result: " + nums1[i] + ", " + nums2[j]);

            if (j + 1 < nums2.length) {
                heap.add(new int[]{
                        nums1[i] + nums2[j + 1],
                        i,
                        j + 1
                });

                IO.println("Added pair in heap: " + nums1[i] + ", " + nums2[j + 1]);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 7, 11};
        int[] nums2 = {2, 4, 6};
        int k = 5;

        Solution solution = new Solution();
        List<List<Integer>> result = solution.kSmallestPairs(nums1, nums2, k);

        System.out.println(result);
    }
}
