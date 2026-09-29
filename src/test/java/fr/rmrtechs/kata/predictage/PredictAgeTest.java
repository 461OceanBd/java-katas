package fr.rmrtechs.kata.predictage;

import static org.junit.jupiter.api.Assertions.*;

import fr.rmrtechs.kata.warmup.predictage.PredictAge;
import org.junit.jupiter.api.Test;

public class PredictAgeTest {

    @Test
    void testPredictAge() {
        assertEquals(86, PredictAge.predictAge(65,60,75,55,60,63,64,45));
        assertEquals(79, PredictAge.predictAge(32,54,76,65,34,63,64,45));
    }
}
