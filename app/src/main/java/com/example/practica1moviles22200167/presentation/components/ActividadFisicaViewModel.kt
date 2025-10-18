package com.example.practica1moviles22200167.presentation.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ActividadFisicaViewModel : ViewModel() {

    var activityType by mutableStateOf<ActivityType?>(null)
    var duration by mutableStateOf("")
    var intensity by mutableStateOf<Intensity?>(null)
    var caloriesBurned by mutableStateOf<Int?>(null)

    fun calculateCalories() {
        val durationValue = duration.toIntOrNull()

        if (activityType == null) {
            throw Exception("Por favor, selecciona un tipo de actividad.")
        }

        if (durationValue == null || durationValue <= 0) {
            throw Exception("La duración debe ser un número entero positivo.")
        }

        if (intensity == null) {
            throw Exception("Por favor, selecciona una intensidad.")
        }

        val caloriesPerMinute = when (activityType) {
            ActivityType.RUNNING -> 10
            ActivityType.WALKING -> 5
            ActivityType.SWIMMING -> 8
            ActivityType.CYCLING -> 7
            ActivityType.YOGA -> 4
            else -> 0
        }

        val intensityFactor = when (intensity) {
            Intensity.LOW -> 0.8
            Intensity.MEDIUM -> 1.0
            Intensity.HIGH -> 1.2
            else -> 1.0
        }

        caloriesBurned = (caloriesPerMinute * durationValue * intensityFactor).toInt()
    }
}

enum class ActivityType(val spanishName: String) {
    RUNNING("Correr"),
    WALKING("Caminar"),
    SWIMMING("Nadar"),
    CYCLING("Ciclismo"),
    YOGA("Yoga")
}

enum class Intensity(val spanishName: String) {
    LOW("Baja"),
    MEDIUM("Media"),
    HIGH("Alta")
}