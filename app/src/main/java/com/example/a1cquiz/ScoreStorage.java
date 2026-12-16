package com.example.a1cquiz;

import android.content.Context;
import android.content.SharedPreferences;

// Хранение лучшего результата между запусками приложения
public class ScoreStorage {
    private final SharedPreferences prefs;

    public ScoreStorage(Context context) {
        // MODE_PRIVATE — файл настроек доступен только этому приложению
        this.prefs = context.getSharedPreferences("quiz_prefs", Context.MODE_PRIVATE);
    }

    // Возвращает сохранённый рекорд (0, если его ещё нет)
    public int getBestScore() {
        return prefs.getInt("best_score", 0);
    }

    // Обновляет рекорд, только если новый результат больше прежнего
    public void saveIfBest(int newScore) {
        if (newScore > getBestScore()) {
            prefs.edit().putInt("best_score", newScore).apply();
        }
    }
}