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

public class MainActivity extends AppCompatActivity {

    private TextView Progress;
    private TextView BestScore;
    private TextView Question;
    private RadioGroup Options;

    private List<Question> questions;
    private ScoreStorage scoreStorage;
    private int currentIndex = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Progress = findViewById(R.id.Progress);
        BestScore = findViewById(R.id.BestScore);
        Question = findViewById(R.id.Question);
        Options = findViewById(R.id.Options);
        Button btnNext = findViewById(R.id.btnNext);

        scoreStorage = new ScoreStorage(this);
        questions = QuestionBank.getShuffledQuestions();

        BestScore.setText("Рекорд: " + scoreStorage.getBestScore() + " / " + questions.size());
        showQuestion();

        btnNext.setOnClickListener(v -> checkAnswerAndGoNext());
    }

    private void showQuestion() {
        Question question = questions.get(currentIndex);

        Progress.setText("Вопрос " + (currentIndex + 1) + " из " + questions.size());
        Question.setText(question.getText());

        Options.clearCheck();
        Options.removeAllViews();

        for (String optionText : question.getOptions()) {
            RadioButton rb = new RadioButton(this);
            rb.setId(View.generateViewId());
            rb.setText(optionText);
            Options.addView(rb);
        }
    }

    private void checkAnswerAndGoNext() {
        int checkedId = Options.getCheckedRadioButtonId();
        if (checkedId == -1) {
            Toast.makeText(this, "Выберите один из вариантов ответа", Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = Options.indexOfChild(findViewById(checkedId));
        if (selectedIndex == questions.get(currentIndex).getCorrectIndex()) {
            score++;
        }

        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            scoreStorage.saveIfBest(score);

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra(ResultActivity.SCORE, score);
            intent.putExtra(ResultActivity.TOTAL, questions.size());
            intent.putExtra(ResultActivity.BEST_SCORE, scoreStorage.getBestScore());
            startActivity(intent);
            finish();
        }
    }
}