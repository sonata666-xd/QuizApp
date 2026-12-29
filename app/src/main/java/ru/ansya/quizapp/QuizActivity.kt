package ru.ansya.quizapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.BufferedReader
import java.io.InputStreamReader

class QuizActivity : AppCompatActivity() {

    // 1. Список для вопросов (объявляется ВНУТРИ класса, но ДО onCreate)
    private val questionList = mutableListOf<Question>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        // 2. Вызываем функцию загрузки вопросов внутри onCreate
        loadQuestionsFromAssets()

        // Проверка, что файл прочитался (покажет количество вопросов на экране)
        Toast.makeText(this, "Загружено вопросов: ${questionList.size}", Toast.LENGTH_SHORT).show()
    }

    // 3. Сама функция (пишется ПОСЛЕ onCreate, но ДО последней закрывающей скобки класса)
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
            Toast.makeText(this, "Ошибка: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}