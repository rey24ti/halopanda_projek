package com.example.rey_halopanda.projek

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.example.rey_halopanda.R
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.button.MaterialButton
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PesananSuksesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_pesanan_sukses, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvOrderId = view.findViewById<TextView>(R.id.tvOrderId)
        val tvNamaPesanan = view.findViewById<TextView>(R.id.tvNamaPesanan)
        val tvMetodeBayar = view.findViewById<TextView>(R.id.tvMetodeBayar)
        val tvWaktuBayar = view.findViewById<TextView>(R.id.tvWaktuBayar)
        val tvTotalBayar = view.findViewById<TextView>(R.id.tvTotalBayar)
        val btnKembaliBeranda = view.findViewById<MaterialButton>(R.id.btnKembaliBeranda)
        val btnLihatPesanan = view.findViewById<MaterialButton>(R.id.btnLihatPesanan)

        // Ambil data yang dikirim dari halaman Pembayaran / Checkout
        val orderId = arguments?.getString("ORDER_ID") ?: "#ORD-${System.currentTimeMillis().toString().takeLast(6)}"
        val namaPesanan = arguments?.getString("NAMA_PESANAN") ?: "Pesanan Material & Jasa"
        val metodeBayar = arguments?.getString("METODE_BAYAR") ?: "Transfer Bank / E-Wallet"
        val totalBayar = arguments?.getString("TOTAL_BAYAR") ?: "Rp 0"

        // Format waktu saat ini secara otomatis
        val formatWaktu = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
        val waktuSekarang = "${formatWaktu.format(Date())} WIB"

        // Tampilkan ke UI
        tvOrderId.text = orderId
        tvNamaPesanan.text = namaPesanan
        tvMetodeBayar.text = metodeBayar
        tvWaktuBayar.text = waktuSekarang
        tvTotalBayar.text = totalBayar

        // Tombol kembali ke halaman Beranda utama
        btnKembaliBeranda.setOnClickListener {
            val activity = requireActivity() as AppCompatActivity
            val bottomNav = activity.findViewById<BottomNavigationView>(R.id.bottomNav)
            bottomNav?.selectedItemId = R.id.nav_home

            parentFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        }

        // Tombol lihat status pesanan -> Buka LacakPesananFragment
        btnLihatPesanan.setOnClickListener {
            val fragmentLacak = LacakPesananFragment.newInstance(
                orderId = orderId,
                namaPesanan = namaPesanan
            )
            val containerId = (requireView().parent as ViewGroup).id
            parentFragmentManager.beginTransaction()
                .replace(containerId, fragmentLacak)
                .addToBackStack(null)
                .commit()
        }
    }

    companion object {
        // Fungsi pembantu untuk mengirim data transaksi dengan rapi
        fun newInstance(
            orderId: String,
            namaPesanan: String,
            metodeBayar: String,
            totalBayar: String
        ): PesananSuksesFragment {
            val fragment = PesananSuksesFragment()
            val bundle = Bundle().apply {
                putString("ORDER_ID", orderId)
                putString("NAMA_PESANAN", namaPesanan)
                putString("METODE_BAYAR", metodeBayar)
                putString("TOTAL_BAYAR", totalBayar)
            }
            fragment.arguments = bundle
            return fragment
        }
    }
}