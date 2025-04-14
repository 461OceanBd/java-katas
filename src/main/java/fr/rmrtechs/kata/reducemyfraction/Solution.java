package fr.rmrtechs.kata.reducemyfraction;

import java.util.Arrays;

public class Solution {
    public static int[] myFraction(int[] fractions){

        // utilisation de l'algorithme d'Euclide pour déterminer le PGCD
        int[] sortedFractions = Arrays.stream(fractions).sorted().toArray();

        while (sortedFractions[0] != 0) {
            int remainder = sortedFractions[1] % sortedFractions[0];
            sortedFractions[1] = sortedFractions[0];
            sortedFractions[0] = remainder;

        }

        int pgcd = sortedFractions[1];

        return new int[]{fractions[0] / pgcd, fractions[1] / pgcd};
    }
}
