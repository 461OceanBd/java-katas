package fr.rmrtechs.kata.notprimenumbers;

import java.util.ArrayList;
import java.util.List;

import static java.math.BigInteger.valueOf;
import static java.util.stream.IntStream.range;

public class Solution {

    public static List<Integer> notPrimes(int a, int b) {

//        return range(a, b).boxed().filter(i -> (i + "").matches("[2357]+") && !valueOf(i).isProbablePrime(9)).toList(); // Very clever solution
        List<Integer> res = new ArrayList<>();

        for (int i = a; i < b; i++) {
            if (isPrime(i)) continue;

            boolean allDigitsPrimes = true;
            char[] digits = String.valueOf(i).toCharArray();
            for (char c : digits) {
                if (!isPrime(Character.getNumericValue(c))) {
                    allDigitsPrimes = false;
                    break;
                }
            }
            if (allDigitsPrimes) res.add(i);
        }
        return res;
    }

    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        if (number == 2) return true;
        if (number % 2 == 0) return false;

        int limit = (int) Math.sqrt(number);
        for (int i = 3; i <= limit; i += 2) {
            if (number % i == 0) return false;
        }
        return true;
    }
}
