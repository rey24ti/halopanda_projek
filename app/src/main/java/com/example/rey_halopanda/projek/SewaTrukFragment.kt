package com.example.rey_halopanda.projek

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class SewaTrukFragment : Fragment() {

    private lateinit var btnBack: ImageButton
    private lateinit var etTujuanPengiriman: TextInputEditText
    private lateinit var actvJenisTruk: AutoCompleteTextView
    private lateinit var btnCariTruk: MaterialButton
    private lateinit var rvTruk: RecyclerView
    private lateinit var tvLabelHasilTruk: TextView

    private lateinit var trukAdapter: TrukAdapter
    private var semuaDataTruk = listOf<Truk>()
    private var kategoriTerpilih = "Semua Armada"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_sewa_truk, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        btnBack = view.findViewById(R.id.btnBack)
        etTujuanPengiriman = view.findViewById(R.id.etTujuanPengiriman)
        actvJenisTruk = view.findViewById(R.id.actvJenisTruk)
        btnCariTruk = view.findViewById(R.id.btnCariTruk)
        rvTruk = view.findViewById(R.id.rvTruk)
        tvLabelHasilTruk = view.findViewById(R.id.tvLabelHasilTruk)

        siapkanDataDummy()
        setupDropdownJenisTruk()

        trukAdapter = TrukAdapter(semuaDataTruk) { trukTerpilih ->
            val tujuan = etTujuanPengiriman.text.toString().trim()
            if (tujuan.isEmpty()) {
                etTujuanPengiriman.error = "Masukkan alamat tujuan pengiriman dulu"
                etTujuanPengiriman.requestFocus()
            } else {
                Toast.makeText(
                    requireContext(),
                    "Memesan ${trukTerpilih.nama} ke $tujuan (${trukTerpilih.tarif})",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        rvTruk.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = trukAdapter
        }

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        btnCariTruk.setOnClickListener {
            filterDataTruk()
        }
    }

    private fun setupDropdownJenisTruk() {
        val daftarJenis = listOf(
            "Semua Armada",
            "Pick Up",
            "Engkel (CDE)",
            "Double (CDD)",
            "Dump Truck"
        )
        val adapterDropdown = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            daftarJenis
        )
        actvJenisTruk.setAdapter(adapterDropdown)

        actvJenisTruk.setOnItemClickListener { parent, _, position, _ ->
            kategoriTerpilih = parent.getItemAtPosition(position).toString()
        }
    }

    private fun filterDataTruk() {
        val hasilFilter = if (kategoriTerpilih == "Semua Armada") {
            semuaDataTruk
        } else {
            semuaDataTruk.filter { it.kategori.equals(kategoriTerpilih, ignoreCase = true) }
        }

        trukAdapter.updateData(hasilFilter)
        tvLabelHasilTruk.text = "Armada Tersedia (${hasilFilter.size} Unit)"
    }

    private fun siapkanDataDummy() {
        semuaDataTruk = listOf(
            Truk("1", "Pick Up Bak Terbuka", "Pick Up", "Maks. Muatan 1 Ton • Cocok untuk semen & cat", "Ukuran Bak: 240 x 160 x 35 cm", "Rp 250.000 / rit"),
            Truk("2", "Truk Engkel Bak (CDE)", "Engkel (CDE)", "Maks. Muatan 2.5 Ton • Cocok untuk bata & besi", "Ukuran Bak: 310 x 170 x 50 cm", "Rp 450.000 / rit"),
            Truk("3", "Truk Double Bak (CDD)", "Double (CDD)", "Maks. Muatan 4.5 Ton • Kapasitas proyek besar", "Ukuran Bak: 420 x 190 x 60 cm", "Rp 750.000 / rit"),
            Truk("4", "Dump Truck Pasir & Batu", "Dump Truck", "Maks. Muatan 7 Kubik • Hidrolik bongkar muat", "Kapasitas Bak: 6 - 8 m³", "Rp 900.000 / rit")
        )
    }
}