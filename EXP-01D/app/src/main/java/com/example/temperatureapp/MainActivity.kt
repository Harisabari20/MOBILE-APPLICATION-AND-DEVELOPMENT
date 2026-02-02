package com.example.temperatureapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val button = findViewById<Button>(R.id.button)
        val button2 = findViewById<Button>(R.id.button2)
        val editText = findViewById<EditText>(R.id.editText)
        val textView = findViewById<TextView>(R.id.textView)


        button.setOnClickListener {
            if (editText.text.toString().isNotEmpty()) {

                val value=editText.text.toString().toDouble();
                val result=(value-32)*5/9
                textView.text=result.toString()

            }
        }
        button2.setOnClickListener {
            if (editText.text.toString().isNotEmpty()) {

                val value=editText.text.toString().toDouble();
                val result2=(value*9/5)+32
                textView.text=result2.toString()

            }

        }
    }
}