package com.langlerner;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.langapp.R;
import com.langapp.db.Word;
import com.example.langapp.viewmodel.WordViewModel;

import java.util.List;

public class activity_daily_lesson extends AppCompatActivity {
    private WordViewModel vm;
    private TextView txtWord, txtTranslation, txtExample;
    private Button btnMarkLearned;
    private List<Word> list;
    private int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_lesson);

        txtWord = findViewById(R.id.txt_word);
        txtTranslation = findViewById(R.id.txt_translation);
        txtExample = findViewById(R.id.txt_example);
        btnMarkLearned = findViewById(R.id.btn_mark_learned);

        vm = new ViewModelProvider(this).get(WordViewModel.class);
        vm.getAllWords().observe(this, words -> {
            list = words;
            if (list != null && !list.isEmpty()) showWord(0);
        });

        findViewById(R.id.btn_next).setOnClickListener(v -> {
            if (list == null || list.isEmpty()) return;
            index = (index + 1) % list.size();
            showWord(index);
        });

        btnMarkLearned.setOnClickListener(v -> {
            if (list == null || list.isEmpty()) return;
            Word w = list.get(index);
            w.learned = true;
            vm.update(w);
            btnMarkLearned.setEnabled(false);
        });
    }

    private void showWord(int idx) {
        Word w = list.get(idx);
        txtWord.setText(w.word);
        txtTranslation.setText(w.translation);
        txtExample.setText(w.example);
        btnMarkLearned.setEnabled(!w.learned);
    }
}
