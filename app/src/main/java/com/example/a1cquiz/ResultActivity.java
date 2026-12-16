package com.example.a1cquiz;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Экран итогов: отображает результат, лучший рекорд и кнопку повтора
public class ResultActivity extends AppCompatActivity {

    public static final String SCORE = "score";
    public static final String TOTAL = "total";
    public static final String BEST_SCORE = "best_score";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvResultScore = findViewById(R.id.ResultScore);
        TextView tvResultBest = findViewById(R.id.ResultBest);
        Button btnRestart = findViewById(R.id.btnRestart);

        // Чтение данных, переданные из MainActivity
        Intent intent = getIntent();
        int score = intent.getIntExtra(SCORE, 0);
        int total = intent.getIntExtra(TOTAL, 0);
        int bestScore = intent.getIntExtra(BEST_SCORE, 0);

        tvResultScore.setText(score + " из " + total);
        tvResultBest.setText("Лучший результат: " + bestScore + " из " + total);

        // Запуск новой викторины (вопросы перемешаются заново)
        btnRestart.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}