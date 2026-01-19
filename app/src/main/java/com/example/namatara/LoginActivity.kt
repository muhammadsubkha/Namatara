package com.example.namatara

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.namatara.api.ApiClient
import com.example.namatara.databinding.ActivityLoginBinding
import com.example.namatara.data.model.LoginRequest
import com.example.namatara.data.model.LoginResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val username = binding.edtUsername.text.toString().trim()
            val password = binding.edtPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Username atau Password tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            performLogin(username, password)
        }

        binding.btnSignup.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun performLogin(username: String, password: String) {
        val loginRequest = LoginRequest(username, password)

        ApiClient.instance.loginUser(loginRequest).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                if (response.isSuccessful) {
                    val loginResponse = response.body()

                    loginResponse?.token?.let { token ->
                        saveAuthToken(this@LoginActivity, token)
                    }

                    Toast.makeText(this@LoginActivity, "Login Berhasil! Selamat datang ${loginResponse?.fullName}", Toast.LENGTH_SHORT).show()
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Username atau password salah", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                // Gagal koneksi ke server atau API tidak berjalan
                Toast.makeText(this@LoginActivity, "Gagal terhubung ke API: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }

    private fun saveAuthToken(context: Context, token: String) {
        val prefs = context.getSharedPreferences("AUTH_PREFS", Context.MODE_PRIVATE)
        prefs.edit().putString("AUTH_TOKEN", token).apply()
    }
}
