package fr.rmrtechs.kata.heap.laststoneweight;

import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.reverseOrder());

        for (int stone : stones) {
            heap.add(stone);
        }

        while (heap.size() > 2) {
            int y = heap.remove();
            int x = heap.remove();

            if (x != y) {
                heap.add(y - x);
            }
        }

        return heap.isEmpty() ? 0 : heap.peek();
    }
}
