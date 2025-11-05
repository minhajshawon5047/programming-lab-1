import java.util.Locale;
import java.util.Random;

public class Main {
    private static final int ROWS = 9;
    private static final int COLS = 19;
    private static final Locale OUT_LOCALE = Locale.forLanguageTag("ru-RU");

    public static void main(String[] args) {
        long[] n = buildN();
        double[] x = buildX(-13.0, 10.0, COLS);
        double[][] result = new double[ROWS][COLS];
        
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                result[i][j] = computeCell(i, n[i], x[j]);
            }
        }
        
        printMatrix(result);
    }

    private static long[] buildN() {
        long[] n = new long[ROWS];
        long val = 6;
        for (int i = 0; i < ROWS; i++, val += 2) {
            n[i] = val;
        }
        return n;
    }

    private static double[] buildX(double min, double max, int len) {
        double[] x = new double[len];
        Random rnd = new Random();
        double span = max - min;
        for (int i = 0; i < len; i++) {
            x[i] = min + rnd.nextDouble() * span;
        }
        return x;
    }

    public static double computeCell(int i, long ni, double x) {
        if (ni == 14L) {
            double inner = Math.exp(Math.pow(x, 2.0) / (i + 1.0));
            return Math.atan(Math.sin(inner));
        }

        if (ni == 6L || ni == 10L || ni == 16L || ni == 22L) {
            return Math.cos(Math.sin(x)) + 0.75;
        }

        double sinSquared = Math.pow(Math.sin(Math.asin(Math.sin(x))), 2.0);
        double base = (3.0 / Math.abs(x)) / (2.0 * Math.PI);
        double exponent = Math.cbrt(x) / x;
        double powerTerm = Math.pow(base, exponent);
        return Math.log(sinSquared) * (2.0 + powerTerm);
    }

    private static void printMatrix(double[][] m) {
        for (double[] row : m) {
            for (int j = 0; j < row.length; j++) {
                System.out.printf(OUT_LOCALE, "%7.4f", row[j]);
                if (j < row.length - 1) System.out.print(" ");
            }
            System.out.println();
        }
    }
}
