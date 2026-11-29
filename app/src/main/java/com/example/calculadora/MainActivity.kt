package com.example.calculadora

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadora.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private val calculadora = Calculadora()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        savedInstanceState?.getStringArray("estado")?.let {
            calculadora.restaurarEstado(it)
        }
        actualizarPantalla()
    }

    override fun onStart() {
        super.onStart()

        binding.btn0.setOnClickListener(this)
        binding.btn1.setOnClickListener(this)
        binding.btn2.setOnClickListener(this)
        binding.btn3.setOnClickListener(this)
        binding.btn4.setOnClickListener(this)
        binding.btn5.setOnClickListener(this)
        binding.btn6.setOnClickListener(this)
        binding.btn7.setOnClickListener(this)
        binding.btn8.setOnClickListener(this)
        binding.btn9.setOnClickListener(this)
        binding.btnDecimal.setOnClickListener(this)

        binding.btnSumar.setOnClickListener(this)
        binding.btnRestar.setOnClickListener(this)
        binding.btnMultiplicar.setOnClickListener(this)
        binding.btnDividir.setOnClickListener(this)
        binding.btnIgual.setOnClickListener(this)

        binding.btnLimpiar.setOnClickListener(this)
        binding.btnBorrar.setOnClickListener(this)
        binding.btnPorcentaje.setOnClickListener(this)
        binding.btnSigno.setOnClickListener(this)

        binding.btnModo?.setOnClickListener(this)
        binding.btnPi?.setOnClickListener(this)
        binding.btnE?.setOnClickListener(this)
        binding.btnSin?.setOnClickListener(this)
        binding.btnCos?.setOnClickListener(this)
        binding.btnTan?.setOnClickListener(this)
        binding.btnLn?.setOnClickListener(this)
        binding.btnLog?.setOnClickListener(this)
        binding.btnInverso?.setOnClickListener(this)
        binding.btnCuadrado?.setOnClickListener(this)
        binding.btnPotencia?.setOnClickListener(this)
        binding.btnRaiz?.setOnClickListener(this)
        binding.btnFactorial?.setOnClickListener(this)
        binding.btnAbsoluto?.setOnClickListener(this)
        binding.btnDiezX?.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            binding.btn0.id, binding.btn1.id, binding.btn2.id, binding.btn3.id, binding.btn4.id,
            binding.btn5.id, binding.btn6.id, binding.btn7.id, binding.btn8.id, binding.btn9.id ->
                calculadora.pulsarNumero((v as Button).text.toString())

            binding.btnDecimal.id -> calculadora.pulsarDecimal()

            binding.btnSumar.id -> calculadora.pulsarOperador("+")
            binding.btnRestar.id -> calculadora.pulsarOperador("−")
            binding.btnMultiplicar.id -> calculadora.pulsarOperador("×")
            binding.btnDividir.id -> calculadora.pulsarOperador("÷")
            binding.btnPotencia?.id -> calculadora.pulsarOperador("^")
            binding.btnIgual.id -> calculadora.pulsarIgual()

            binding.btnLimpiar.id -> calculadora.limpiar()
            binding.btnBorrar.id -> calculadora.borrar()
            binding.btnPorcentaje.id -> calculadora.pulsarPorcentaje()
            binding.btnSigno.id -> calculadora.cambiarSigno()

            binding.btnModo?.id -> calculadora.enGrados = !calculadora.enGrados
            binding.btnPi?.id -> calculadora.pulsarConstante("π")
            binding.btnE?.id -> calculadora.pulsarConstante("e")

            binding.btnSin?.id -> calculadora.pulsarFuncion("sin")
            binding.btnCos?.id -> calculadora.pulsarFuncion("cos")
            binding.btnTan?.id -> calculadora.pulsarFuncion("tan")
            binding.btnLn?.id -> calculadora.pulsarFuncion("ln")
            binding.btnLog?.id -> calculadora.pulsarFuncion("log")
            binding.btnInverso?.id -> calculadora.pulsarFuncion("1/x")
            binding.btnCuadrado?.id -> calculadora.pulsarFuncion("x²")
            binding.btnRaiz?.id -> calculadora.pulsarFuncion("√")
            binding.btnFactorial?.id -> calculadora.pulsarFuncion("x!")
            binding.btnAbsoluto?.id -> calculadora.pulsarFuncion("|x|")
            binding.btnDiezX?.id -> calculadora.pulsarFuncion("10ˣ")
        }
        actualizarPantalla()
    }

    private fun actualizarPantalla() {
        binding.textoResultado.text = calculadora.entrada
        binding.textoOperacion.text = calculadora.operacion
        binding.btnModo?.text = getString(if (calculadora.enGrados) R.string.btn_grados else R.string.btn_radianes)
        binding.textoModo?.text = getString(if (calculadora.enGrados) R.string.modo_grados else R.string.modo_radianes)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putStringArray("estado", calculadora.guardarEstado())
    }
}
