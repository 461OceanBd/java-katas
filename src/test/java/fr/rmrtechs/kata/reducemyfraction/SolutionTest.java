package fr.rmrtechs.kata.reducemyfraction;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SolutionTest {

    @Test
    void testReduce() {
        assertArrayEquals(new int[]{4, 5}, Solution.myFraction(new int[]{4, 5}));
        assertArrayEquals(new int[]{4, 1}, Solution.myFraction(new int[]{12, 3}));
        assertArrayEquals(new int[]{4, 5}, Solution.myFraction(new int[]{4, 5}));
    }
}
