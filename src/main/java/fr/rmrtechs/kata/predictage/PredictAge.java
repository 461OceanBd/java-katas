package fr.rmrtechs.kata.predictage;

import static java.util.stream.IntStream.of;

public class PredictAge {

    /*
     * Take a list of ages.
     * Multiply each number by itself.
     * Add them all together.
     * Take the square root of the result.
     * Divide by two.
     *
     *
     * Example :
     *
     * `predictAge(65, 60, 75, 55, 60, 63, 64, 45) === 86`
     *
     * Note: the result should be rounded down to the nearest integer.
     *
     * */


    public static Object predictAge(int ... ages) {
        return (int) Math.sqrt(of(ages).map(a->a*a).sum())/2;
    }
}
