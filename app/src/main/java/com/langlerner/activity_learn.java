package com.langlerner;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.langapp.R;
import com.langapp.adapters.FlashcardAdapter;
import com.example.langapp.db.Word;
import com.example.langapp.viewmodel.WordViewModel;

import java.util.List;

public class activity_learn extends AppCompatActivity {
    private WordViewModel vm;
    private FlashcardAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_learn);

        RecyclerView rv = findViewById(R.id.rv_flashcards);
        rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        adapter = new FlashcardAdapter();
        rv.setAdapter(adapter);

        vm = new ViewModelProvider(this).get(WordViewModel.class);
        vm.getAllWords().observe(this, words -> {
            if (words != null && !words.isEmpty()) {
                adapter.setItems(words);
            } else {
                // Prepopulate sample words if empty
                prepopulateSample();
            }
        });
    }

    private void prepopulateSample() {
        Word w1 = new Word("Hello", "नमस्ते", "Hello! How are you?", false);
        Word w2 = new Word("Thank you", "धन्यवाद", "Thank you for your help.", false);
        vm.insert(w1);
        vm.insert(w2);
    }
}
