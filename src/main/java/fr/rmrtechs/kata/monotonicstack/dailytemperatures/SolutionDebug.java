package fr.rmrtechs.kata.monotonicstack.dailytemperatures;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class SolutionDebug {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < temperatures.length; i++) {
            int currentTemperature = temperatures[i];

            System.out.println("\n--- i = " + i + ", temperature = " + currentTemperature + " ---");
            System.out.println("Stack avant : " + stack);

            while (!stack.isEmpty()) {
                int previousIndex = stack.peek();
                int previousTemperature = temperatures[previousIndex];

                System.out.println(
                        "Compare " + previousTemperature +
                                " (index " + previousIndex + ")" +
                                " avec " + currentTemperature
                );

                if (previousTemperature >= currentTemperature) {
                    System.out.println("-> Pas plus chaud, BREAK");
                    break;
                }

                stack.pop();
                result[previousIndex] = i - previousIndex;

                System.out.println(
                        "-> " + currentTemperature +
                                " est plus chaud : POP index " + previousIndex +
                                ", result[" + previousIndex + "] = " +
                                result[previousIndex]
                );
            }

            stack.push(i);

            System.out.println("Stack après : " + stack);
            System.out.println("Result : " + Arrays.toString(result));
        }

        return result;
    }

    public static void main(String[] args) {
        int[] temperatures = {100, 99, 98, 97, 96, 95, 101};

        SolutionDebug solution = new SolutionDebug();

        int[] result = solution.dailyTemperatures(temperatures);

        System.out.println("\n====================");
        System.out.println("Temperatures : " + Arrays.toString(temperatures));
        System.out.println("Result       : " + Arrays.toString(result));
    }
}
