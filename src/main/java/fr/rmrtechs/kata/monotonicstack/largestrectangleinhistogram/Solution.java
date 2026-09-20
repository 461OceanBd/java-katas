package fr.rmrtechs.kata.monotonicstack.largestrectangleinhistogram;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class Solution {
    public int largestRectangleArea(int[] heights) {

        int maxArea = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= heights.length; i++) {

            System.out.println("\uD83E\uDD2F tour : " + (i + 1) );
            System.out.println("stack : " + stack );


            int currentHeight = (i == heights.length) ? 0 : heights[i];

            while (!stack.isEmpty() && heights[stack.peek()] > currentHeight) {

                System.out.println("while : " + "barre analysée : " + stack.peek() );

                int index = stack.pop();
                int height = heights[index];

                int width = stack.isEmpty()
                        ? i
                        : i - stack.peek() - 1;

                System.out.println("calcul width area : i = " + i + ". Stack.peek = " + stack.peek());

                System.out.println("area : " + (height * width) + " maxArea : " + maxArea);

                maxArea = Math.max(maxArea, height * width);
            }

            if (i < heights.length) {
                stack.push(i);

                System.out.println("stack à la fin du tour : " + stack);
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int[] heights = {2, 1, 5, 6, 2, 3};

        Solution solution = new Solution();

        int result = solution.largestRectangleArea(heights);

        System.out.println("\n====================");
        System.out.println("Heights : " + Arrays.toString(heights));
        System.out.println("Result  : " + result);
    }
}
