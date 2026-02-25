package com.example.gesture_app

import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GestureDetectorCompat

class MainActivity : AppCompatActivity() {

    private lateinit var textView: TextView
    private lateinit var gestureDetector: GestureDetectorCompat

    private var textSizeValue = 24f
    private var startX = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.txtHello)

        gestureDetector = GestureDetectorCompat(this, MyGestureListener())

        textView.setOnTouchListener { _, event ->

            gestureDetector.onTouchEvent(event)

            when (event.action) {

                MotionEvent.ACTION_DOWN -> {
                    startX = event.x
                }

                MotionEvent.ACTION_UP -> {
                    val endX = event.x
                    val diffX = endX - startX

                    if (kotlin.math.abs(diffX) > 100) {
                        if (diffX > 0) {
                            textView.text = "Dragged Right Side"
                        } else {
                            textView.text = "Dragged Left Side"
                        }
                    }
                }
            }
            true
        }
    }

    inner class MyGestureListener : GestureDetector.SimpleOnGestureListener() {

        // ✅ Single Tap → Increase Text Size
        override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
            textSizeValue += 5f
            textView.textSize = textSizeValue
            return true
        }

        // ✅ Double Tap → Show New Page (inside same activity)
        override fun onDoubleTap(e: MotionEvent): Boolean {

            val newTextView = TextView(this@MainActivity)
            newTextView.text = "Hello World!"
            newTextView.textSize = 28f
            newTextView.setPadding(50, 200, 50, 50)

            setContentView(newTextView)

            return true
        }
    }
}