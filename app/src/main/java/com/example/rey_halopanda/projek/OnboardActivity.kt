package com.example.rey_halopanda.projek

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.rey_halopanda.databinding.ActivityOnboardBinding
import com.example.rey_halopanda.projek.onboard.Onboard1Fragment
import com.example.rey_halopanda.projek.onboard.Onboard2Fragment

class OnboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOnboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOnboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val fragmentsList = listOf(
            Onboard1Fragment(),
            Onboard2Fragment(),
            Onboard3Fragment()
        )
        val adapter = OnboardFragmentAdapter(this, fragmentsList)
        binding.onboardViewPager.adapter = adapter

        binding.dotIndicator.attachTo(binding.onboardViewPager)

        binding.tvLewati.setOnClickListener {
            startActivity(Intent(this, beradaActivity::class.java))
            finish()
        }
    }
}