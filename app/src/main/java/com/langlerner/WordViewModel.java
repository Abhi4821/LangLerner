package com.langlerner;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.langapp.db.Word;
import com.example.langapp.db.WordRepository;

import java.util.List;

public class WordViewModel extends AndroidViewModel {
    private final WordRepository repo;
    private final LiveData<List<Word>> allWords;
    private final LiveData<Integer> learnedCount;

    public WordViewModel(@NonNull Application application) {
        super(application);
        repo = new WordRepository(application);
        allWords = repo.getAllWords();
        learnedCount = repo.getLearnedCount();
    }

    public LiveData<List<Word>> getAllWords() { return allWords; }
    public LiveData<Integer> getLearnedCount() { return learnedCount; }
    public void insert(Word w) { repo.insert(w); }
    public void update(Word w) { repo.update(w); }
}
