package co.nz.tsb.interview.bankrecmatchmaker.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import co.nz.tsb.interview.bankrecmatchmaker.Config;
import co.nz.tsb.interview.bankrecmatchmaker.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editTargetValue = findViewById(R.id.edit_target_value);
        Button btnStart = findViewById(R.id.btn_start);

        btnStart.setOnClickListener(v -> {
            String valueStr = editTargetValue.getText().toString();
            if (TextUtils.isEmpty(valueStr)) {
                Toast.makeText(this, "Please enter a value", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double targetValue = Double.parseDouble(valueStr);
                Intent intent = new Intent(this, FindMatchActivity.class);
                intent.putExtra(Config.TARGET_MATCH_VALUE, targetValue);
                startActivity(intent);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number format", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
