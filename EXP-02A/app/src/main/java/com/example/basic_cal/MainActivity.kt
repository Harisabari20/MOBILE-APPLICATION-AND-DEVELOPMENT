package com.example.basic_cal

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val firstNumber=findViewById<TextInputEditText>(R.id.firstNumber)
        val secondNumber=findViewById<TextInputEditText>(R.id.secondNumber)
        val result=findViewById<TextView>(R.id.textView)

        val add=findViewById<Button>(R.id.button4)
        val sub=findViewById<Button>(R.id.button5)
        val mul=findViewById<Button>(R.id.button6)
        val div=findViewById<Button>(R.id.button7)
        val mod=findViewById<Button>(R.id.button8)

        val clear=findViewById<Button>(R.id.button)
        clear.setOnClickListener{
            firstNumber.text?.clear()
            secondNumber.text?.clear()
            result.text=""
        }
        fun calculate(op:Char){
            val n1=firstNumber.text.toString()
            val n2=secondNumber.text.toString()

            if (n1.isEmpty() || n2.isEmpty()){
                result.text="Enter both numbers"
                return
            }

            val a=n1.toDouble()
            val b=n2.toDouble()
            var res=0.0

            when(op){
                '+'-> res=a+b;
                '-'-> res=a-b;
                '*'-> res=a*b;
                '/'->{
                    if(b==0.0){
                        result.text="Cannot divide by zero"
                        return
                    }
                    else{
                        res=a/b;
                    }
                }
                '%'-> res=a%b;
            }
            result.text=res.toString()


            }
            add.setOnClickListener{ calculate('+') }
            sub.setOnClickListener{ calculate('-') }
            mul.setOnClickListener{ calculate('*') }
            div.setOnClickListener{ calculate('/') }
            mod.setOnClickListener{ calculate('%') }


            }

        }


