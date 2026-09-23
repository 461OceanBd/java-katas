package fr.rmrtechs.kata.stack.buildarraystackoperations;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> operations = new ArrayList<>();
        int targetIndex = 0;

        for (int i = 1; i <= n; i++) {
            if (target[targetIndex] == i) {
                operations.add("Push");
                targetIndex++;
            } else {
                operations.add("Push");
                operations.add("Pop");
            }

            if (targetIndex == target.length) {
                break;
            }
        }
        return operations;
    }
}
