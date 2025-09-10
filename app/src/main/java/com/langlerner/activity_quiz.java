package com.langlerner;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.langapp.R;
import com.example.langapp.db.Word;
import com.example.langapp.viewmodel.WordViewModel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    private WordViewModel vm;
    private TextView txtQuestion;
    private RadioGroup options;
    private Button btnSubmit;
    private List<Word> pool = new ArrayList<>();
    private int current = 0, score = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        txtQuestion = findViewById(R.id.txt_question);
        options = findViewById(R.id.options_group);
        btnSubmit = findViewById(R.id.btn_submit);

        vm = new ViewModelProvider(this).get(WordViewModel.class);
        vm.getAllWords().observe(this, words -> {
            if (words != null) {
                pool = new ArrayList<>(words);
                Collections.shuffle(pool);
                showQuestion();
            }
        });

        btnSubmit.setOnClickListener(v -> {
            int selected = options.getCheckedRadioButtonId();
            if (selected == -1) return;
            RadioButton rb = findViewById(selected);
            String answer = rb.getText().toString();
            Word w = pool.get(current);
            if (w.translation.equals(answer)) score++;
            current++;
            if (current >= pool.size()) {
                txtQuestion.setText("Quiz Finished! Score: " + score + " / " + pool.size());
                options.removeAllViews();
                btnSubmit.setEnabled(false);
            } else showQuestion();
        });
    }

    private void showQuestion() {
        options.removeAllViews();
        if (pool.isEmpty()) {
            txtQuestion.setText("No words available. Add words first.");
            btnSubmit.setEnabled(false);
            return;
        }
        Word w = pool.get(current);
        txtQuestion.setText("Translate: " + w.word);
        // build choices
        List<String> choices = new ArrayList<>();
        choices.add(w.translation);
        for (int i=0; i<3; i++){
            int idx = (current + 1 + i) % pool.size();
            choices.add(pool.get(idx).translation);
        }
        Collections.shuffle(choices);
        for (String c : choices) {
            RadioButton rb = new RadioButton(this);
            rb.setText(c);
            options.addView(rb);
        }
    }
}
