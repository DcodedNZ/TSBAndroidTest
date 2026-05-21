package co.nz.tsb.interview.bankrecmatchmaker;

import java.util.HashSet;
import java.util.Set;

public class MatchSelectionTracker {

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

    public float getRemainingTotal(float target) {
        return target - selectedTotal;
    }

}
