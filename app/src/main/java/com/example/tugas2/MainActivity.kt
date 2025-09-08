package com.example.tugas2
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.content.Intent
import android.widget.EditText
class MainActivity : AppCompatActivity() {
    private lateinit var field_1: EditText
    private lateinit var field_2: EditText
    private lateinit var submit_: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        field_1 = findViewById(R.id.field1)
        field_2 = findViewById(R.id.field2)
        submit_ = findViewById(R.id.submit)
        submit_.setOnClickListener {
            val intent = Intent(this, Activity2::class.java)
            intent.putExtra("inputField1", field_1.text.toString())
            intent.putExtra("inputField2", field_2.text.toString())
            startActivity(intent)
        }
    }
}