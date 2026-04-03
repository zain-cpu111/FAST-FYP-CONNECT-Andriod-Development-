package com.example.fastfypconnect.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.fastfypconnect.R
import com.example.fastfypconnect.models.DataSource

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        supportActionBar?.hide()

        val etRollNumber = findViewById<EditText>(R.id.etRollNumber)
        val etPassword   = findViewById<EditText>(R.id.etPassword)
        val btnLogin     = findViewById<Button>(R.id.btnLogin)

        // Pre-fill for demo purposes
        etRollNumber.setText("23F-0001")
        etPassword.setText("password123")

        btnLogin.setOnClickListener {
            val roll = etRollNumber.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            if (roll.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // F1: Pass student data to MainActivity using Intent Extras
            // Rule: NO global variables — all data travels through Intent
            val student = DataSource.loggedInStudent
            val intent = Intent(this, MainActivity::class.java).apply {
                putExtra("STUDENT_NAME",     student.name)
                putExtra("STUDENT_ROLL",     student.rollNumber)
                putExtra("STUDENT_DEPT",     student.department)
                putExtra("STUDENT_SEMESTER", student.semester)
                putExtra("STUDENT_CGPA",     student.cgpa)
                putExtra("STUDENT_EMAIL",    student.email)
            }
            startActivity(intent)
            finish()
        }
    }
}