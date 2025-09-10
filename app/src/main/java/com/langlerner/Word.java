package com.langlerner;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "words")
public class Word {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String word;
    public String translation;
    public String example;
    public boolean learned;

    public Word(String word, String translation, String example, boolean learned) {
        this.word = word;
        this.translation = translation;
        this.example = example;
        this.learned = learned;
    }
}
