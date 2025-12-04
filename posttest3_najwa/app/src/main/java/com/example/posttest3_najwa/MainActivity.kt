package com.example.posttest3_najwa

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etFullName: EditText = findViewById(R.id.etFullName)
        val etUsername: EditText = findViewById(R.id.etUsername)
        val etAge: EditText = findViewById(R.id.etAge)
        val etEmail: EditText = findViewById(R.id.etEmail)
        val etPassword: EditText = findViewById(R.id.etPassword)
        val etConfirmPassword: EditText = findViewById(R.id.etConfirmPassword)
        val rbMale: RadioButton = findViewById(R.id.rbMale)
        val rbFemale: RadioButton = findViewById(R.id.rbFemale)
        val btnSubmit: Button = findViewById(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val fullName = etFullName.text.toString()
            val username = etUsername.text.toString()
            val age = etAge.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()
            val gender = if (rbMale.isChecked) "Laki-laki" else "Perempuan"

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("fullName", fullName)
                intent.putExtra("username", username)
                intent.putExtra("age", age)
                intent.putExtra("email", email)
                intent.putExtra("gender", gender)
                startActivity(intent)
            }
        }
    }
}
