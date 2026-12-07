
package com.example.campustaxiapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnSignIn = findViewById<Button>(R.id.btnSignIn)
        val txtCreateAccount = findViewById<TextView>(R.id.txtCreateAccount)
        val txtForgotPassword = findViewById<TextView>(R.id.txtForgotPassword)

        btnSignIn.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            // Check whether the email field is empty.
            if (email.isEmpty()) {
                etEmail.error = "Please enter your email"
                return@setOnClickListener
            }

            // Check whether the email address is valid.
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Please enter a valid email address"
                return@setOnClickListener
            }

            // Check whether the password field is empty.
            if (password.isEmpty()) {
                etPassword.error = "Please enter your password"
                return@setOnClickListener
            }

            // Demo login: continue to the home screen.
            startActivity(Intent(this, HomeActivity::class.java))
            finish()
        }

        txtCreateAccount.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        txtForgotPassword.setOnClickListener {
            Toast.makeText(
                this,
                "Password recovery will be added next.",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
