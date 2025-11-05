package com.example.inscripciones.ModeloInscripciones

import com.example.inscripciones.ContratoInscrpciones.ContratoInscripciones

class ModeloInscripcioes {
    private val montoBase = 1000.0

    fun calcularMonto(promedio: Double): Double {
        return when {
            promedio >= 9.5 -> montoBase * 0.6
            promedio >= 8.5 -> montoBase * 0.8
            else -> montoBase
        }
    }
}