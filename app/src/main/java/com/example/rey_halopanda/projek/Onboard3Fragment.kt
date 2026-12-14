package com.example.rey_halopanda.projek

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton

class Onboard3Fragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_onboard3, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnMulaiLogin).setOnClickListener {
            startActivity(Intent(requireContext(), beradaActivity::class.java))
            requireActivity().finish()
        }

    }
}