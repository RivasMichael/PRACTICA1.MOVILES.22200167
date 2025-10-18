package com.example.practica1moviles22200167.presentation.components

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ConsumoAguaViewModel : ViewModel() {

    var name by mutableStateOf("")
    var weight by mutableStateOf("")
    var gender by mutableStateOf<Gender?>(null)
    var result by mutableStateOf<String?>(null)

    fun calculate() {
        val weightValue = weight.toDoubleOrNull()

        if (name.isBlank()) {
            throw Exception("Por favor, ingresa tu nombre.")
        }

        if (weightValue == null || weightValue !in 5.0..200.0) {
            throw Exception("El peso debe estar entre 5 y 200 kg.")
        }

        if (gender == null) {
            throw Exception("Por favor, selecciona un género.")
        }

        val genderFactor = when (gender) {
            Gender.MALE -> 1.02
            Gender.FEMALE -> 1.01
            Gender.NON_SPECIFIED -> 1.00
            else -> 1.00
        }

        val recommendedLitters = weightValue * 0.035 * genderFactor
        result = String.format("%s debe beber aproximadamente %.2f litros de agua al día.", name, recommendedLitters)
    }
}

enum class Gender(val spanishName: String) {
    MALE("Masculino"),
    FEMALE("Femenino"),
    NON_SPECIFIED("Sin especificar")
}