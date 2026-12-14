package com.example.rey_halopanda.projek

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.rey_halopanda.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash) // Sesuaikan dengan layout Splash Anda

        // Delay 2 detik lalu langsung menuju Halaman Login
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, loginActivity::class.java))
            finish() // Tutup Splash agar tidak bisa di-back
        }, 2000) // 2000 milidetik = 2 detik
    }
}