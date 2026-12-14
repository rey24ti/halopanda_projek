package com.example.rey_halopanda.projek

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.HorizontalScrollView
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R

class KategoriFragment : Fragment() {

    private lateinit var rvKategoriGrid: RecyclerView
    private lateinit var adapter: KategoriGridAdapter

    private val semuaKategori = mutableListOf<KategoriGridModel>()
    private val kategoriTampil = mutableListOf<KategoriGridModel>()

    private var filterTabAktif = "Semua Kategori"
    private var kataKunciSearch = ""
    private var modeUrut = 0 // 0: Default, 1: Produk Terbanyak, 2: Produk Paling Sedikit
    private var hanyaPopuler = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_kategori, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvKategoriGrid = view.findViewById(R.id.rvKategoriGrid)
        val etSearch = view.findViewById<EditText>(R.id.etSearchKategori)

        // Klik Ikon Keranjang di Pojok Kanan Atas
        view.findViewById<View>(R.id.ivCartHeaderKategori)?.setOnClickListener {
            bukaKeranjang()
        }

        // Klik Ikon Search di Pojok Kanan Atas
        view.findViewById<View>(R.id.ivSearchHeaderKategori)?.setOnClickListener {
            bukaPencarianGlobal()
        }

        // 1. Setup Data & RecyclerView
        siapkanDataKategori()
        rvKategoriGrid.layoutManager = GridLayoutManager(requireContext(), 2)
        adapter = KategoriGridAdapter(kategoriTampil)
        rvKategoriGrid.adapter = adapter

        // 2. Fitur Search Real-Time & Enter
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                kataKunciSearch = s?.toString()?.trim() ?: ""
                terapkanFilter()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        etSearch.setOnEditorActionListener { _, _, _ ->
            kataKunciSearch = etSearch.text.toString().trim()
            terapkanFilter()
            true
        }

        // 3. Hubungkan Ikon Header (Search, Keranjang) & Ikon Filter di dalam Search Bar
        setupTombolHeaderDanFilter(view, etSearch)

        // 4. Hubungkan Tombol Tab Filter di bawah Search Bar (Semua Kategori, Material Bangunan, Peralatan, dll)
        setupTabFilterHorizontal(view)

        // 5. Tombol Penawaran Proyek
        view.findViewById<View>(R.id.btnMintaPenawaran)?.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, GrosirFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    private fun setupTombolHeaderDanFilter(rootView: View, etSearch: EditText) {
        val ivCart = findViewByPossibleIds(rootView, "ivCart", "ivCartKategori", "btnCart", "btnKeranjang", "ivCartHeaderKategori")
        val ivSearchTop = findViewByPossibleIds(rootView, "ivSearch", "ivSearchTop", "btnSearchKategori", "ivSearchHeaderKategori")
        val ivFilter = findViewByPossibleIds(rootView, "ivFilter", "ivFilterKategori", "btnFilter", "btnFilterKategori")

        ivCart?.setOnClickListener { bukaKeranjang() }
        ivSearchTop?.setOnClickListener { bukaPencarianGlobal() }
        ivFilter?.setOnClickListener { tampilkanDialogFilter() }

        // Deteksi otomatis ikon Filter di sebelah kanan EditText Search
        val parentSearch = etSearch.parent as? ViewGroup
        if (parentSearch != null && ivFilter == null) {
            for (i in 0 until parentSearch.childCount) {
                val child = parentSearch.getChildAt(i)
                if (child is ImageView && i > parentSearch.indexOfChild(etSearch)) {
                    child.setOnClickListener { tampilkanDialogFilter() }
                }
            }
        }

        // Deteksi otomatis 2 ikon di pojok kanan atas sejajar judul "Kategori"
        if (ivCart == null || ivSearchTop == null) {
            val headerIcons = mutableListOf<ImageView>()
            kumpulkanIkonHeader(rootView, etSearch, headerIcons)
            if (headerIcons.size >= 2) {
                headerIcons[headerIcons.size - 2].setOnClickListener { bukaPencarianGlobal() }
                headerIcons[headerIcons.size - 1].setOnClickListener { bukaKeranjang() }
            } else if (headerIcons.size == 1) {
                headerIcons[0].setOnClickListener { bukaKeranjang() }
            }
        }
    }

    private fun kumpulkanIkonHeader(view: View, batasBawah: View, hasil: MutableList<ImageView>) {
        if (view == batasBawah) return
        if (view is ImageView && view.id != R.id.ivKatGrid) {
            hasil.add(view)
        } else if (view is ViewGroup && view !is RecyclerView && view !is HorizontalScrollView) {
            for (i in 0 until view.childCount) {
                val child = view.getChildAt(i)
                if (child == batasBawah || (child is ViewGroup && child.findViewById<View>(R.id.etSearchKategori) != null)) {
                    break
                }
                kumpulkanIkonHeader(child, batasBawah, hasil)
            }
        }
    }

    private fun setupTabFilterHorizontal(rootView: View) {
        val hsv = cariHorizontalScrollView(rootView) ?: return
        val containerTab = hsv.getChildAt(0) as? ViewGroup ?: return

        val daftarTabView = mutableListOf<TextView>()
        for (i in 0 until containerTab.childCount) {
            val child = containerTab.getChildAt(i)
            val tv = when (child) {
                is TextView -> child
                is ViewGroup -> cariTextViewPertama(child)
                else -> null
            }
            if (tv != null) {
                daftarTabView.add(tv)
                child.setOnClickListener {
                    filterTabAktif = tv.text.toString().trim()
                    updateTampilanTab(daftarTabView, tv)
                    terapkanFilter()
                }
            }
        }
    }

    private fun updateTampilanTab(semuaTab: List<TextView>, tabTerpilih: TextView) {
        semuaTab.forEach { tv ->
            val targetBg = if (tv.parent is ViewGroup && tv.parent !is LinearLayout) tv.parent as View else tv
            if (tv == tabTerpilih) {
                targetBg.setBackgroundColor(Color.parseColor("#0D47A1"))
                tv.setTextColor(Color.WHITE)
            } else {
                targetBg.setBackgroundColor(Color.WHITE)
                tv.setTextColor(Color.parseColor("#212121"))
            }
        }
    }

    private fun bukaKeranjang() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, KeranjangFragment())
            .addToBackStack(null)
            .commit()
    }

    private fun bukaPencarianGlobal() {
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, PencarianFragment())
            .addToBackStack(null)
            .commit()
    }

    // Pop-up Filter Mandiri (Tanpa butuh file eksternal)
    private fun tampilkanDialogFilter() {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(56, 32, 56, 16)
        }

        val tvLabelUrut = TextView(requireContext()).apply {
            text = "Urutkan Kategori:"
            textSize = 14f
            setTextColor(Color.parseColor("#212121"))
            setPadding(0, 0, 0, 12)
        }

        val radioGroup = RadioGroup(requireContext())
        val rbDefault = RadioButton(requireContext()).apply { text = "Paling Sesuai (Default)"; id = 100 }
        val rbTerbanyak = RadioButton(requireContext()).apply { text = "Jumlah Produk Terbanyak"; id = 101 }
        val rbTersedikit = RadioButton(requireContext()).apply { text = "Jumlah Produk Paling Sedikit"; id = 102 }

        radioGroup.addView(rbDefault)
        radioGroup.addView(rbTerbanyak)
        radioGroup.addView(rbTersedikit)

        when (modeUrut) {
            1 -> rbTerbanyak.isChecked = true
            2 -> rbTersedikit.isChecked = true
            else -> rbDefault.isChecked = true
        }

        val cbPopuler = CheckBox(requireContext()).apply {
            text = "Hanya Kategori Stok Melimpah (> 100 Produk)"
            isChecked = hanyaPopuler
            setPadding(0, 20, 0, 0)
        }

        layout.addView(tvLabelUrut)
        layout.addView(radioGroup)
        layout.addView(cbPopuler)

        AlertDialog.Builder(requireContext())
            .setTitle("Filter & Urutkan Kategori")
            .setView(layout)
            .setPositiveButton("Terapkan") { _, _ ->
                modeUrut = when (radioGroup.checkedRadioButtonId) {
                    101 -> 1
                    102 -> 2
                    else -> 0
                }
                hanyaPopuler = cbPopuler.isChecked
                terapkanFilter()
                Toast.makeText(requireContext(), "Filter diterapkan!", Toast.LENGTH_SHORT).show()
            }
            .setNeutralButton("Reset") { _, _ ->
                modeUrut = 0
                hanyaPopuler = false
                terapkanFilter()
                Toast.makeText(requireContext(), "Filter direset", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun siapkanDataKategori() {
        val daftarNamaKategori = listOf(
            "Semen Portland", "Semen Mortar Instan", "Besi Beton Ulir 8mm", "Besi Beton Ulir 10mm",
            "Besi Beton Ulir 12mm", "Besi Beton Polos 6mm", "Baja Ringan C75", "Baja Ringan C100",
            "Bata Merah Tradisional", "Bata Ringan Hebel", "Paving Block K200", "Paving Block K300",
            "Cat Tembok Interior", "Cat Tembok Eksterior", "Cat Minyak Kayu", "Pelapis Anti Bocor",
            "Keramik Lantai 30x30", "Keramik Lantai 40x40", "Granit 60x60", "Kayu Meranti",
            "Kayu Kamper", "Triplek 4mm", "Triplek 9mm", "Multiplek 12mm",
            "Genteng Beton", "Genteng Metal", "Spandek Gelombang", "Pipa PVC 1/2 inch",
            "Pipa PVC 3/4 inch", "Pipa PVC 1 inch", "Pipa PVC 2 inch", "Kran Air Stainless",
            "Closet Duduk Monoblok", "Wastafel Kaki", "Shower Head", "Bor Listrik Tangan",
            "Gergaji Mesin", "Gerinda Tangan", "Las Listrik Inverter", "Kompresor Angin",
            "Kabel NYM 2x1.5", "Kabel NYM 2x2.5", "Saklar & Stop Kontak", "Lampu LED Bulb",
            "Lampu Downlight", "Paku Beton & Dynabolt", "Baut, Mur & Ring", "Lem & Perekat Konstruksi",
            "Alat Pelindung Diri (APD)", "Perkakas Tangan (Obeng, Palu)"
        )

        semuaKategori.clear()
        for (i in 1..50) {
            val nama = daftarNamaKategori.getOrNull(i - 1) ?: "Kategori Bangunan $i"
            val jumlahProduk = 20 + (i * 7) % 250
            val kelompok = tentukanKelompok(nama)

            semuaKategori.add(
                KategoriGridModel(
                    nama = nama,
                    gambar = android.R.drawable.ic_menu_gallery,
                    jumlah = "$jumlahProduk Produk",
                    jumlahAngka = jumlahProduk,
                    kelompok = kelompok
                )
            )
        }
        kategoriTampil.clear()
        kategoriTampil.addAll(semuaKategori)
    }

    private fun tentukanKelompok(nama: String): String {
        val lower = nama.lowercase()
        return when {
            lower.contains("bor") || lower.contains("gergaji") || lower.contains("gerinda") ||
                    lower.contains("las") || lower.contains("kompresor") || lower.contains("apd") ||
                    lower.contains("perkakas") || lower.contains("paku") || lower.contains("baut") -> "Peralatan"

            lower.contains("pipa") || lower.contains("kran") || lower.contains("closet") ||
                    lower.contains("wastafel") || lower.contains("shower") || lower.contains("kabel") ||
                    lower.contains("saklar") || lower.contains("lampu") -> "Pipa & Listrik"

            else -> "Material Bangunan"
        }
    }

    private fun terapkanFilter() {
        var hasil = semuaKategori.filter { item ->
            val cocokTab = when {
                filterTabAktif.contains("Semua", ignoreCase = true) -> true
                filterTabAktif.contains("Material", ignoreCase = true) -> item.kelompok == "Material Bangunan"
                filterTabAktif.contains("Peralatan", ignoreCase = true) -> item.kelompok == "Peralatan"
                else -> item.kelompok == "Pipa & Listrik" || item.kelompok.contains(filterTabAktif, true)
            }
            val cocokSearch = kataKunciSearch.isEmpty() ||
                    item.nama.contains(kataKunciSearch, ignoreCase = true)
            val cocokPopuler = !hanyaPopuler || item.jumlahAngka > 100

            cocokTab && cocokSearch && cocokPopuler
        }

        hasil = when (modeUrut) {
            1 -> hasil.sortedByDescending { it.jumlahAngka }
            2 -> hasil.sortedBy { it.jumlahAngka }
            else -> hasil
        }

        kategoriTampil.clear()
        kategoriTampil.addAll(hasil)
        adapter.notifyDataSetChanged()
    }

    private fun findViewByPossibleIds(root: View, vararg names: String): View? {
        for (name in names) {
            val resId = resources.getIdentifier(name, "id", requireContext().packageName)
            if (resId != 0) {
                val v = root.findViewById<View>(resId)
                if (v != null) return v
            }
        }
        return null
    }

    private fun cariHorizontalScrollView(view: View): HorizontalScrollView? {
        if (view is HorizontalScrollView) return view
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                val found = cariHorizontalScrollView(view.getChildAt(i))
                if (found != null) return found
            }
        }
        return null
    }

    private fun cariTextViewPertama(view: View): TextView? {
        if (view is TextView) return view
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                val found = cariTextViewPertama(view.getChildAt(i))
                if (found != null) return found
            }
        }
        return null
    }

    data class KategoriGridModel(
        val nama: String,
        val gambar: Int,
        val jumlah: String,
        val jumlahAngka: Int,
        val kelompok: String
    )

    inner class KategoriGridAdapter(
        private val list: List<KategoriGridModel>
    ) : RecyclerView.Adapter<KategoriGridVH>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KategoriGridVH {
            val v = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_kategori_grid, parent, false)
            return KategoriGridVH(v)
        }

        override fun onBindViewHolder(holder: KategoriGridVH, position: Int) {
            holder.bind(list[position])
        }

        override fun getItemCount() = list.size
    }

    inner class KategoriGridVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val ivKat: ImageView = itemView.findViewById(R.id.ivKatGrid)
        private val tvNama: TextView = itemView.findViewById(R.id.tvNamaKatGrid)
        private val tvJumlah: TextView = itemView.findViewById(R.id.tvJumlahKatGrid)
        private val tvLihat: TextView = itemView.findViewById(R.id.tvLihatKatGrid)

        fun bind(data: KategoriGridModel) {
            ivKat.setImageResource(data.gambar)
            tvNama.text = data.nama
            tvJumlah.text = data.jumlah

            val aksiBukaKategori = View.OnClickListener {
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, PencarianFragment())
                    .addToBackStack(null)
                    .commit()
                Toast.makeText(requireContext(), "Menampilkan: ${data.nama}", Toast.LENGTH_SHORT).show()
            }

            itemView.setOnClickListener(aksiBukaKategori)
            tvLihat.setOnClickListener(aksiBukaKategori)
        }
    }
}