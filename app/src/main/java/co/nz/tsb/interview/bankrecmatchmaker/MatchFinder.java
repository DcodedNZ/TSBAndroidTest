package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.List;

public final class MatchFinder {

    private MatchFinder() {
    }

    /**
     * Auto-selection is applied only when there is a single exact match to avoid ambiguity.
     *
     * the sole exact match, or null if zero or more than one match
     */
    public static MatchItem findUniqueExactMatch(List<MatchItem> items, float target) {
        MatchItem match = null;
        int matchCount = 0;
        for (MatchItem item : items) {
            if (AmountUtils.amountsMatch(item.getTotal(), target)) {
                match = item;
                matchCount++;
                if (matchCount > 1) {
                    return null; // More than one match — do not auto-select
                }
            }
        }
        return matchCount == 1 ? match : null;
    }

}
