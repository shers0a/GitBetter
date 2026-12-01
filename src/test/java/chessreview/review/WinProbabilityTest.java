package chessreview.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class WinProbabilityTest {

    private static final double EPS = 1e-6;

    @Test
    void equalPositionIsFiftyPercent() {
        assertEquals(50.0, WinProbability.fromCentipawns(0), EPS);
    }

    @Test
    void knownLichessValues() {
        // valori calculate cu formula din lila
        assertEquals(59.10, WinProbability.fromCentipawns(100), 0.01);
        assertEquals(67.62, WinProbability.fromCentipawns(200), 0.01);
        assertEquals(90.11, WinProbability.fromCentipawns(600), 0.01);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 37, 150, 420, 999})
    void isSymmetric(int cp) {
        assertEquals(100.0,
                WinProbability.fromCentipawns(cp) + WinProbability.fromCentipawns(-cp), EPS);
    }

    @Test
    void isMonotonic() {
        double prev = -1;
        for (int cp = -1000; cp <= 1000; cp += 10) {
            double p = WinProbability.fromCentipawns(cp);
            assertTrue(p > prev, "nu e strict crescătoare la cp=" + cp);
            prev = p;
        }
    }

    @Test
    void clampsBeyondTenPawns() {
        assertEquals(WinProbability.fromCentipawns(1000), WinProbability.fromCentipawns(5000), EPS);
        assertEquals(WinProbability.fromCentipawns(-1000), WinProbability.fromCentipawns(-5000), EPS);
    }

    @Test
    void mateMapsToCeiling() {
        assertEquals(WinProbability.fromCentipawns(1000), WinProbability.fromMate(1), EPS);
        assertEquals(WinProbability.fromCentipawns(1000), WinProbability.fromMate(12), EPS);
        assertEquals(WinProbability.fromCentipawns(-1000), WinProbability.fromMate(-3), EPS);
        assertEquals(WinProbability.fromCentipawns(-1000), WinProbability.fromMate(0), EPS,
                "mate 0 = jucătorul la mutare e deja mat");
    }
}
