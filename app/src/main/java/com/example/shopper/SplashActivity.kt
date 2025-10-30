package com.example.shopper

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Sembunyikan ActionBar
        supportActionBar?.hide()

        val splashRoot = findViewById<ConstraintLayout>(R.id.splash_root)

        // Tambahkan OnClickListener ke root layout
        splashRoot.setOnClickListener {
            // Pindah ke AuthActivity
            val intent = Intent(this, AuthActivity::class.java)
            startActivity(intent)
            // Selesaikan SplashActivity agar tidak bisa kembali
            finish()
        }
    }
}