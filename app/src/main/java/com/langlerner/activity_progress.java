package com.langlerner;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.langapp.R;
import com.example.langapp.viewmodel.WordViewModel;

public class ProgressActivity extends AppCompatActivity {
    private WordViewModel vm;
    private TextView txtCount;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        txtCount = findViewById(R.id.txt_progress_count);
        vm = new ViewModelProvider(this).get(WordViewModel.class);

        vm.getLearnedCount().observe(this, count -> {
            if (count == null) count = 0;
            txtCount.setText("Learned words: " + count);
        });
    }
}

