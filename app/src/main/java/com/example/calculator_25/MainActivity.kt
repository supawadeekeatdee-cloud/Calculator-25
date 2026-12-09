package com.example.calculator_25

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var secondNumber = 0.0
    private var result = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        display = findViewById(R.id.txtDisplay)
        display.text = "0"

        // ตัวเลข 0-9
        val numberButtons = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9
        )
        // กำหนด event ให้ปุ่มตัวเลขทุกปุ่ม
        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        // เชื่อมโยงปุ่มคำนวณ
        findViewById<Button>(R.id.btnPlus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.bthDivide).setOnClickListener { operatorClicked("/") }
        findViewById<Button>(R.id.bthMod2).setOnClickListener { operatorClicked("%") }

        // เชื่อมโยงปุ่มพิเศษ
        findViewById<Button>(R.id.btnEqals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnSign).setOnClickListener { toogleSign() }
        findViewById<Button>(R.id.btnDeL2).setOnClickListener { deleteLast() }
    }

    // เมื่อกดปุ่มตัวเลข
    private fun numberClicked(value: String) {
        if (isNewOperation) {
            current = value
            isNewOperation = false
        } else {
            if (current == "0") {
                current = value
            } else {
                current += value
            }
        }
        display.text = current
    }

    // เมื่อกดปุ่มเครื่องหมาย
    private fun operatorClicked(op: String) {
        if (current.isNotEmpty()) {
            if (operator.isNotEmpty() && !isNewOperation) {
                calculateIntermediate()
            } else {
                firstNumber = current.toDoubleOrNull() ?: 0.0
            }
            operator = op
            isNewOperation = true
        } else if (operator.isNotEmpty()) {
            operator = op
        }
    }

    private fun calculateIntermediate() {
        val second = current.toDoubleOrNull() ?: return
        val res = when (operator) {
            "+" -> firstNumber + second
            "-" -> firstNumber - second
            "*" -> firstNumber * second
            "/" -> if (second != 0.0) firstNumber / second else Double.NaN
            "%" -> if (second != 0.0) firstNumber % second else Double.NaN
            else -> second
        }
        if (res.isNaN() || res.isInfinite()) {
            display.text = "Cannot divide by zero"
            current = ""
            operator = ""
            isNewOperation = true
        } else {
            firstNumber = res
            val formatted = formatResult(res)
            display.text = formatted
            current = formatted
        }
    }

    // เมื่อกดปุ่มคำนวณ (=)
    private fun calculateResult() {
        if (operator.isNotEmpty() && current.isNotEmpty()) {
            secondNumber = current.toDoubleOrNull() ?: 0.0
            result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> if (secondNumber != 0.0) firstNumber / secondNumber else Double.NaN
                "%" -> if (secondNumber != 0.0) firstNumber % secondNumber else Double.NaN
                else -> 0.0
            }

            if (result.isNaN() || result.isInfinite()) {
                display.text = "Cannot divide by zero"
                current = ""
            } else {
                val formattedResult = formatResult(result)
                display.text = formattedResult
                current = formattedResult
            }
            operator = ""
            isNewOperation = true
        }
    }

    private fun formatResult(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }

    private fun clearAll() {
        current = ""
        operator = ""
        firstNumber = 0.0
        secondNumber = 0.0
        result = 0.0
        isNewOperation = true
        display.text = "0"
    }

    private fun deleteLast() {
        if (!isNewOperation && current.isNotEmpty()) {
            current = current.dropLast(1)
            if (current.isEmpty() || current == "-") {
                current = "0"
                isNewOperation = true
            }
            display.text = current
        }
    }

    private fun addDot() {
        if (isNewOperation) {
            current = "0."
            isNewOperation = false
        } else if (!current.contains(".")) {
            if (current.isEmpty()) {
                current = "0."
            } else {
                current += "."
            }
        }
        display.text = current
    }

    private fun toogleSign() {
        if (current.isNotEmpty() && current != "0") {
            current = if (current.startsWith("-")) {
                current.substring(1)
            } else {
                "-$current"
            }
            display.text = current
        }
    }
}