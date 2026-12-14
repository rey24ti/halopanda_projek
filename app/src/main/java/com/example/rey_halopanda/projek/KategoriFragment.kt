package com.example.rey_halopanda.projek

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton

data class ProdukKategoriModel(
    val nama: String,
    val kategori: String,
    val harga: Int,
    val hargaText: String,
    val imageUrl: String
)

class KategoriFragment : Fragment() {

    private lateinit var rvKategoriGrid: RecyclerView
    private var kategoriAktif = "Semua Kategori"
    private var kataKunci = ""

    private val daftarProduk = listOf(
        // Material Bangunan
        ProdukKategoriModel("Semen Tiga Roda PCC 50 Kg", "Material Bangunan", 68000, "Rp 68.000", "https://images.unsplash.com/photo-1518709268805-4e9042af9f23?w=500"),
        ProdukKategoriModel("Bata Ringan Hebel 10cm (1 m³)", "Material Bangunan", 620000, "Rp 620.000", "https://images.unsplash.com/photo-1590074072786-a66914d668f1?w=500"),
        ProdukKategoriModel("Besi Beton Ulir 10mm SNI (12m)", "Material Bangunan", 78000, "Rp 78.000", "https://images.unsplash.com/photo-1535813547-99c456a41d4a?w=500"),
        ProdukKategoriModel("Baja Ringan Kanal C75 0.75mm", "Material Bangunan", 92000, "Rp 92.000", "https://images.unsplash.com/photo-1504307651254-35680f356dfd?w=500"),
        ProdukKategoriModel("Pasir Cuci Bangka (1 Kijang)", "Material Bangunan", 380000, "Rp 380.000", "https://images.unsplash.com/photo-1589939705384-5185137a7f0f?w=500"),
        ProdukKategoriModel("Batu Split Cor Beton (1 m³)", "Material Bangunan", 310000, "Rp 310.000", "https://images.unsplash.com/photo-1525909002-1b05e0c869d8?w=500"),
        ProdukKategoriModel("Semen Mortar Perekat Bata 40 Kg", "Material Bangunan", 95000, "Rp 95.000", "https://images.unsplash.com/photo-1581094288338-2314dddb7ece?w=500"),
        ProdukKategoriModel("Pipa PVC Rucika AW 3 Inch (4m)", "Material Bangunan", 145000, "Rp 145.000", "https://images.unsplash.com/photo-1542013936693-884638332954?w=500"),

        // Peralatan & Perkakas
        ProdukKategoriModel("Bor Listrik Tembok Impact 13mm", "Peralatan & Perkakas", 485000, "Rp 485.000", "https://images.unsplash.com/photo-1504148455328-c376907d081c?w=500"),
        ProdukKategoriModel("Mesin Gerinda Tangan 4 Inch", "Peralatan & Perkakas", 325000, "Rp 325.000", "https://images.unsplash.com/photo-1572981779307-38b8cabb2407?w=500"),
        ProdukKategoriModel("Set Kunci Pas Ring 14 Pcs Chrome", "Peralatan & Perkakas", 240000, "Rp 240.000", "https://images.unsplash.com/photo-1586864387967-d02ef85d93e8?w=500"),
        ProdukKategoriModel("Palu Kambing Gagang Fiber 16oz", "Peralatan & Perkakas", 65000, "Rp 65.000", "https://images.unsplash.com/photo-1586864387789-628af9feed72?w=500"),
        ProdukKategoriModel("Meteran Tukang Karet 7.5 Meter", "Peralatan & Perkakas", 38000, "Rp 38.000", "https://images.unsplash.com/photo-1581147036324-c17ac41dfa6c?w=500"),
        ProdukKategoriModel("Waterpass Magnet Aluminium 60cm", "Peralatan & Perkakas", 85000, "Rp 85.000", "https://images.unsplash.com/photo-1530124566582-a618bc2615dc?w=500"),

        // Finishing
        ProdukKategoriModel("Cat Tembok Dulux Catylac 5 Kg", "Finishing", 165000, "Rp 165.000", "https://images.unsplash.com/photo-1562259949-e8e7689d7828?w=500"),
        ProdukKategoriModel("Cat Anti Bocor Aquaproof 4 Kg", "Finishing", 215000, "Rp 215.000", "https://images.unsplash.com/photo-1589939705384-5185137a7f0f?w=500"),
        ProdukKategoriModel("Keramik Lantai Granit 60x60cm (Dus)", "Finishing", 158000, "Rp 158.000", "https://images.unsplash.com/photo-1615873968403-89e068629265?w=500"),
        ProdukKategoriModel("Kloset Duduk Monoblok Siram", "Finishing", 1250000, "Rp 1.250.000", "https://images.unsplash.com/photo-1584622650111-993a426fbf0a?w=500"),
        ProdukKategoriModel("Kran Air Wastafel Stainless 304", "Finishing", 135000, "Rp 135.000", "https://images.unsplash.com/photo-1585704032915-c3400ca199e7?w=500"),
        ProdukKategoriModel("Lampu Downlight LED Panel 12W", "Finishing", 42000, "Rp 42.000", "https://images.unsplash.com/photo-1565814329452-e1efa11c5b89?w=500")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_kategori, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvKategoriGrid = view.findViewById(R.id.rvKategoriGrid)
        val etSearch = view.findViewById<EditText>(R.id.etSearchKategori)
        val ivSearchHeader = view.findViewById<ImageView>(R.id.ivSearchHeaderKategori)
        val ivCartHeader = view.findViewById<ImageView>(R.id.ivCartHeaderKategori)
        val btnMintaPenawaran = view.findViewById<MaterialButton>(R.id.btnMintaPenawaran)

        val tabSemua = view.findViewById<TextView>(R.id.tabSemuaKategori)
        val tabMaterial = view.findViewById<TextView>(R.id.tabMaterialBangunan)
        val tabPeralatan = view.findViewById<TextView>(R.id.tabPeralatanPerkakas)
        val tabFinishing = view.findViewById<TextView>(R.id.tabFinishing)

        val daftarTab = listOf(tabSemua, tabMaterial, tabPeralatan, tabFinishing)

        rvKategoriGrid.layoutManager = GridLayoutManager(requireContext(), 2)

        // Klik tab kategori
        daftarTab.forEach { tab ->
            tab.setOnClickListener {
                kategoriAktif = tab.text.toString()
                updateTampilanTab(daftarTab, tab)
                filterProduk()
            }
        }

        // Pencarian real-time
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                kataKunci = s?.toString()?.trim() ?: ""
                filterProduk()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Ikon Search Header
        ivSearchHeader.setOnClickListener {
            etSearch.requestFocus()
        }

        // Ikon Keranjang Header -> Buka KeranjangFragment
        ivCartHeader.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, KeranjangFragment())
                .addToBackStack(null)
                .commit()
        }

        // Tombol Minta Penawaran Proyek
        btnMintaPenawaran.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Pengadaan Skala Proyek")
                .setMessage("Tim Grosir & Kontraktor HaloPanda siap membantu menyiapkan penawaran harga khusus untuk kebutuhan RAB proyek Anda.")
                .setPositiveButton("Hubungi Tim Proyek") { _, _ ->
                    Toast.makeText(requireContext(), "Permintaan penawaran diteruskan ke Tim Grosir HaloPanda!", Toast.LENGTH_LONG).show()
                }
                .setNegativeButton("Tutup", null)
                .show()
        }

        filterProduk()
    }

    private fun updateTampilanTab(semuaTab: List<TextView>, tabDipilih: TextView) {
        semuaTab.forEach { tab ->
            if (tab == tabDipilih) {
                tab.setBackgroundColor(Color.parseColor("#0D47A1"))
                tab.setTextColor(Color.WHITE)
            } else {
                tab.setBackgroundColor(Color.WHITE)
                tab.setTextColor(Color.parseColor("#424242"))
            }
        }
    }

    private fun filterProduk() {
        val hasil = daftarProduk.filter { item ->
            val cocokKategori = kategoriAktif.equals("Semua Kategori", true) ||
                    item.kategori.equals(kategoriAktif, true)
            val cocokSearch = kataKunci.isEmpty() ||
                    item.nama.contains(kataKunci, true) ||
                    item.kategori.contains(kataKunci, true)
            cocokKategori && cocokSearch
        }
        rvKategoriGrid.adapter = ProdukKategoriAdapter(hasil)
    }

    inner class ProdukKategoriAdapter(private val list: List<ProdukKategoriModel>) :
        RecyclerView.Adapter<ProdukKategoriAdapter.ProdukViewHolder>() {

        inner class ProdukViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val ivGambar: ImageView = view.findViewById(R.id.ivGambarProdukKategori)
            val tvBadge: TextView = view.findViewById(R.id.tvBadgeKategoriItem)
            val tvNama: TextView = view.findViewById(R.id.tvNamaProdukKategori)
            val tvHarga: TextView = view.findViewById(R.id.tvHargaProdukKategori)
            val btnTambah: MaterialButton = view.findViewById(R.id.btnTambahKeranjangKategori)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdukViewHolder {
            val v = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_kategori_grid, parent, false)
            return ProdukViewHolder(v)
        }

        override fun onBindViewHolder(holder: ProdukViewHolder, position: Int) {
            val produk = list[position]
            holder.tvBadge.text = produk.kategori
            holder.tvNama.text = produk.nama
            holder.tvHarga.text = produk.hargaText

            // Memuat gambar produk menggunakan Glide
            Glide.with(holder.itemView.context)
                .load(produk.imageUrl)
                .placeholder(R.drawable.banner_promo)
                .error(R.drawable.banner_promo)
                .centerCrop()
                .into(holder.ivGambar)

            holder.btnTambah.setOnClickListener {
                Toast.makeText(
                    requireContext(),
                    "${produk.nama} ditambahkan ke keranjang",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        override fun getItemCount(): Int = list.size
    }
}