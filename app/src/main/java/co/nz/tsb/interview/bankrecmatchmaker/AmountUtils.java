package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.Locale;

/**
 * Float values are used for simplicity; helper methods here mitigate precision issues.
 */
public final class AmountUtils {

    private AmountUtils() {
    }

    /** Compare amounts in cents to reduce floating-point comparison errors. */
    public static boolean amountsMatch(float a, float b) {
        return Math.round(a * 100) == Math.round(b * 100);
    }

    /** Format money for display with a fixed two decimal places. */
    public static String formatAmount(float amount) {
        return String.format(Locale.US, "%.2f", amount);
    }

}
