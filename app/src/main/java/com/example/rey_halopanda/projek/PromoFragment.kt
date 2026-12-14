package com.example.rey_halopanda.projek

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton



class PromoFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_promo, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBackPromo)
        val rvPromo = view.findViewById<RecyclerView>(R.id.rvPromo)

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        val daftarPromo = listOf(
            PromoModel(
                kode = "PANDABANGUN25",
                kategori = "MATERIAL BANGUNAN",
                judul = "Diskon Semen & Baja Ringan s/d 25%",
                deskripsi = "Potongan harga hingga Rp 150.000 untuk pembelian semen, besi, dan baja ringan min. Rp 500.000.",
                berlaku = "s/d 31 Des 2026"
            ),
            PromoModel(
                kode = "TUKANGHEMAT50",
                kategori = "JASA TUKANG",
                judul = "Potongan Jasa Tukang Rp 50.000",
                deskripsi = "Berlaku untuk pemesanan mandor, tukang batu, atau tukang cat minimal sewa 2 hari.",
                berlaku = "s/d 31 Des 2026"
            ),
            PromoModel(
                kode = "TRUKGRATISONGKIR",
                kategori = "SEWA TRUK",
                judul = "Diskon Sewa Armada Truk 20%",
                deskripsi = "Hemat biaya angkut material proyek untuk armada Pickup, Engkel, maupun Dump Truck.",
                berlaku = "s/d 31 Des 2026"
            ),
            PromoModel(
                kode = "CATWARNA15",
                kategori = "CAT & PELAPIS",
                judul = "Cashback & Diskon Cat Tembok 15%",
                deskripsi = "Berlaku untuk semua merek cat interior dan eksterior tanpa minimal transaksi.",
                berlaku = "s/d 31 Des 2026"
            )
        )

        rvPromo.layoutManager = LinearLayoutManager(requireContext())
        rvPromo.adapter = PromoAdapter(daftarPromo)
    }

    inner class PromoAdapter(private val list: List<PromoModel>) :
        RecyclerView.Adapter<PromoAdapter.PromoViewHolder>() {

        private val prefs = requireContext().getSharedPreferences("HALOPANDA_PROMO", Context.MODE_PRIVATE)

        inner class PromoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val tvKategori: TextView = itemView.findViewById(R.id.tvKategoriPromo)
            val tvBerlaku: TextView = itemView.findViewById(R.id.tvBerlakuPromo)
            val tvJudul: TextView = itemView.findViewById(R.id.tvJudulPromo)
            val tvDeskripsi: TextView = itemView.findViewById(R.id.tvDeskripsiPromo)
            val tvKode: TextView = itemView.findViewById(R.id.tvKodePromo)
            val btnKlaim: MaterialButton = itemView.findViewById(R.id.btnKlaimVoucher)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromoViewHolder {
            val v = LayoutInflater.from(parent.context).inflate(R.layout.item_promo, parent, false)
            return PromoViewHolder(v)
        }

        override fun onBindViewHolder(holder: PromoViewHolder, position: Int) {
            val promo = list[position]
            holder.tvKategori.text = promo.kategori
            holder.tvBerlaku.text = promo.berlaku
            holder.tvJudul.text = promo.judul
            holder.tvDeskripsi.text = promo.deskripsi
            holder.tvKode.text = promo.kode

            val sudahDiklaim = prefs.getBoolean(promo.kode, false)
            updateButtonState(holder.btnKlaim, sudahDiklaim)

            holder.btnKlaim.setOnClickListener {
                prefs.edit().putBoolean(promo.kode, true).apply()
                updateButtonState(holder.btnKlaim, true)

                // Salin kode promo ke clipboard HP
                val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Kode Promo HaloPanda", promo.kode)
                clipboard.setPrimaryClip(clip)

                Toast.makeText(
                    requireContext(),
                    "Voucher ${promo.kode} diklaim & disalin!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        private fun updateButtonState(button: MaterialButton, claimed: Boolean) {
            if (claimed) {
                button.text = "Terklaim ✓"
                button.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#2E7D32"))
            } else {
                button.text = "Klaim & Salin"
                button.backgroundTintList = ColorStateList.valueOf(Color.parseColor("#0D47A1"))
            }
        }

        override fun getItemCount(): Int = list.size
    }
}