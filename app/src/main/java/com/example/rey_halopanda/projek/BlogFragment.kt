package com.example.rey_halopanda.projek

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.ScrollView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

data class ArtikelBlogModel(
    val judul: String,
    val kategori: String,
    val infoPenulis: String,
    val ringkasan: String,
    val isiLengkap: String,
    val gambarResId: Int
)

class BlogFragment : Fragment() {

    private lateinit var rvBlog: RecyclerView
    private var topikAktif = "Semua Topik"
    private var kataKunci = ""

    private val daftarArtikel = listOf(
        ArtikelBlogModel(
            judul = "Cara Memilih Semen PCC vs OPC agar Dinding Tidak Mudah Retak Rambut",
            kategori = "Panduan Material",
            infoPenulis = "Tim Teknik HaloPanda • 4 Menit Baca",
            ringkasan = "Kenali perbedaan karakteristik semen untuk plesteran, acian, dan pengecoran struktur agar bangunan awet puluhan tahun.",
            isiLengkap = """
                Memilih jenis semen yang tepat sangat menentukan kekuatan sekaligus kehalusan hasil akhir bangunan Anda.
                
                1. Semen PCC (Portland Composite Cement)
                Semen PCC memiliki panas hidrasi yang lebih rendah sehingga sangat ideal untuk pekerjaan plesteran, acian dinding, pasangan bata ringan, hingga pengecoran rumah tinggal 1-2 lantai. Keunggulannya adalah adukan lebih pulen dan meminimalkan risiko retak rambut saat kering.
                
                2. Semen OPC (Ordinary Portland Cement)
                Semen OPC dirancang untuk kebutuhan kekuatan awal yang tinggi, seperti pondasi cakar ayam, kolom struktur bangunan bertingkat, jalan beton, dan jembatan.
                
                Tips Praktis di Lapangan:
                • Pastikan menyimpan sak semen di atas palet kayu agar tidak lembap dari lantai.
                • Gunakan takaran air bersih yang pas (jangan terlalu encer) agar mutu beton tidak turun.
            """.trimIndent(),
            gambarResId = R.drawable.banner_promo
        ),
        ArtikelBlogModel(
            judul = "5 Langkah Mengatasi Dinding Lembap & Cat Mengelupas Saat Musim Hujan",
            kategori = "Tips Renovasi",
            infoPenulis = "Arsitek Mitra HaloPanda • 5 Menit Baca",
            ringkasan = "Jangan langsung menimpa dinding lembap dengan cat baru! Ikuti urutan perbaikan lapisan dasar berikut agar tahan lama.",
            isiLengkap = """
                Dinding berjamur dan cat yang menggelembung umumnya disebabkan oleh rembesan air dari sisi luar dinding atau naiknya kelembapan tanah (kapilaritas).
                
                Langkah Perbaikan yang Benar:
                1. Kerok habis lapisan cat lama yang mengelupas menggunakan kape besi hingga terlihat acian aslinya.
                2. Amplas permukaan dinding dan bersihkan dari debu serta jamur menggunakan cairan fungisida atau larutan pemutih.
                3. Keringkan dinding secara alami minimal 1-2 hari sebelum pelapisan.
                4. Oleskan 1 lapis Alkali Resisting Primer (cat dasar penahan lembap).
                5. Lapisi dinding luar (eksterior) dengan cat waterproof elastis 2 kali lapis secara menyilang.
            """.trimIndent(),
            gambarResId = R.drawable.banner_promo
        ),
        ArtikelBlogModel(
            judul = "Rumus Cepat Menghitung Kebutuhan Bata Ringan (Hebel) & Semen Mortar per m²",
            kategori = "Hemat RAB",
            infoPenulis = "Estimator Proyek • 3 Menit Baca",
            ringkasan = "Hindari pemborosan anggaran belanja material dengan menghitung volume dinding bersih sebelum memesan ke toko bangunan.",
            isiLengkap = """
                Menghitung kebutuhan dinding bata ringan jauh lebih presisi dibanding bata merah karena ukurannya yang seragam (60 cm x 20 cm).
                
                Rumus Praktis per 1 Meter Persegi (m²):
                • Bata Ringan (60 x 20 cm): Dibutuhkan tepat 8,33 buah per m². Untuk 1 kubik (m³) ukuran tebal 10 cm, Anda akan mendapatkan sekitar 83 buah atau cukup untuk ± 10 m² dinding.
                • Semen Mortar Perekat (Thinbed): 1 sak ukuran 40 kg cukup untuk memasang ± 10 - 12 m² bata ringan dengan ketebalan spesi 3 mm.
                
                Tips Hemat RAB:
                Selalu tambahkan cadangan (waste) sebesar 3% - 5% untuk potongan sudut dan bukaan pintu/jendela. Anda juga bisa memakai fitur Kalkulator Material di Beranda HaloPanda untuk hitung otomatis!
            """.trimIndent(),
            gambarResId = R.drawable.banner_promo
        ),
        ArtikelBlogModel(
            judul = "Panduan Memilih Ketebalan Baja Ringan Kanal C untuk Rangka Atap Genteng",
            kategori = "Panduan Material",
            infoPenulis = "Struktur & Sipil • 4 Menit Baca",
            ringkasan = "Beda jenis penutup atap, beda pula ketebalan profil baja ringan yang wajib digunakan demi keamanan penghuni rumah.",
            isiLengkap = """
                Kesalahan memilih ketebalan baja ringan dapat menyebabkan rangka atap melendut atau roboh saat diterpa angin kencang.
                
                Standar Ketebalan yang Direkomendasikan:
                • Atap Spandek / Galvalum / Genteng Metal Ringan: Dapat menggunakan Kanal C75 dengan ketebalan minimal 0,65 mm - 0,70 mm (Full SNI).
                • Atap Genteng Beton / Keramik Berat: Wajib menggunakan Kanal C75 dengan ketebalan minimal 0,75 mm Full atau 1,00 mm dengan jarak kuda-kuda maksimal 100 - 120 cm.
                
                Tips Mengecek Keaslian Baja Ringan:
                Periksa cetakan laser (printing) pada batang baja ringan yang mencantumkan merek, standar SNI, serta angka ketebalan asli (BMT/TCT).
            """.trimIndent(),
            gambarResId = R.drawable.banner_promo
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_blog, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBackBlog)
        val etSearch = view.findViewById<EditText>(R.id.etSearchBlog)
        val chipGroup = view.findViewById<ChipGroup>(R.id.chipGroupTopikBlog)
        rvBlog = view.findViewById(R.id.rvBlog)

        rvBlog.layoutManager = LinearLayoutManager(requireContext())

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        chipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = group.findViewById<Chip>(checkedIds[0])
                topikAktif = chip?.text?.toString() ?: "Semua Topik"
                filterArtikel()
            }
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                kataKunci = s?.toString()?.trim() ?: ""
                filterArtikel()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        filterArtikel()
    }

    private fun filterArtikel() {
        val hasil = daftarArtikel.filter { artikel ->
            val cocokTopik = topikAktif.equals("Semua Topik", true) ||
                    artikel.kategori.equals(topikAktif, true)
            val cocokSearch = kataKunci.isEmpty() ||
                    artikel.judul.contains(kataKunci, true) ||
                    artikel.ringkasan.contains(kataKunci, true)
            cocokTopik && cocokSearch
        }

        rvBlog.adapter = BlogAdapter(hasil)
    }

    private fun bukaDetailArtikel(artikel: ArtikelBlogModel) {
        val scrollView = ScrollView(requireContext()).apply {
            setPadding(52, 24, 52, 16)
        }
        val tvIsi = TextView(requireContext()).apply {
            text = "${artikel.infoPenulis}\n\n${artikel.isiLengkap}"
            textSize = 14f
            setLineSpacing(6f, 1.15f)
            setTextColor(android.graphics.Color.parseColor("#212121"))
        }
        scrollView.addView(tvIsi)

        AlertDialog.Builder(requireContext())
            .setTitle(artikel.judul)
            .setView(scrollView)
            .setPositiveButton("Tutup", null)
            .setNeutralButton("Bagikan Tips") { _, _ ->
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, artikel.judul)
                    putExtra(Intent.EXTRA_TEXT, "${artikel.judul}\n\n${artikel.isiLengkap}\n\n— Tips dari Aplikasi HaloPanda")
                }
                startActivity(Intent.createChooser(shareIntent, "Bagikan Tips Bangunan"))
            }
            .show()
    }

    inner class BlogAdapter(private val list: List<ArtikelBlogModel>) :
        RecyclerView.Adapter<BlogAdapter.BlogViewHolder>() {

        inner class BlogViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val ivGambar: ImageView = view.findViewById(R.id.ivGambarBlog)
            val tvKategori: TextView = view.findViewById(R.id.tvKategoriBlog)
            val tvInfo: TextView = view.findViewById(R.id.tvInfoPenulisBlog)
            val tvJudul: TextView = view.findViewById(R.id.tvJudulBlog)
            val tvRingkasan: TextView = view.findViewById(R.id.tvRingkasanBlog)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BlogViewHolder {
            val v = LayoutInflater.from(parent.context).inflate(R.layout.item_blog, parent, false)
            return BlogViewHolder(v)
        }

        override fun onBindViewHolder(holder: BlogViewHolder, position: Int) {
            val artikel = list[position]
            holder.ivGambar.setImageResource(artikel.gambarResId)
            holder.tvKategori.text = artikel.kategori.uppercase()
            holder.tvInfo.text = artikel.infoPenulis
            holder.tvJudul.text = artikel.judul
            holder.tvRingkasan.text = artikel.ringkasan

            holder.itemView.setOnClickListener {
                bukaDetailArtikel(artikel)
            }
        }

        override fun getItemCount(): Int = list.size
    }
}