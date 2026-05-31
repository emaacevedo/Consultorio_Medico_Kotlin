package com.clinicasangabriel.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.clinicasangabriel.MainActivity
import com.clinicasangabriel.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    // Demo credentials — in a production app these would be validated against a secure backend
    private val validUsername = "admin"
    private val validPassword = "clinica2024"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val password = binding.etPassword.text.toString()

            when {
                username.isEmpty() -> {
                    binding.tilUsername.error = "Ingrese el usuario"
                }
                password.isEmpty() -> {
                    binding.tilUsername.error = null
                    binding.tilPassword.error = "Ingrese la contraseña"
                }
                username == validUsername && password == validPassword -> {
                    binding.tilUsername.error = null
                    binding.tilPassword.error = null
                    startMainActivity()
                }
                else -> {
                    binding.tilUsername.error = null
                    binding.tilPassword.error = null
                    Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun startMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
