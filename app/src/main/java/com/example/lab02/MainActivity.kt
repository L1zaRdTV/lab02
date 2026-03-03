package com.example.lab02

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Переменные для хранения выбранного настроения
    private var selectedMood = 0

    // Список всех ImageView с смайлами
    private lateinit var moodImages: List<ImageView>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Находим все ImageView с смайлами
        moodImages = listOf(
            findViewById(R.id.mood1),
            findViewById(R.id.mood2),
            findViewById(R.id.mood3),
            findViewById(R.id.mood4),
            findViewById(R.id.mood5)
        )

        // Обработка кликов по смайлам
        moodImages.forEachIndexed { index, imageView ->
            imageView.setOnClickListener {
                selectMood(index)
            }
        }

        // Кнопка сохранения
        val saveButton: Button = findViewById(R.id.saveButton)
        saveButton.setOnClickListener {
            saveMood()
        }

        // Кнопка отмены
        val cancelButton: Button = findViewById(R.id.cancelButton)
        cancelButton.setOnClickListener {
            clearForm()
        }
    }

    // Выбор настроения
    private fun selectMood(index: Int) {
        selectedMood = index + 1
        moodImages.forEachIndexed { i, imageView ->
            if (i <= index) {
                imageView.setImageResource(android.R.drawable.btn_star_big_on)
            } else {
                imageView.setImageResource(android.R.drawable.btn_star_big_off)
            }
        }
    }

    // Сохранение настроения
    private fun saveMood() {
        val commentEditText: EditText = findViewById(R.id.commentEditText)
        val comment = commentEditText.text.toString()

        if (selectedMood == 0) {
            Toast.makeText(this, "Выберите настроение", Toast.LENGTH_SHORT).show()
            return
        }

        val message = "Настроение: $selectedMood\nКомментарий: $comment"
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()

        clearForm()
    }

    // Очистка формы
    private fun clearForm() {
        selectedMood = 0
        moodImages.forEach { imageView ->
            imageView.setImageResource(android.R.drawable.btn_star_big_off)
        }

        val commentEditText: EditText = findViewById(R.id.commentEditText)
        commentEditText.setText("")
    }
}