package fr.rmrtechs.kata.stack.evaluatereversepolishnotation;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") ||
                    token.equals("*") || token.equals("/")) {

                int last = stack.pop();
                int beforeLast = stack.pop();

                int result = switch (token) {
                    case "+" -> beforeLast + last;
                    case "-" -> beforeLast - last;
                    case "*" -> beforeLast * last;
                    case "/" -> beforeLast / last;
                    default -> throw new IllegalArgumentException("Unknown operator: " + token);
                };

                stack.push(result);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }
}
