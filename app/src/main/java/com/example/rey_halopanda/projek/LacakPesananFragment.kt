package com.example.rey_halopanda.projek

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton

class LacakPesananFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_lacak_pesanan, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBack)
        val tvLacakOrderId = view.findViewById<TextView>(R.id.tvLacakOrderId)
        val tvBadgeStatus = view.findViewById<TextView>(R.id.tvBadgeStatus)
        val tvLacakNamaPesanan = view.findViewById<TextView>(R.id.tvLacakNamaPesanan)
        val tvEstimasiTiba = view.findViewById<TextView>(R.id.tvEstimasiTiba)
        val btnHubungiDriver = view.findViewById<ImageButton>(R.id.btnHubungiDriver)
        val btnKonfirmasiTerima = view.findViewById<MaterialButton>(R.id.btnKonfirmasiTerima)

        // Komponen Step 4
        val lineStep3 = view.findViewById<View>(R.id.lineStep3)
        val dotStep4 = view.findViewById<View>(R.id.dotStep4)
        val tvTitleStep4 = view.findViewById<TextView>(R.id.tvTitleStep4)
        val tvDescStep4 = view.findViewById<TextView>(R.id.tvDescStep4)

        // Terima data dari PesananSuksesFragment
        val orderId = arguments?.getString("ORDER_ID") ?: "#ORD-884210"
        val namaPesanan = arguments?.getString("NAMA_PESANAN") ?: "Pesanan Material Konstruksi"

        tvLacakOrderId.text = "ID: $orderId"
        tvLacakNamaPesanan.text = namaPesanan

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // Tombol Telepon Driver
        btnHubungiDriver.setOnClickListener {
            val intentDial = Intent(Intent.ACTION_DIAL, Uri.parse("tel:081234567890"))
            startActivity(intentDial)
        }

        // Tombol Konfirmasi Pesanan Diterima -> Update Timeline ke Selesai
        btnKonfirmasiTerima.setOnClickListener {
            tvBadgeStatus.text = "Pesanan Selesai"
            tvBadgeStatus.setTextColor(Color.parseColor("#2E7D32"))
            tvEstimasiTiba.text = "Status: Barang telah diterima di lokasi proyek"

            lineStep3.setBackgroundColor(Color.parseColor("#0D47A1"))
            dotStep4.background = ContextCompat.getDrawable(requireContext(), R.drawable.bg_dot_active)
            tvTitleStep4.setTextColor(Color.parseColor("#2E7D32"))
            tvDescStep4.text = "Terima kasih telah berbelanja di HaloPanda!"
            tvDescStep4.setTextColor(Color.parseColor("#1C1B1F"))

            btnKonfirmasiTerima.isEnabled = false
            btnKonfirmasiTerima.text = "Pesanan Selesai"
            btnKonfirmasiTerima.setBackgroundColor(Color.parseColor("#2E7D32"))

            Toast.makeText(requireContext(), "Pesanan $orderId dikonfirmasi selesai!", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        fun newInstance(orderId: String, namaPesanan: String): LacakPesananFragment {
            val fragment = LacakPesananFragment()
            val bundle = Bundle().apply {
                putString("ORDER_ID", orderId)
                putString("NAMA_PESANAN", namaPesanan)
            }
            fragment.arguments = bundle
            return fragment
        }
    }
}