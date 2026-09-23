package fr.rmrtechs.kata.stack.exclusivetimeoffunctions;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int prevTime = 0;

        for (String log : logs) {
            String[] parts = log.split(":");

            int functionId = Integer.parseInt(parts[0]);
            String type = parts[1];
            int time = Integer.parseInt(parts[2]);


            if (log.contains("start")) {

                if (!stack.isEmpty()) {
                    result[stack.peek()] += time - prevTime;
                }
                stack.push(functionId);
                prevTime = time;
            }

            else {
                result[stack.peek()] += time - prevTime + 1;
                stack.pop();
                prevTime = time + 1;
            }

        }

        return result;
    }
}
