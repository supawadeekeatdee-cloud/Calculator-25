package com.example.calculator_25

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    private  lateinit var display : TextView //แสดงผลตัวแรก
    private var current = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var seconNumber = 0.0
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

        //ตัวเลข 1-9
        val numberButton = listOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9,



        )
        //กำหนด event ให้ปุ่มตัวเลขทุกปุ่ม
        for (id in numberButton){
            findViewById<Button>(id).setOnClickListener {
                numberClicked((it as Button).text.toString())
            }
        }
        //เชื่อมโยงปุ่มคำนวณ
        findViewById<Button>(R.id.btnPlus).setOnClickListener { operatorClicked("+") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { operatorClicked("*") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { operatorClicked("-") }
        findViewById<Button>(R.id.bthDivide).setOnClickListener { operatorClicked("/") }


        //เชื่อมโยงปุ่มพิฌศษ
        findViewById<Button>(R.id.btnEqals).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clearAll() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { addDot() }
        findViewById<Button>(R.id.btnSign).setOnClickListener { toogleSign() }
        findViewById<Button>(R.id.btnDeL2).setOnClickListener { deleteLast() }


    }
    //เมื่อกดปุ่มตัวเลข
    private fun  numberClicked(value: String){
        if (isNewOperation){
            display.text = ""
            isNewOperation = false
        }
        current += value
        display.text = current

    }
    //เมื่อกดปุ่มเครื่องหมาย
    private fun operatorClicked(op: String){
        if (current.isEmpty()){
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }
    //เมื่อกดปุ่มคำนวณ
    private fun calculateResult(){
        if (current.isEmpty()){
            seconNumber = current.toDouble()
            result = when (operator){
                "+" -> firstNumber + seconNumber
                "-" -> firstNumber - seconNumber
                "*" -> firstNumber * seconNumber
                "/" -> if (seconNumber != 0.0)firstNumber/seconNumber else Double.NaN
                "%" -> if (seconNumber!= 0.0)firstNumber%seconNumber else Double.NaN
                else -> 0.0

            }
            val formattedResult = if (result.isNaN()){
                "Cannot divied by zero"

            }else if (result == result.toLong().toDouble()){
                result.toLong().toString()
            }else{
                result.toString()
            }
            display.text = formattedResult
            current = if(result.isNaN()) "" else formattedResult
            isNewOperation =true

        }
    }
    private fun clearAll(){
        current = ""
        operator = ""
        firstNumber= 0.0
        seconNumber=0.0
        result=0.0
        isNewOperation = true
        display.text = "0"

    }
    private fun deleteLast(){
        if (current.isEmpty()){
            current = current.dropLast(1)
            display.text = if (current.isEmpty())"0" else current
        }
    }
    private  fun  addDot(){
        if (isNewOperation){
            current = "0"
            isNewOperation = false
        }
        if (!current.contains(".")){
            current += "."
            display.text = current
        }


    }

    private fun toogleSign(){
        if (current.isEmpty()&&current != "0"){
            current = if (current.startsWith(".")){
                current.substring(1)

            }else{
                "-$current"
            }
            display.text = current
        }
    }
}