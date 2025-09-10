package com.langlerner;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface WordDao {
    @Insert
    void insert(Word word);

    @Update
    void update(Word word);

    @Query("SELECT * FROM words ORDER BY id DESC")
    LiveData<List<Word>> getAllWords();

    @Query("SELECT COUNT(*) FROM words WHERE learned = 1")
    LiveData<Integer> getLearnedCount();
}

