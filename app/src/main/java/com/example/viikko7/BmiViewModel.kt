package com.example.viikko7

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("")
    var weight by mutableStateOf("")

    val bmi: Double
        get() {
            val h = height.toDoubleOrNull() ?: return 0.0
            val w = weight.toDoubleOrNull() ?: return 0.0
            if (h <= 0.0) return 0.0
            return w / (h * h)
        }
}
