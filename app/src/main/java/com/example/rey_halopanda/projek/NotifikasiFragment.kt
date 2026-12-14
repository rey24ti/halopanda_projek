package com.example.rey_halopanda.projek

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.card.MaterialCardView

data class NotifikasiModel(
    val kategori: String,
    val judul: String,
    val pesan: String,
    val waktu: String,
    val ikonRes: Int,
    var sudahDibaca: Boolean = false
)

class NotifikasiFragment : Fragment() {

    private lateinit var rvNotifikasi: RecyclerView
    private var filterAktif = "Semua"

    private val daftarNotifikasi = mutableListOf(
        NotifikasiModel(
            kategori = "Pesanan",
            judul = "Armada Truk Sedang Menuju Lokasi",
            pesan = "Pesanan #HP-202612 (Semen Tiga Roda 20 Sak & Bata Ringan) sedang dalam perjalanan ke lokasi proyek Anda.",
            waktu = "5 menit lalu",
            ikonRes = android.R.drawable.ic_menu_directions,
            sudahDibaca = false
        ),
        NotifikasiModel(
            kategori = "Promo & Grosir",
            judul = "Diskon Spesial Kontraktor s/d 20%!",
            pesan = "Dapatkan potongan harga grosir untuk pembelian Besi Beton SNI & Baja Ringan minimal 50 batang hari ini.",
            waktu = "1 jam lalu",
            ikonRes = android.R.drawable.ic_menu_myplaces,
            sudahDibaca = false
        ),
        NotifikasiModel(
            kategori = "Pesanan",
            judul = "Pembayaran Berhasil Dikonfirmasi",
            pesan = "Pembayaran sebesar Rp 2.450.000 untuk pesanan #HP-202612 telah kami terima. Gudang sedang menyiapkan barang.",
            waktu = "2 jam lalu",
            ikonRes = android.R.drawable.ic_menu_agenda,
            sudahDibaca = false
        ),
        NotifikasiModel(
            kategori = "Info Proyek",
            judul = "Hasil Estimasi RAB Tersimpan",
            pesan = "Perhitungan kebutuhan material dinding seluas 45 m² Anda telah berhasil disimpan ke riwayat kalkulator.",
            waktu = "Kemarin",
            ikonRes = android.R.drawable.ic_menu_edit,
            sudahDibaca = true
        ),
        NotifikasiModel(
            kategori = "Promo & Grosir",
            judul = "Gratis Ongkir Truk Engkel",
            pesan = "Gunakan voucher HALOPROJEK untuk gratis ongkos kirim armada truk dalam radius 15 km dari toko.",
            waktu = "2 hari lalu",
            ikonRes = android.R.drawable.ic_dialog_info,
            sudahDibaca = true
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_notifikasi, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvNotifikasi = view.findViewById(R.id.rvNotifikasi)
        val btnBack = view.findViewById<ImageButton>(R.id.btnBackNotifikasi)
        val tvTandaiDibaca = view.findViewById<TextView>(R.id.tvTandaiDibaca)

        val tabSemua = view.findViewById<TextView>(R.id.tabNotifSemua)
        val tabPesanan = view.findViewById<TextView>(R.id.tabNotifPesanan)
        val tabPromo = view.findViewById<TextView>(R.id.tabNotifPromo)
        val tabInfo = view.findViewById<TextView>(R.id.tabNotifInfo)
        val semuaTab = listOf(tabSemua, tabPesanan, tabPromo, tabInfo)

        rvNotifikasi.layoutManager = LinearLayoutManager(requireContext())

        // Tombol Kembali
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // Tandai Semua Dibaca
        tvTandaiDibaca.setOnClickListener {
            daftarNotifikasi.forEach { it.sudahDibaca = true }
            tampilkanDaftar()
            Toast.makeText(requireContext(), "Semua notifikasi ditandai sudah dibaca", Toast.LENGTH_SHORT).show()
        }

        // Filter Tab
        semuaTab.forEach { tab ->
            tab.setOnClickListener {
                filterAktif = tab.text.toString()
                semuaTab.forEach { item ->
                    if (item == tab) {
                        item.setBackgroundColor(Color.parseColor("#0D47A1"))
                        item.setTextColor(Color.WHITE)
                    } else {
                        item.setBackgroundColor(Color.parseColor("#F5F5F5"))
                        item.setTextColor(Color.parseColor("#424242"))
                    }
                }
                tampilkanDaftar()
            }
        }

        tampilkanDaftar()
    }

    private fun tampilkanDaftar() {
        val hasil = if (filterAktif == "Semua") {
            daftarNotifikasi
        } else {
            daftarNotifikasi.filter { it.kategori.equals(filterAktif, ignoreCase = true) }
        }
        rvNotifikasi.adapter = NotifikasiAdapter(hasil)
    }

    inner class NotifikasiAdapter(private val list: List<NotifikasiModel>) :
        RecyclerView.Adapter<NotifikasiAdapter.NotifViewHolder>() {

        inner class NotifViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val card: MaterialCardView = view.findViewById(R.id.cardNotifikasi)
            val ivIcon: ImageView = view.findViewById(R.id.ivIconNotif)
            val tvKategori: TextView = view.findViewById(R.id.tvKategoriNotif)
            val tvWaktu: TextView = view.findViewById(R.id.tvWaktuNotif)
            val dotBelumDibaca: View = view.findViewById(R.id.dotBelumDibaca)
            val tvJudul: TextView = view.findViewById(R.id.tvJudulNotif)
            val tvPesan: TextView = view.findViewById(R.id.tvPesanNotif)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifViewHolder {
            val v = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_notifikasi, parent, false)
            return NotifViewHolder(v)
        }

        override fun onBindViewHolder(holder: NotifViewHolder, position: Int) {
            val notif = list[position]
            holder.ivIcon.setImageResource(notif.ikonRes)
            holder.tvKategori.text = notif.kategori
            holder.tvWaktu.text = notif.waktu
            holder.tvJudul.text = notif.judul
            holder.tvPesan.text = notif.pesan

            // Ubah warna kartu berdasarkan status sudah dibaca atau belum
            if (notif.sudahDibaca) {
                holder.card.setCardBackgroundColor(Color.WHITE)
                holder.card.strokeColor = Color.parseColor("#E0E0E0")
                holder.dotBelumDibaca.visibility = View.GONE
            } else {
                holder.card.setCardBackgroundColor(Color.parseColor("#E3F2FD"))
                holder.card.strokeColor = Color.parseColor("#BBDEFB")
                holder.dotBelumDibaca.visibility = View.VISIBLE
            }

            // Klik item untuk membaca detail & menandai sudah dibaca
            holder.itemView.setOnClickListener {
                notif.sudahDibaca = true
                notifyItemChanged(position)

                AlertDialog.Builder(requireContext())
                    .setTitle(notif.judul)
                    .setMessage("${notif.pesan}\n\nWaktu: ${notif.waktu}")
                    .setPositiveButton("Tutup", null)
                    .show()
            }
        }

        override fun getItemCount(): Int = list.size
    }
}