package com.example.scientificcal

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private var currentInput = ""
    private var lastOperator = ""
    private var firstNumber = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tvResult = findViewById(R.id.tvResult)

        // Number buttons
        val numberIds = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9
        )

        for (id in numberIds) {
            findViewById<Button>(id).setOnClickListener {
                onNumberClick((it as Button).text.toString())
            }
        }

        // Dot
        findViewById<Button>(R.id.btndot).setOnClickListener {
            onNumberClick(".")
        }

        // Operators
        findViewById<Button>(R.id.btnplus).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnm).setOnClickListener { onOperatorClick("*") }
        findViewById<Button>(R.id.btnd).setOnClickListener { onOperatorClick("/") }
        findViewById<Button>(R.id.btn).setOnClickListener { onOperatorClick("-") }

        // Equal
        findViewById<Button>(R.id.btnequal).setOnClickListener { calculateResult() }

        // Clear
        findViewById<Button>(R.id.btnc).setOnClickListener { clearAll() }

        // Scientific functions
        findViewById<Button>(R.id.btns).setOnClickListener { applyFunction("sin") }
        findViewById<Button>(R.id.btncs).setOnClickListener { applyFunction("cos") }
        findViewById<Button>(R.id.btnt).setOnClickListener { applyFunction("tan") }
        findViewById<Button>(R.id.btnl).setOnClickListener { applyFunction("log") }
        findViewById<Button>(R.id.btnr).setOnClickListener { applyFunction("sqrt") }
    }

    // =============================
    // Number Click
    // =============================
    private fun onNumberClick(value: String) {
        if (isNewOperation) {
            currentInput = ""
            isNewOperation = false
        }
        currentInput += value
        tvResult.text = currentInput
    }

    // =============================
    // Operator Click
    // =============================
    private fun onOperatorClick(operator: String) {
        firstNumber = tvResult.text.toString().toDouble()
        lastOperator = operator
        isNewOperation = true
    }

    // =============================
    // Calculate
    // =============================
    private fun calculateResult() {
        val secondNumber = tvResult.text.toString().toDouble()
        val result = when (lastOperator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> firstNumber / secondNumber
            else -> secondNumber
        }

        tvResult.text = result.toString()
        isNewOperation = true
    }

    // =============================
    // Scientific Functions
    // =============================
    private fun applyFunction(func: String) {
        val value = tvResult.text.toString().toDouble()

        val result = when (func)
        {
            "sin" -> sin(Math.toRadians(value))
            "cos" -> cos(Math.toRadians(value))
            "tan" -> tan(Math.toRadians(value))
            "log" -> log10(value)
            "sqrt" -> sqrt(value)
            else -> value
        }

        tvResult.text = String.format("%.6f", result)
        isNewOperation = true
    }

    // =============================
    // Clear
    // =============================
    private fun clearAll() {
        currentInput = ""
        firstNumber = 0.0
        lastOperator = ""
        tvResult.text = "0"
        isNewOperation = true
    }
}