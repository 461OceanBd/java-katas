package fr.rmrtechs.kata.monotonicstack.dailytemperatures;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < temperatures.length; i++) {
            int currentTemperature = temperatures[i];

            while (!stack.isEmpty()) {
                int previousIndex = stack.peek();

                if (temperatures[previousIndex] >= currentTemperature) {
                    break;
                }

                stack.pop();
                result[previousIndex] = i - previousIndex;
            }

            stack.push(i);
        }

        return result;
    }
}
