package com.example.a1cquiz;

import android.content.Context;
import android.content.SharedPreferences;

public class ScoreStorage {
    private final SharedPreferences prefs;

    public ScoreStorage(Context context) {
        this.prefs = context.getSharedPreferences("quiz_prefs", Context.MODE_PRIVATE);
    }

    public int getBestScore() {
        return prefs.getInt("best_score", 0);
    }

    public void saveIfBest(int newScore) {
        if (newScore > getBestScore()) {
            prefs.edit().putInt("best_score", newScore).apply();
        }
    }
}