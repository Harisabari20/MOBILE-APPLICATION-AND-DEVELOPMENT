package com.example.myapplication
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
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
        val textview = findViewById<TextView>(R.id.textview)
        val button = findViewById<Button>(R.id.button)
        val button2 = findViewById<Button>(R.id.button2)
        val button3 = findViewById<Button>(R.id.button3)
        val main = findViewById<LinearLayout>(R.id.main)
        var size = 20f
        button.setOnClickListener {
            textview.setTextSize(size)
            size += 5
        }
        var col = 0
        button2.setOnClickListener {
            when (col % 3) {
                0 -> textview.setTextColor(Color.RED)
                1 -> textview.setTextColor(Color.GREEN)
                2 -> textview.setTextColor(Color.BLUE)
            }
            col++
        }
        var bg = 0
        button3.setOnClickListener {
            when (bg % 3) {
                0 -> main.setBackgroundColor(Color.RED)
                1 -> main.setBackgroundColor(Color.GREEN)
                2 -> main.setBackgroundColor(Color.BLUE)
            }
            bg++
        }

    }
}
