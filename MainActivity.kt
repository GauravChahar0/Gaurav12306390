package com.example.gaurav_12306390

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var b: Button
    lateinit var d1: EditText
    lateinit var d2: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        b = findViewById(R.id.button1)
        d1 = findViewById(R.id.E1)
        d2 = findViewById(R.id.E2)

        b.setOnClickListener {
            var days = d2.text.toString().toInt() - d1.text.toString().toInt()

            if(days > 7){
                Toast.makeText(this, "You have Fine of " + (days-7) * 0.5, Toast.LENGTH_LONG).show()
            }
            else{
                Toast.makeText(this, "You don't have fine", Toast.LENGTH_LONG).show()
            }
        }
    }
}