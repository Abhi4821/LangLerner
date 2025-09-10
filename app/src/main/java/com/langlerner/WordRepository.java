package com.langlerner;
import android.content.Context;
import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WordRepository {
    private final WordDao wordDao;
    private final LiveData<List<Word>> allWords;
    private final LiveData<Integer> learnedCount;
    private static final ExecutorService databaseWriteExecutor =
            Executors.newFixedThreadPool(2);

    public WordRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        wordDao = db.wordDao();
        allWords = wordDao.getAllWords();
        learnedCount = wordDao.getLearnedCount();
    }

    public LiveData<List<Word>> getAllWords() {
        return allWords;
    }

    public LiveData<Integer> getLearnedCount() {
        return learnedCount;
    }

    public void insert(final Word word) {
        databaseWriteExecutor.execute(() -> wordDao.insert(word));
    }

    public void update(final Word word) {
        databaseWriteExecutor.execute(() -> wordDao.update(word));
    }
}

