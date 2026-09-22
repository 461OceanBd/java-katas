package fr.rmrtechs.kata.monotonicstack.removeduplicateletters;

import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public String removeDuplicateLetters(String s) {
        int[] count = new int[26];

        // Combien de fois chaque lettre apparaît
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }

        Deque<Character> stack = new ArrayDeque<>();
        boolean[] used = new boolean[26];

        for (char c : s.toCharArray()) {

            count[c - 'a']--;

            // Déjà présente dans le résultat
            if (used[c - 'a']) {
                continue;
            }

            // On retire les lettres qui :
            // 1. sont plus grandes que c
            // 2. apparaissent encore plus tard
            while (!stack.isEmpty()
                    && stack.peek() > c
                    && count[stack.peek() - 'a'] > 0) {

                char removed = stack.pop();
                used[removed - 'a'] = false;
            }

            stack.push(c);
            used[c - 'a'] = true;
        }

        // La stack est dans l'ordre inverse
        StringBuilder result = new StringBuilder();

        while (!stack.isEmpty()) {
            result.append(stack.removeLast());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String s = "cbacdcbc";

        Solution solution = new Solution();

        String result = solution.removeDuplicateLetters(s);

        System.out.println("\n====================");
        System.out.println("Input string : " + s);
        System.out.println("Output string  : " + result);
    }
}
