package com.example.bmi_calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val button=findViewById<Button>(R.id.button3)
        val textView=findViewById<TextView>(R.id.textView2)

        button.setOnClickListener{
            val weight=findViewById<EditText>(R.id.weight).text.toString()
            val height=findViewById<EditText>(R.id.height).text.toString()

            if(weight.isEmpty() || height.isEmpty()){
                textView.text="Please enter both weight and height"
                return@setOnClickListener
            }
            val w=weight.toDouble()
            val h=height.toDouble()/100

            val bmi=w/(h*h)

            val st= when {
                bmi<18->"Underweight"
                bmi<25->"Normal"
                bmi<30->"Overweight"
                else->"Obese"
            }
            textView.text="BMI: %.2f\nStatus: %s".format(bmi,st)
        }
    }
}