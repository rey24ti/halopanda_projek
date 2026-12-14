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

class PencarianTukangFragment : Fragment() {

    private lateinit var btnBack: ImageButton
    private lateinit var etSearchTukang: TextInputEditText
    private lateinit var actvKategori: AutoCompleteTextView
    private lateinit var btnCariTukang: MaterialButton
    private lateinit var rvTukang: RecyclerView
    private lateinit var tvEmptyState: TextView
    private lateinit var tvLabelHasil: TextView

    private lateinit var tukangAdapter: TukangAdapter
    private var semuaDataTukang = listOf<Tukang>()
    private var kategoriTerpilih = "Semua Kategori"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_pencarian_tukang, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inisialisasi View
        btnBack = view.findViewById(R.id.btnBack)
        etSearchTukang = view.findViewById(R.id.etSearchTukang)
        actvKategori = view.findViewById(R.id.actvKategori)
        btnCariTukang = view.findViewById(R.id.btnCariTukang)
        rvTukang = view.findViewById(R.id.rvTukang)
        tvEmptyState = view.findViewById(R.id.tvEmptyState)
        tvLabelHasil = view.findViewById(R.id.tvLabelHasil)

        siapkanDataDummy()
        setupDropdownKategori()

        // Setup RecyclerView
        tukangAdapter = TukangAdapter(semuaDataTukang) { tukangTerpilih ->
            Toast.makeText(
                requireContext(),
                "Memilih ${tukangTerpilih.nama} (${tukangTerpilih.tarifHarian})",
                Toast.LENGTH_SHORT
            ).show()
        }

        rvTukang.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = tukangAdapter
        }

        // Tombol Kembali
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // Tombol Cari Tukang
        btnCariTukang.setOnClickListener {
            filterDataTukang()
        }
    }

    private fun setupDropdownKategori() {
        val daftarKategori = listOf(
            "Semua Kategori",
            "Bangunan",
            "Listrik",
            "Pipa / Ledeng",
            "Cat & Interior"
        )
        val adapterDropdown = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            daftarKategori
        )
        actvKategori.setAdapter(adapterDropdown)

        actvKategori.setOnItemClickListener { parent, _, position, _ ->
            kategoriTerpilih = parent.getItemAtPosition(position).toString()
        }
    }

    private fun filterDataTukang() {
        val kataKunci = etSearchTukang.text.toString().trim()

        val hasilFilter = semuaDataTukang.filter { tukang ->
            val cocokKategori = (kategoriTerpilih == "Semua Kategori") ||
                    tukang.kategori.equals(kategoriTerpilih, ignoreCase = true)

            val cocokPencarian = kataKunci.isEmpty() ||
                    tukang.nama.contains(kataKunci, ignoreCase = true) ||
                    tukang.keahlian.contains(kataKunci, ignoreCase = true)

            cocokKategori && cocokPencarian
        }

        tukangAdapter.updateData(hasilFilter)
        tvLabelHasil.text = "Hasil Pencarian (${hasilFilter.size} Tukang)"

        if (hasilFilter.isEmpty()) {
            tvEmptyState.visibility = View.VISIBLE
            rvTukang.visibility = View.GONE
        } else {
            tvEmptyState.visibility = View.GONE
            rvTukang.visibility = View.VISIBLE
        }
    }

    private fun siapkanDataDummy() {
        semuaDataTukang = listOf(
            Tukang("1", "Budi Santoso", "Spesialis Bangunan & Renovasi", "Bangunan", 4.8, 42, 1.2, "Rp 150.000 / hari"),
            Tukang("2", "Ahmad Fauzi", "Instalasi Listrik & Korsleting", "Listrik", 4.9, 65, 2.5, "Rp 175.000 / hari"),
            Tukang("3", "Dedi Kurniawan", "Perbaikan Pipa Bocor & Pompa Air", "Pipa / Ledeng", 4.7, 30, 0.8, "Rp 140.000 / hari"),
            Tukang("4", "Slamet Riyadi", "Pengecatan Dinding & Plafon Gypsum", "Cat & Interior", 4.8, 51, 3.1, "Rp 145.000 / hari"),
            Tukang("5", "Hendra Wijaya", "Pasang Keramik & Cor Dak", "Bangunan", 4.6, 28, 4.0, "Rp 160.000 / hari")
        )
    }
}