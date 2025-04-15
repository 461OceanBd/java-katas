package fr.rmrtechs.kata.summingnumbersdigits;

import java.util.Arrays;

public class Kata{
    public static int sumDigits(int number){

//        return String.valueOf(Math.abs(number)).chars().map(Character::getNumericValue).sum();

        return Arrays.stream(String.valueOf(number).split(""))
                .filter(c -> c.matches("\\d"))
                .mapToInt(Integer::parseInt)
                .sum();
    }
}
