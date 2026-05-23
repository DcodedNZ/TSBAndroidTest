package co.nz.tsb.interview.bankrecmatchmaker.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import co.nz.tsb.interview.bankrecmatchmaker.model.MatchItem;

public class FindMatchViewModel extends ViewModel {

    private final double[] mockTotals = {249.00, 618.50, 495.00, 234.00, 250.0, 108.60, 216.99, 181.25, 170.50, 411.35};
    private final MutableLiveData<List<MatchItem>> matchItems = new MutableLiveData<>();
    private final MutableLiveData<Double> currentTarget = new MutableLiveData<>();

    public FindMatchViewModel() {
        matchItems.setValue(buildMockData());
    }

    public LiveData<List<MatchItem>> getMatchItems() {
        return matchItems;
    }

    public LiveData<Double> getCurrentTarget() {
        return currentTarget;
    }

    public void setInitialTarget(double target) {
        if (currentTarget.getValue() == null) {
            currentTarget.setValue(target);
            autoSelectMatch(target);
        }
    }

    private void autoSelectMatch(double target) {
        List<MatchItem> items = matchItems.getValue();
        if (items != null) {
            double current = target;
            boolean found = false;
            for (MatchItem item : items) {
                if (Double.compare(item.getTotal(), target) == 0) {
                    item.setSelected(true);
                    current -= item.getTotal();
                    found = true;
                }
            }
            if (found) {
                currentTarget.setValue(current);
                matchItems.setValue(items); // Notify observers
            }
        }
    }

    public void updateTarget(double amount, boolean isSelected) {
        Double current = currentTarget.getValue();
        if (current != null) {
            if (isSelected) {
                currentTarget.setValue(current - amount);
            } else {
                currentTarget.setValue(current + amount);
            }
        }
    }

    private List<MatchItem> buildMockData() {
        List<MatchItem> items = new ArrayList<>();
        items.add(new MatchItem("City Limousines", "30 Aug", mockTotals[0], "Sales Invoice"));
        items.add(new MatchItem("Ridgeway University", "12 Sep", mockTotals[1], "Sales Invoice"));
        items.add(new MatchItem("Cube Land", "22 Sep", mockTotals[2], "Sales Invoice"));
        items.add(new MatchItem("Bayside Club", "23 Sep", mockTotals[3], "Sales Invoice"));
        items.add(new MatchItem("SMART Agency", "12 Sep", mockTotals[4], "Sales Invoice"));
        items.add(new MatchItem("PowerDirect", "11 Sep", mockTotals[5], "Sales Invoice"));
        items.add(new MatchItem("PC Complete", "17 Sep", mockTotals[6], "Sales Invoice"));
        items.add(new MatchItem("Truxton Properties", "17 Sep", mockTotals[7], "Sales Invoice"));
        items.add(new MatchItem("MCO Cleaning Services", "17 Sep", mockTotals[8], "Sales Invoice"));
        items.add(new MatchItem("Gateway Motors", "18 Sep", mockTotals[9], "Sales Invoice"));
        return items;
    }
}
