package com.example.lr6_kotlin // <-- ПРОВЕРЬ СВОЙ ПАКЕТ!

import android.content.Context
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import com.google.android.material.snackbar.Snackbar

object SnackbarHelper {
    fun configSnackbar(context: Context, snackbar: Snackbar) {
        val snackbarView = snackbar.view

        // 1. Делаем отступы (чтобы он не прилипал к краям экрана)
        val params = snackbarView.layoutParams as ViewGroup.MarginLayoutParams
        params.setMargins(24, 24, 24, 24)
        snackbarView.layoutParams = params

        // 2. Применяем наш закругленный фон bg_snackbar.xml
        snackbarView.background = ContextCompat.getDrawable(context, R.drawable.bg_snackbar)

        // 3. Добавляем тень
        ViewCompat.setElevation(snackbarView, 6f)
    }
}