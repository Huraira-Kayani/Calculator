package com.devk.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var editInput: EditText
    private lateinit var editHistory: EditText
    private lateinit var editAnswer: EditText

    private var isDegree = true
    private var currentOperator = ""
    private var firstValue = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editInput = findViewById(R.id.editInput)
        editHistory = findViewById(R.id.editHistory)
        editAnswer = findViewById(R.id.editAnswer)

        val numberButtons = listOf(
            R.id.button_0, R.id.button_1, R.id.button_2, R.id.button_3,
            R.id.button_4, R.id.button_5, R.id.button_6,
            R.id.button_7, R.id.button_8, R.id.button_9
        )

        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener {
                editInput.append((it as Button).text)
            }
        }

        setOperator(R.id.button_add, "+")
        setOperator(R.id.button_min, "-")
        setOperator(R.id.button_mul, "×")
        setOperator(R.id.button_div, "÷")

        findViewById<Button>(R.id.button_eql).setOnClickListener { calculate() }

        findViewById<Button>(R.id.button_ac).setOnClickListener {
            editInput.setText("")
            editHistory.setText("")
            editAnswer.setText("")
            firstValue = 0.0
            currentOperator = ""
        }

        findViewById<Button>(R.id.button_clear).setOnClickListener {
            val text = editInput.text.toString()
            if (text.isNotEmpty())
                editInput.setText(text.dropLast(1))
        }

        findViewById<Button>(R.id.button_pi).setOnClickListener {
            editInput.append(Math.PI.toString())
        }

        findViewById<Button>(R.id.button_e).setOnClickListener {
            editInput.append(Math.E.toString())
        }

        findViewById<Button>(R.id.button_deg).setOnClickListener {
            isDegree = !isDegree
            (it as Button).text = if (isDegree) "deg" else "rad"
        }

        findViewById<Button>(R.id.button_sin).setOnClickListener {
            if (editInput.text.isNotEmpty()) {
                val value = editInput.text.toString().toDouble()
                val rad = if (isDegree) Math.toRadians(value) else value
                val result = sin(rad)
                editHistory.setText("sin($value)")
                editAnswer.setText(result.toString())
                editInput.setText("")
            }
        }
    }

    private fun setOperator(buttonId: Int, op: String) {
        findViewById<Button>(buttonId).setOnClickListener {
            if (editInput.text.isNotEmpty()) {
                firstValue = editInput.text.toString().toDouble()
                currentOperator = op
                editHistory.setText("${editInput.text}$op")
                editInput.setText("")
            }
        }
    }

    private fun calculate() {
        if (editInput.text.isNotEmpty() && currentOperator.isNotEmpty()) {
            val secondValue = editInput.text.toString().toDouble()
            val result = when (currentOperator) {
                "+" -> firstValue + secondValue
                "-" -> firstValue - secondValue
                "×" -> firstValue * secondValue
                "÷" -> firstValue / secondValue
                else -> 0.0
            }

            editHistory.append(secondValue.toString())
            editAnswer.setText(result.toString())
            editInput.setText("")
            currentOperator = ""
        }
    }
}
