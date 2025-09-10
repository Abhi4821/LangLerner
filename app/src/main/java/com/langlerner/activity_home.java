package com.langlerner;

import static android.os.Build.VERSION_CODES.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;


public class activity_home extends AppCompatActivity {
    Button btnLearn, btnDaily, btnQuiz, btnProgress, btnCategories;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnLearn = findViewById(R.id.btn_learn);
        btnDaily = findViewById(R.id.btn_daily);
        btnQuiz = findViewById(R.id.btn_quiz);
        btnProgress = findViewById(R.id.btn_progress);
        btnCategories = findViewById(R.id.btn_categories);

        btnLearn.setOnClickListener(v -> startActivity(new Intent(this, LearnActivity.class)));
        btnDaily.setOnClickListener(v -> startActivity(new Intent(this, DailyLessonActivity.class)));
        btnQuiz.setOnClickListener(v -> startActivity(new Intent(this, QuizActivity.class)));
        btnProgress.setOnClickListener(v -> startActivity(new Intent(this, ProgressActivity.class)));
        btnCategories.setOnClickListener(v -> startActivity(new Intent(this, CategoriesActivity.class)));
    }
}
