package com.example.counter_app

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val textView=findViewById<TextView>(R.id.textView)
        val button=findViewById<Button>(R.id.button)
        val button2=findViewById<Button>(R.id.button2)

        var count=0
        button.setOnClickListener{
            count++
                textView.text=count.toString()


        }
        button2.setOnClickListener{
            count--
            textView.text=count.toString()

        }


    }
}