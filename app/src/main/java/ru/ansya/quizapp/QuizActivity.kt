package ru.ansya.quizapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class QuizActivity : AppCompatActivity() {

    private lateinit var tvQuestionCount: TextView // количество вопросов и текущий вопрос
    private lateinit var tvQuestionText: TextView // текст вопроса
    private lateinit var btnOptions: List<Button> // варианты ответов

    private val questionList = mutableListOf<Question>()
    private var currentQuestionIndex = 0 // индекс текущего вопроса
    private var score = 0 // число баллов

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        // Находим визуальные элементы (ID из activity_quiz.xml)
        tvQuestionCount = findViewById(R.id.tvQuestionCounter)
        tvQuestionText = findViewById(R.id.tvQuestionText)
        btnOptions = listOf(
            findViewById(R.id.btnAnswer1),
            findViewById(R.id.btnAnswer2),
            findViewById(R.id.btnAnswer3),
            findViewById(R.id.btnAnswer4)
        )

        // Загружаем вопросы из assets/questions.txt
        loadQuestionsFromAssets()

        // Показываем первый вопрос
        if (questionList.isNotEmpty()) {
            showNextQuestion()
        } else {
            Toast.makeText(this, "Не удалось загрузить вопросы", Toast.LENGTH_LONG).show()
        }

        // Вешаем листенеры на кнопки ответов
        btnOptions.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index)
            }
        }
    }

    private fun showNextQuestion() {
        if (currentQuestionIndex < questionList.size) {
            val question = questionList[currentQuestionIndex]
            tvQuestionCount.text = "Вопрос ${currentQuestionIndex + 1} из ${questionList.size}"
            tvQuestionText.text = question.questionText

            for (i in btnOptions.indices) {
                btnOptions[i].text = question.options[i]
            }
        } else {
            // Викторина окончена — переходим на ResultActivity и передаем результаты
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("SCORE", score)
            intent.putExtra("TOTAL", questionList.size)
            startActivity(intent)
            finish()
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        val currentQuestion = questionList[currentQuestionIndex]
        if (selectedIndex == currentQuestion.correctIndex) {
            score++
            Toast.makeText(this, "Правильно!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Неправильно!", Toast.LENGTH_SHORT).show()
        }

        currentQuestionIndex++
        showNextQuestion()
    }

    private fun loadQuestionsFromAssets() {
        try {
            val reader = BufferedReader(InputStreamReader(assets.open("questions.txt")))
            var line: String?

            while (reader.readLine().also { line = it } != null) {
                val parts = line?.split("|") ?: continue
                if (parts.size == 6) {
                    val questionText = parts[0].trim()
                    val options = listOf(
                        parts[1].trim(),
                        parts[2].trim(),
                        parts[3].trim(),
                        parts[4].trim()
                    )
                    val correctIndex = parts[5].trim().toInt()
                    questionList.add(Question(questionText, options, correctIndex))
                }
            }
            reader.close()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Ошибка чтения файла: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}