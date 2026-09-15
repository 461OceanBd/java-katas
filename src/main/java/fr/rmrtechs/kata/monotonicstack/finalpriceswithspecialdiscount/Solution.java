package fr.rmrtechs.kata.monotonicstack.finalpriceswithspecialdiscount;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] finalPrices(int[] prices) {
        int[] result = prices.clone();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < prices.length; i++) {
            int currentPrice = prices[i];

            while (!stack.isEmpty()) {
                int previousIndex = stack.peek();
                int previousPrice = prices[previousIndex];

                if (previousPrice < currentPrice) {
                    break;
                }

                stack.pop();
                result[previousIndex] = previousPrice - currentPrice;
            }

            stack.push(i);
        }

        return result;
    }
}
