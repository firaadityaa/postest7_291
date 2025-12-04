package com.najwa.posttest3.pmob290

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        // Inisialisasi Views
        val tvFullName = findViewById<TextView>(R.id.tv_result_full_name)
                val tvUsername = findViewById<TextView>(R.id.tv_result_username)
                val tvAge = findViewById<TextView>(R.id.tv_result_age)
                val tvEmail = findViewById<TextView>(R.id.tv_result_email)
                val tvGender = findViewById<TextView>(R.id.tv_result_gender)

                // Ambil data dari Intent
                val fullName = intent.getStringExtra("FULL_NAME")
        val username = intent.getStringExtra("USERNAME")
        val age = intent.getStringExtra("AGE")
        val email = intent.getStringExtra("EMAIL")
        val gender = intent.getStringExtra("GENDER")

        // Tampilkan data di TextViews
        tvFullName.text = "Full Name: $fullName"
        tvUsername.text = "Username: $username"
        tvAge.text = "Age: $age"
        tvEmail.text = "Email: $email"
        tvGender.text = "Gender: $gender"
    }
}