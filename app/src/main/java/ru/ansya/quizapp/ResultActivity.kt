package ru.ansya.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val tvResultScore = findViewById<TextView>(R.id.tvResultScore)
        val btnRestartQuiz = findViewById<Button>(R.id.btnRestartQuiz)

        // Получаем переданные баллы и общее количество вопросов
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)

        tvResultScore.text = "Ваш результат: $score из $total"

        btnRestartQuiz.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}