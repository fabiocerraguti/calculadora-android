package com.example.calculadora

import java.math.BigDecimal
import java.math.MathContext
import kotlin.math.*

class Calculadora {

    var entrada = "0"
        private set
    var operacion = ""
        private set
    var enGrados = true

    private var acumulado: Double? = null
    private var operadorPendiente: String? = null
    private var nuevaEntrada = true
    private var hayOperando = false
    private var hayError = false

    fun pulsarNumero(numero: String) {
        if (hayError) limpiar()
        if (nuevaEntrada) {
            entrada = numero
            nuevaEntrada = false
        } else if (entrada.length < 15) {
            entrada = if (entrada == "0") numero else entrada + numero
        }
        hayOperando = true
    }

    fun pulsarDecimal() {
        if (hayError) limpiar()
        if (nuevaEntrada) {
            entrada = "0."
            nuevaEntrada = false
        } else if (!entrada.contains(".")) {
            entrada += "."
        }
        hayOperando = true
    }

    fun pulsarOperador(operador: String) {
        if (hayError) return
        if (operadorPendiente != null && hayOperando) {
            calcular()
            if (hayError) return
        } else {
            acumulado = valorActual()
        }
        operadorPendiente = operador
        operacion = "${formatear(acumulado!!)} $operador"
        nuevaEntrada = true
        hayOperando = false
    }

    fun pulsarIgual() {
        if (hayError || operadorPendiente == null) return
        val textoOperacion = "${formatear(acumulado!!)} $operadorPendiente $entrada ="
        calcular()
        if (hayError) return
        operacion = textoOperacion
        operadorPendiente = null
        nuevaEntrada = true
        hayOperando = false
    }

    private fun calcular() {
        val a = acumulado ?: return
        val b = valorActual()
        val resultado = when (operadorPendiente) {
            "+" -> a + b
            "−" -> a - b
            "×" -> a * b
            "÷" -> if (b == 0.0) Double.NaN else a / b
            "^" -> a.pow(b)
            else -> b
        }
        if (resultado.isNaN() || resultado.isInfinite()) {
            mostrarError()
            return
        }
        acumulado = resultado
        entrada = formatear(resultado)
    }

    fun pulsarFuncion(funcion: String) {
        if (hayError) return
        val x = valorActual()
        val radianes = if (enGrados) Math.toRadians(x) else x
        val resultado = when (funcion) {
            "sin" -> sin(radianes)
            "cos" -> cos(radianes)
            "tan" -> if (enGrados && abs(x % 180) == 90.0) Double.NaN else tan(radianes)
            "ln" -> if (x <= 0) Double.NaN else ln(x)
            "log" -> if (x <= 0) Double.NaN else log10(x)
            "√" -> if (x < 0) Double.NaN else sqrt(x)
            "x²" -> x * x
            "10ˣ" -> 10.0.pow(x)
            "1/x" -> if (x == 0.0) Double.NaN else 1 / x
            "|x|" -> abs(x)
            "x!" -> factorial(x)
            else -> x
        }
        if (resultado.isNaN() || resultado.isInfinite()) {
            mostrarError()
            return
        }
        operacion = "$funcion(${formatear(x)})"
        entrada = formatear(resultado)
        nuevaEntrada = true
        hayOperando = true
    }

    private fun factorial(x: Double): Double {
        if (x < 0 || x != floor(x) || x > 170) return Double.NaN
        var resultado = 1.0
        for (i in 2..x.toInt()) {
            resultado *= i
        }
        return resultado
    }

    fun pulsarConstante(constante: String) {
        if (hayError) limpiar()
        entrada = formatear(if (constante == "π") PI else E)
        nuevaEntrada = true
        hayOperando = true
    }

    fun pulsarPorcentaje() {
        if (hayError) return
        val x = valorActual()
        val a = acumulado
        val resultado = if (a != null && (operadorPendiente == "+" || operadorPendiente == "−")) {
            a * x / 100
        } else {
            x / 100
        }
        entrada = formatear(resultado)
        nuevaEntrada = true
        hayOperando = true
    }

    fun cambiarSigno() {
        if (hayError || entrada == "0") return
        entrada = if (entrada.startsWith("-")) entrada.substring(1) else "-$entrada"
        hayOperando = true
    }

    fun borrar() {
        if (hayError) {
            limpiar()
            return
        }
        if (nuevaEntrada) return
        entrada = entrada.dropLast(1)
        if (entrada.isEmpty() || entrada == "-") entrada = "0"
    }

    fun limpiar() {
        entrada = "0"
        operacion = ""
        acumulado = null
        operadorPendiente = null
        nuevaEntrada = true
        hayOperando = false
        hayError = false
    }

    private fun mostrarError() {
        limpiar()
        entrada = "Error"
        hayError = true
    }

    private fun valorActual(): Double = entrada.toDoubleOrNull() ?: 0.0

    private fun formatear(numero: Double): String {
        if (abs(numero) < 1e-10) return "0"
        val redondeado = BigDecimal(numero).round(MathContext(12)).stripTrailingZeros()
        return if (abs(numero) >= 1e15 || abs(numero) < 1e-6) {
            redondeado.toString().replace("E+", "E")
        } else {
            redondeado.toPlainString()
        }
    }

    fun guardarEstado(): Array<String> = arrayOf(
        entrada, operacion, acumulado?.toString() ?: "", operadorPendiente ?: "",
        nuevaEntrada.toString(), hayOperando.toString(), hayError.toString(), enGrados.toString()
    )

    fun restaurarEstado(estado: Array<String>) {
        entrada = estado[0]
        operacion = estado[1]
        acumulado = estado[2].toDoubleOrNull()
        operadorPendiente = estado[3].ifEmpty { null }
        nuevaEntrada = estado[4].toBoolean()
        hayOperando = estado[5].toBoolean()
        hayError = estado[6].toBoolean()
        enGrados = estado[7].toBoolean()
    }
}
