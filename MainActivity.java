package com.example.maratonsonutablosu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.maratonsonutablosu.algorithm.MarathonExperiment;

public class MainActivity extends AppCompatActivity {

    private TextView tvSortingResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvSortingResult = findViewById(R.id.tvSortingResult);
        Button btnRunExperiments = findViewById(R.id.btnRunSorting);
        if (btnRunExperiments != null) {
            btnRunExperiments.setText("Run All Marathon Experiments");
            btnRunExperiments.setOnClickListener(v -> runExperiments());
        }

        runExperiments();
    }

    private void runExperiments() {
        if (tvSortingResult != null) {
            tvSortingResult.setText("Running all experiments (Dataset gen, Search, Sorting table, Stability)... Please wait.");
            String report = MarathonExperiment.runAllExperiments();
            tvSortingResult.setText(report);
        }
    }
}
