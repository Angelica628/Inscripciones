package com.example.inscripciones.ContratoInscrpciones

interface ContratoInscripciones {
    interface Vista {
        fun mostrarResultado(nombre: String, carrera: String, promedio: Double, montoFinal: Double)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun procesarDatos(nombre: String, carrera: String, promedio: Double)
    }

}
