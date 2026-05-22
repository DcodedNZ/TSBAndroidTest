package co.nz.tsb.interview.bankrecmatchmaker;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import java.util.ArrayList;
import java.util.List;

import co.nz.tsb.interview.bankrecmatchmaker.databinding.ActivityFindMatchBinding;

public class FindMatchActivity extends AppCompatActivity {

    public static final String TARGET_MATCH_VALUE = "co.nz.tsb.interview.target_match_value";

    private ActivityFindMatchBinding binding;
    private float targetAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_find_match);
        init();
        setupRecyclerView();
    }

    
    //Initialising the Widgets and Variables
    private void init() {
        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(R.string.title_find_match);

        targetAmount = getIntent().getFloatExtra(TARGET_MATCH_VALUE, 495f);
    }

    // Setting up the RecyclerView and Adapter
    private void setupRecyclerView() {
        binding.recyclerView.setHasFixedSize(true);
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<MatchItem> items = buildMockData();
        MatchAdapter adapter = new MatchAdapter(items);

        // Remaining total is derived from selected items, not stored directly.
        adapter.setOnMatchSelectionChangedListener(selectedTotal ->
                updateRemainingTotal(targetAmount - selectedTotal));

        binding.recyclerView.setAdapter(adapter);

        // Auto-selection only when there is a single exact match (avoids ambiguity).
        MatchItem uniqueExactMatch = MatchFinder.findUniqueExactMatch(items, targetAmount);
        if (uniqueExactMatch != null) {
            adapter.setSelected(uniqueExactMatch, true);
        } else {
            updateRemainingTotal(targetAmount);
        }
    }

    // Negative remaining values are allowed to surface over-selection in the UI.
    private void updateRemainingTotal(float remaining) {
        binding.setRemainingText(getString(R.string.select_matches, remaining));
    }

    // Mock data for the Invoice
    private List<MatchItem> buildMockData() {
        List<MatchItem> items = new ArrayList<>();
        items.add(new MatchItem("City Limousines", "30 Aug", 249.00f, "Sales Invoice"));
        items.add(new MatchItem("Ridgeway University", "12 Sep", 618.50f, "Sales Invoice"));
        items.add(new MatchItem("Cube Land", "22 Sep", 495.00f, "Sales Invoice"));
        items.add(new MatchItem("Bayside Club", "23 Sep", 234.00f, "Sales Invoice"));
        items.add(new MatchItem("SMART Agency", "12 Sep", 250f, "Sales Invoice"));
        items.add(new MatchItem("PowerDirect", "11 Sep", 108.60f, "Sales Invoice"));
        items.add(new MatchItem("PC Complete", "17 Sep", 216.99f, "Sales Invoice"));
        items.add(new MatchItem("Truxton Properties", "17 Sep", 181.25f, "Sales Invoice"));
        items.add(new MatchItem("MCO Cleaning Services", "17 Sep", 170.50f, "Sales Invoice"));
        items.add(new MatchItem("Gateway Motors", "18 Sep", 411.35f, "Sales Invoice"));
        return items;
    }

}
