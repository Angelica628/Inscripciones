package com.example.inscripciones.PresentadorInscripciones

import com.example.inscripciones.ContratoInscrpciones.ContratoInscripciones
import com.example.inscripciones.ModeloInscripciones.ModeloInscripcioes

class PresentadorInscripciones(private val vista: ContratoInscripciones.Vista) : ContratoInscripciones.Presentador{
    private val model = ModeloInscripcioes()
    override fun procesarDatos(nombre: String, carrera: String, promedio: Double) {

        if (nombre.isBlank() || carrera.isBlank()) {
            vista.mostrarError("Todos los campos son obligatorios.")
            return
        }
        if (promedio < 0 || promedio > 10) {
            vista.mostrarError("El promedio debe estar entre 0 y 10.")
            return
        }

        val montoFinal = model.calcularMonto(promedio)
        vista.mostrarResultado(nombre, carrera, promedio, montoFinal)
    }

}


}
