package com.example.temperatureconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.example.ass5.R


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tempInput = findViewById<EditText>(R.id.editTemperature)
        val btnToCelsius = findViewById<Button>(R.id.btnToCelsius)
        val btnToFahrenheit = findViewById<Button>(R.id.btnToFahrenheit)
        val resultText = findViewById<TextView>(R.id.textResult)

        btnToCelsius.setOnClickListener {
            val input = tempInput.text.toString()
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a temperature", Toast.LENGTH_SHORT).show()
            } else {
                val fahrenheit = input.toDouble()
                val celsius = (fahrenheit - 32) * 5 / 9
                resultText.text = "Celsius: %.2f °C".format(celsius)
            }
        }

        btnToFahrenheit.setOnClickListener {
            val input = tempInput.text.toString()
            if (input.isEmpty()) {
                Toast.makeText(this, "Please enter a temperature", Toast.LENGTH_SHORT).show()
            } else {
                val celsius = input.toDouble()
                val fahrenheit = (celsius * 9 / 5) + 32
                resultText.text = "Fahrenheit: %.2f °F".format(fahrenheit)
            }
        }
    }
}