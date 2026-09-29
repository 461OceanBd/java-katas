package fr.rmrtechs.kata.heap.constructtargertarraywithmultiplesums;

import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;

        for (int num : target) {
            sum += num;
            pq.offer((long) num);
        }

        while (true) {
            long max = pq.poll();

            if (max == 1) {
                return true;
            }


            long rest = sum - max;

            if (rest == 0 || max <= rest) {
                return false;
            }

            if (rest == 1) {
                return true;
            }

            long previous = max % rest;

            if (previous == 0) {
                return false;
            }

            pq.offer(previous);

            sum = rest + previous;
        }
    }

    public static void main(String[] args) {
        int[] target1 = {9, 3, 5};
        int[] target2 = {6, 5, 4};
        Solution solution = new Solution();
        IO.println("------------ target1 ---------------");
        IO.println("target1: " + solution.isPossible(target1));
        IO.println("------------ target2 ---------------");
        IO.println("target2: " + solution.isPossible(target2));
    }
}
