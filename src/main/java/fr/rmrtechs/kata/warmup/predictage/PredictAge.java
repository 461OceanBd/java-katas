package fr.rmrtechs.kata.warmup.predictage;

import static java.util.stream.IntStream.of;

public class PredictAge {

    public static Object predictAge(int ... ages) {
        return (int) Math.sqrt(of(ages).map(a->a*a).sum())/2;
    }
}
