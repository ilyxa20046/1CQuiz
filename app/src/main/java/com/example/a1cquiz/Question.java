package com.example.a1cquiz;

// Модель данных: один вопрос викторины
public class Question {
    private final String text;          // текст вопроса
    private final String[] options;     // массив вариантов ответа
    private final int correctIndex;     // индекс правильного ответа (с 0)

    public Question(String text, String[] options, int correctIndex) {
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }
}