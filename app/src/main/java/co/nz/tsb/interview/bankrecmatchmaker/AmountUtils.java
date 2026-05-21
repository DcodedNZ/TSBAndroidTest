package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.Locale;

/**
 * Money amounts are stored as floats in this exercise; compare in cents to avoid
 * floating-point drift when checking for an exact match.
 */
public final class AmountUtils {

    private AmountUtils() {
    }
    // comparison can fail with float
    public static boolean amountsMatch(float a, float b) {
        return Math.round(a * 100) == Math.round(b * 100);
    }

    // Display 2 decimal places for Ui Display.
    public static String formatAmount(float amount) {
        return String.format(Locale.US, "%.2f", amount);
    }

}
