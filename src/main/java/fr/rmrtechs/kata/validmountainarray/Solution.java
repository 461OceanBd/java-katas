package fr.rmrtechs.kata.validmountainarray;

class Solution {
    public boolean validMountainArray(int[] arr) {
        if (arr.length < 3) {
            return false;
        }

        boolean ascent = false;
        boolean descent = false;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                return false;
            }

            if (arr[i] > arr[i - 1]) {
                if (descent) {
                    return false;
                }
                ascent = true;
            }

            if (arr[i] < arr[i - 1]) {
                descent = true;
            }
        }

        return ascent && descent;
    }
}
