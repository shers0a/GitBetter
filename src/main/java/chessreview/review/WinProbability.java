package chessreview.review;

/**
 * Conversie din evaluarea engine-ului în șansă de câștig (0–100), după formula Lichess
 * ({@code lila: WinPercent.scala}).
 *
 * <p>Toate valorile sunt din perspectiva jucătorului pentru care e dată evaluarea:
 * cp pozitiv / mat pozitiv = bine pentru el.
 */
public final class WinProbability {

    /** Constanta Lichess, obținută prin fit pe partide reale. */
    static final double K = 0.00368208;

    /** Evaluările sunt limitate la ±10 pioni înainte de conversie. */
    static final int CP_CEILING = 1000;

    private WinProbability() {}

    public static double fromCentipawns(int cp) {
        int clamped = Math.clamp(cp, -CP_CEILING, CP_CEILING);
        return 50 + 50 * (2 / (1 + Math.exp(-K * clamped)) - 1);
    }

    /**
     * Mat în {@code mateIn} mutări. Pozitiv = dau eu mat, negativ = primesc mat,
     * {@code 0} = sunt deja mat (UCI: {@code score mate 0}).
     * Ca la Lichess, un mat e tratat ca ±{@value #CP_CEILING} cp.
     */
    public static double fromMate(int mateIn) {
        return fromCentipawns(mateIn > 0 ? CP_CEILING : -CP_CEILING);
    }
}
