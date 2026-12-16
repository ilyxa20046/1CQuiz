package com.example.a1cquiz;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

// Главный экран: показ вопросов, выбор одного ответа и подсчёт баллов
public class MainActivity extends AppCompatActivity {

    private TextView tvProgress;
    private TextView tvBestScore;
    private TextView tvQuestion;
    private RadioGroup rgOptions;

    private List<Question> questions;
    private ScoreStorage scoreStorage;
    private int currentIndex = 0; // индекс текущего вопроса
    private int score = 0;        // количество правильных ответов

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Привязка элементов интерфейса из activity_main.xml
        tvProgress = findViewById(R.id.Progress);
        tvBestScore = findViewById(R.id.BestScore);
        tvQuestion = findViewById(R.id.Question);
        rgOptions = findViewById(R.id.Options);
        Button btnNext = findViewById(R.id.btnNext);

        scoreStorage = new ScoreStorage(this);
        questions = QuestionBank.getShuffledQuestions();

        // Защита на случай пустого банка вопросов
        if (questions.isEmpty()) {
            tvQuestion.setText("Вопросов пока нет");
            btnNext.setEnabled(false);
            return;
        }

        tvBestScore.setText("Рекорд: " + scoreStorage.getBestScore() + " / " + questions.size());
        showQuestion();

        btnNext.setOnClickListener(v -> checkAnswerAndGoNext());
    }

    // Выводит текущий вопрос и создаёт RadioButton под каждый вариант ответа
    private void showQuestion() {
        Question question = questions.get(currentIndex);

        tvProgress.setText("Вопрос " + (currentIndex + 1) + " из " + questions.size());
        tvQuestion.setText(question.getText());

        // Сбрасываем предыдущий выбор и старые кнопки
        rgOptions.clearCheck();
        rgOptions.removeAllViews();

        for (String optionText : question.getOptions()) {
            RadioButton rb = new RadioButton(this);
            rb.setId(View.generateViewId()); // уникальный ID нужен для RadioGroup
            rb.setText(optionText);
            rgOptions.addView(rb);
        }
    }

    // Проверяет выбор, начисляет балл и переходит дальше или к итогам
    private void checkAnswerAndGoNext() {
        int checkedId = rgOptions.getCheckedRadioButtonId();
        // Валидация: не переходим дальше, пока не выбран ответ
        if (checkedId == -1) {
            Toast.makeText(this, "Выберите один из вариантов ответа", Toast.LENGTH_SHORT).show();
            return;
        }

        // Номер выбранной кнопки в группе совпадает с индексом в массиве options
        int selectedIndex = rgOptions.indexOfChild(findViewById(checkedId));
        if (selectedIndex == questions.get(currentIndex).getCorrectIndex()) {
            score++;
        }

        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            // Сохраняем рекорд и открываем экран итогов
            scoreStorage.saveIfBest(score);

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra(ResultActivity.SCORE, score);
            intent.putExtra(ResultActivity.TOTAL, questions.size());
            intent.putExtra(ResultActivity.BEST_SCORE, scoreStorage.getBestScore());
            startActivity(intent);
            finish(); // закрываем экран, чтобы «Назад» не вернула к завершённому тесту
        }
    }
}