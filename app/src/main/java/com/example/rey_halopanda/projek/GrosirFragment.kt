package com.example.rey_halopanda.projek

import android.app.AlertDialog
import android.graphics.Paint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton



class GrosirFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_grosir, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBackGrosir)
        val btnAjukanRabUtama = view.findViewById<MaterialButton>(R.id.btnAjukanRabUtama)
        val rvGrosir = view.findViewById<RecyclerView>(R.id.rvGrosir)

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        btnAjukanRabUtama.setOnClickListener {
            tampilkanDialogRab("Pengajuan RAB Proyek Umum")
        }

        val daftarGrosir = listOf(
            GrosirItem(
                nama = "Semen Tiga Roda 50kg (Paket 1 DO)",
                badge = "BEST SELLER PROYEK",
                minOrder = "Min. 50 Sak",
                qtyMinimal = 50,
                spesifikasi = "PCC SNI • Gratis kirim truk engkel langsung ke lokasi proyek",
                hargaGrosirText = "Rp 59.000 / sak",
                hargaSatuanCart = "Rp 59.000",
                hargaEcerText = "Rp 68.000",
                gambarResId = R.drawable.semen_3_rode
            ),
            GrosirItem(
                nama = "Besi Beton Ulir 12mm Full SNI",
                badge = "PARTAI BESAR",
                minOrder = "Min. 100 Batang",
                qtyMinimal = 100,
                spesifikasi = "Panjang 12m • Sertifikat Mill Test tersedia untuk kontraktor",
                hargaGrosirText = "Rp 84.000 / btg",
                hargaSatuanCart = "Rp 84.000",
                hargaEcerText = "Rp 95.000",
                gambarResId = android.R.drawable.ic_menu_gallery
            ),
            GrosirItem(
                nama = "Baja Ringan Kanal C75.75 Galvalum",
                badge = "DISKON KONTRAKTOR",
                minOrder = "Min. 80 Batang",
                qtyMinimal = 80,
                spesifikasi = "Ketebalan 0.75mm Full • Anti karat & garansi struktur",
                hargaGrosirText = "Rp 78.000 / btg",
                hargaSatuanCart = "Rp 78.000",
                hargaEcerText = "Rp 92.000",
                gambarResId = android.R.drawable.ic_menu_gallery
            ),
            GrosirItem(
                nama = "Bata Ringan AAC / Hebel 10cm (1 Kubik)",
                badge = "HARGA PABRIK",
                minOrder = "Min. 12 m³ (1 Truk)",
                qtyMinimal = 12,
                spesifikasi = "Presisi tinggi • Gratis bongkar muat di area proyek",
                hargaGrosirText = "Rp 560.000 / m³",
                hargaSatuanCart = "Rp 560.000",
                hargaEcerText = "Rp 640.000",
                gambarResId = android.R.drawable.ic_menu_gallery
            ),
            GrosirItem(
                nama = "Cat Tembok Dulux Pail 20 Liter",
                badge = "FINISHING PROYEK",
                minOrder = "Min. 5 Pail",
                qtyMinimal = 5,
                spesifikasi = "Daya sebar luas • Tersedia kartu warna lengkap proyek",
                hargaGrosirText = "Rp 1.150.000 / pail",
                hargaSatuanCart = "Rp 1.150.000",
                hargaEcerText = "Rp 1.320.000",
                gambarResId = android.R.drawable.ic_menu_gallery
            )
        )

        rvGrosir.layoutManager = LinearLayoutManager(requireContext())
        rvGrosir.adapter = GrosirAdapter(daftarGrosir)
    }

    private fun tampilkanDialogRab(judulMaterial: String) {
        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 30, 50, 10)
        }

        val etNamaProyek = EditText(requireContext()).apply {
            hint = "Nama Kontraktor / Perusahaan / Proyek"
        }
        val etKebutuhan = EditText(requireContext()).apply {
            hint = "Rincian kebutuhan & estimasi volume"
            setText(judulMaterial)
        }
        val etKontak = EditText(requireContext()).apply {
            hint = "Nomor WhatsApp PIC Proyek"
        }

        layout.addView(etNamaProyek)
        layout.addView(etKebutuhan)
        layout.addView(etKontak)

        AlertDialog.Builder(requireContext())
            .setTitle("Ajukan Penawaran & RAB Proyek")
            .setMessage("Tim sales B2B HaloPanda akan mengirimkan surat penawaran resmi dalam 1x24 jam.")
            .setView(layout)
            .setPositiveButton("Kirim Pengajuan") { _, _ ->
                val proyek = etNamaProyek.text.toString().ifBlank { "Proyek Konstruksi" }
                Toast.makeText(
                    requireContext(),
                    "Pengajuan RAB untuk $proyek terkirim!",
                    Toast.LENGTH_LONG
                ).show()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    inner class GrosirAdapter(private val items: List<GrosirItem>) :
        RecyclerView.Adapter<GrosirAdapter.GrosirViewHolder>() {

        inner class GrosirViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvBadge: TextView = view.findViewById(R.id.tvBadgeGrosir)
            val tvMinOrder: TextView = view.findViewById(R.id.tvMinOrder)
            val tvNama: TextView = view.findViewById(R.id.tvNamaGrosir)
            val tvSpek: TextView = view.findViewById(R.id.tvSpekGrosir)
            val tvHargaGrosir: TextView = view.findViewById(R.id.tvHargaGrosir)
            val tvHargaEcer: TextView = view.findViewById(R.id.tvHargaEcerGrosir)
            val btnTanyaRab: MaterialButton = view.findViewById(R.id.btnTanyaRab)
            val btnBeliGrosir: MaterialButton = view.findViewById(R.id.btnBeliGrosir)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GrosirViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_grosir, parent, false)
            return GrosirViewHolder(view)
        }

        override fun onBindViewHolder(holder: GrosirViewHolder, position: Int) {
            val item = items[position]
            holder.tvBadge.text = item.badge
            holder.tvMinOrder.text = item.minOrder
            holder.tvNama.text = item.nama
            holder.tvSpek.text = item.spesifikasi
            holder.tvHargaGrosir.text = item.hargaGrosirText
            holder.tvHargaEcer.text = item.hargaEcerText
            holder.tvHargaEcer.paintFlags = holder.tvHargaEcer.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG

            holder.btnTanyaRab.setOnClickListener {
                tampilkanDialogRab("${item.nama} (${item.minOrder})")
            }

            holder.btnBeliGrosir.setOnClickListener {
                val produkGrosir = ProdukModel(
                    nama = "${item.nama} [Grosir ${item.qtyMinimal}x]",
                    harga = item.hargaSatuanCart,
                    gambarResId = item.gambarResId
                )
                repeat(item.qtyMinimal) {
                    CartManager.tambahKeKeranjang(produkGrosir)
                }
                Toast.makeText(
                    requireContext(),
                    "${item.qtyMinimal} unit ${item.nama} masuk keranjang!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        override fun getItemCount(): Int = items.size
    }
}