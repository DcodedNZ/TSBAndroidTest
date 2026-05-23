package co.nz.tsb.interview.bankrecmatchmaker;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class FindMatchActivity extends AppCompatActivity {

    public static final String TARGET_MATCH_VALUE = "co.nz.tsb.interview.target_match_value";

    private double currentTarget;
    private TextView matchText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_match);

        Toolbar toolbar = findViewById(R.id.toolbar);
        matchText = findViewById(R.id.match_text);
        RecyclerView recyclerView = findViewById(R.id.recycler_view);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(R.string.title_find_match);

        currentTarget = getIntent().getDoubleExtra(TARGET_MATCH_VALUE, 10000.0);
        updateTargetDisplay();

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<MatchItem> items = buildMockData();
        final MatchAdapter adapter = new MatchAdapter(items, (amount, isSelected) -> {
            if (isSelected) {
                currentTarget -= amount;
            } else {
                currentTarget += amount;
            }
            updateTargetDisplay();
        });

        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void updateTargetDisplay() {
        matchText.setText(getString(R.string.select_matches, currentTarget));
    }

    private List<MatchItem> buildMockData() {
        List<MatchItem> items = new ArrayList<>();
        items.add(new MatchItem("City Limousines", "30 Aug", 249.00, "Sales Invoice"));
        items.add(new MatchItem("Ridgeway University", "12 Sep", 618.50, "Sales Invoice"));
        items.add(new MatchItem("Cube Land", "22 Sep", 495.00, "Sales Invoice"));
        items.add(new MatchItem("Bayside Club", "23 Sep", 234.00, "Sales Invoice"));
        items.add(new MatchItem("SMART Agency", "12 Sep", 250.0, "Sales Invoice"));
        items.add(new MatchItem("PowerDirect", "11 Sep", 108.60, "Sales Invoice"));
        items.add(new MatchItem("PC Complete", "17 Sep", 216.99, "Sales Invoice"));
        items.add(new MatchItem("Truxton Properties", "17 Sep", 181.25, "Sales Invoice"));
        items.add(new MatchItem("MCO Cleaning Services", "17 Sep", 170.50, "Sales Invoice"));
        items.add(new MatchItem("Gateway Motors", "18 Sep", 411.35, "Sales Invoice"));
        return items;
    }

}