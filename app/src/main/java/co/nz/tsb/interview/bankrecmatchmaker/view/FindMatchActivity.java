package co.nz.tsb.interview.bankrecmatchmaker.view;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import co.nz.tsb.interview.bankrecmatchmaker.Config;
import co.nz.tsb.interview.bankrecmatchmaker.R;
import co.nz.tsb.interview.bankrecmatchmaker.viewmodel.FindMatchViewModel;

public class FindMatchActivity extends AppCompatActivity {

    private TextView matchText;
    private FindMatchViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_match);

        viewModel = new ViewModelProvider(this).get(FindMatchViewModel.class);

        Toolbar toolbar = findViewById(R.id.toolbar);
        matchText = findViewById(R.id.match_text);
        RecyclerView recyclerView = findViewById(R.id.recycler_view);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(R.string.title_find_match);

        double target = getIntent().getDoubleExtra(Config.TARGET_MATCH_VALUE, 10000.0);
        viewModel.setInitialTarget(target);

        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        viewModel.getMatchItems().observe(this, items -> {
            MatchAdapter adapter = new MatchAdapter(items, (amount, isSelected) -> {
                viewModel.updateTarget(amount, isSelected);
            });
            recyclerView.setAdapter(adapter);
        });

        viewModel.getCurrentTarget().observe(this, this::updateTargetDisplay);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void updateTargetDisplay(double currentTarget) {
        matchText.setText(getString(R.string.select_matches, currentTarget));
    }

}
