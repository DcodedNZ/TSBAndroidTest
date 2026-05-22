package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.HashSet;
import java.util.Set;

/**
 * Tracks which items are selected and their running total.
 * Remaining amount is derived from the target elsewhere, not stored here, to avoid state inconsistencies.
 */
public class MatchSelectionTracker {

    // Item identity uses stable {@link MatchItem#getId()}, not list position.
    private final Set<MatchItem> selectedItems = new HashSet<>();
    private float selectedTotal;

    public void setSelected(MatchItem item, boolean selected) {
        if (selected) {
            if (selectedItems.add(item)) {
                selectedTotal += item.getTotal();
            }
        } else if (selectedItems.remove(item)) {
            selectedTotal -= item.getTotal();
        }
    }

    public boolean isSelected(MatchItem item) {
        return selectedItems.contains(item);
    }

    public float getSelectedTotal() {
        return selectedTotal;
    }

    /** Remaining total derived from target minus selected items (not stored separately). */
    public float getRemainingTotal(float target) {
        return target - selectedTotal;
    }

}
