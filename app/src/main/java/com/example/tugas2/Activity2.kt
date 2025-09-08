package com.example.tugas2

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
class Activity2 : AppCompatActivity() {
    private lateinit var showText1: TextView
    private lateinit var showtext2: TextView
    private lateinit var back: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_2)
        showText1 = findViewById(R.id.fieldR1)
        showtext2 = findViewById(R.id.fieldR2)
        back = findViewById(R.id.backButton)
        showText1.text = intent.getStringExtra("inputField1") ?.takeIf { it.isNotEmpty()}?:"tiada input pada text field pertama"
        showtext2.text = intent.getStringExtra("inputField2") ?.takeIf { it.isNotEmpty()}?:"tiada input pada text field kedua"
        back.setOnClickListener {
            finish()
        }
    }
}