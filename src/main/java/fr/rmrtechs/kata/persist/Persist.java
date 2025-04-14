package fr.rmrtechs.kata.persist;

public class Persist {

    public static int persistence(long n) {

        int iteration = 0;

        while (n >= 10) {
            long product = 1;
            while (n > 0) {
                product *= n % 10;
                n /= 10;
            }
            n = product;
            iteration++;
        }

        return iteration;
    }
}
