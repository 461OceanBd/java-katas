package fr.rmrtechs.kata.queue.numberofstudentsunabletoeatlunch;

class Solution {
    public int countStudents(int[] students, int[] sandwiches) {

        int circular = 0, square = 0;
        for (int s : students) {
            if (s == 0) circular++;
            else square++;
        }

        for (int sandwich : sandwiches) {
            if (sandwich == 0) {
                if (circular == 0) break; // plus personne n'en veut
                circular--;
            } else {
                if (square == 0) break;
                square--;
            }
        }

        return circular + square;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] students = {1, 1, 1, 0, 0, 1};
        int[] sandwiches = {1, 0, 0, 0, 1, 1};
        int result = solution.countStudents(students, sandwiches);
        System.out.println("Result: " + result);
    }
}
