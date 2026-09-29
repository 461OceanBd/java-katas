package fr.rmrtechs.kata.warmup.findclosesttozero;

public class Solution {
    public int findClosestToZero(int[] temperatures) {
        int closest = Integer.MAX_VALUE;

        for (int temperature : temperatures) {
            int distance = Math.abs(temperature);
            int closestDistance = Math.abs(closest);

            if (distance < closestDistance
                    || (distance == closestDistance && temperature > closest)) {
                closest = temperature;
            }
        }

        return closest;
    }
}
