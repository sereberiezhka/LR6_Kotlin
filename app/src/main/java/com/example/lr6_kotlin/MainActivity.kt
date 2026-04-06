package com.example.lr6_kotlin //

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Настраиваем верхнюю панель
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Находим нашу кнопку с лапкой
        val fab = findViewById<FloatingActionButton>(R.id.fab)

        // Обрабатываем нажатие
        fab.setOnClickListener { view ->
            // 1. Создаем Snackbar
            val snackbar = Snackbar.make(view, "Пора изучать Kotlin!", Snackbar.LENGTH_LONG)

            // 2. Меняем цвет текста
            val snackbarView = snackbar.view
            val snackTextView = snackbarView.findViewById<android.widget.TextView>(com.google.android.material.R.id.snackbar_text)
            snackTextView.setTextColor(android.graphics.Color.YELLOW)

            // 3. Добавляем кнопку "Да"
            snackbar.setAction("Да") {
                android.widget.Toast.makeText(applicationContext, "Молодец!", android.widget.Toast.LENGTH_SHORT).show()
            }
            snackbar.setActionTextColor(android.graphics.Color.MAGENTA)

            // 4. Применяем кастомный дизайн
            SnackbarHelper.configSnackbar(this, snackbar)

            // 5. Показываем на экране
            snackbar.show()
        }
    }
}