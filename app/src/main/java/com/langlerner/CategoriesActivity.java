package com.langlerner;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.langapp.R;

public class CategoriesActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categories);
        // For template: list categories statically or from DB in future.
    }
}