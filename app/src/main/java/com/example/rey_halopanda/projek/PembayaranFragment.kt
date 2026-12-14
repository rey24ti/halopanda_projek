package com.example.rey_halopanda.projek

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.rey_halopanda.R
import com.example.rey_halopanda.databinding.FragmentPembayaranBinding
import com.google.zxing.BarcodeFormat
import com.google.zxing.qrcode.QRCodeWriter

class PembayaranFragment : Fragment() {

    private var _binding: FragmentPembayaranBinding? = null
    private val binding get() = _binding!!
    private var totalTagihan: String = "Rp 0"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPembayaranBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Terima Total Tagihan dari CheckoutFragment
        totalTagihan = arguments?.getString("EXTRA_TOTAL_TAGIHAN") ?: "Rp 0"
        binding.tvTotalTagihan.text = totalTagihan

        // Tombol Back
        binding.btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // Logika Switch Metode Pembayaran
        binding.rgMetodeBayar.setOnCheckedChangeListener { _, checkedId ->
            binding.layoutVA.visibility = View.GONE
            binding.layoutQRIS.visibility = View.GONE
            binding.layoutCOD.visibility = View.GONE
            binding.layoutTempo.visibility = View.GONE
            binding.layoutManual.visibility = View.GONE

            when (checkedId) {
                binding.rbVA.id -> {
                    binding.layoutVA.visibility = View.VISIBLE
                    binding.btnKonfirmasiBayar.text = "Konfirmasi Pembayaran VA"
                }
                binding.rbQRIS.id -> {
                    binding.layoutQRIS.visibility = View.VISIBLE
                    binding.btnKonfirmasiBayar.text = "Cek Status QRIS"
                    generateQrisCode(totalTagihan)
                }
                binding.rbCOD.id -> {
                    binding.layoutCOD.visibility = View.VISIBLE
                    binding.btnKonfirmasiBayar.text = "Buat Pesanan COD"
                }
                binding.rbTempo.id -> {
                    binding.layoutTempo.visibility = View.VISIBLE
                    binding.btnKonfirmasiBayar.text = "Gunakan Limit Tempo"
                }
                binding.rbManual.id -> {
                    binding.layoutManual.visibility = View.VISIBLE
                    binding.btnKonfirmasiBayar.text = "Saya Sudah Transfer"
                }
            }
        }

        // Tombol Copy VA
        binding.btnCopyVA.setOnClickListener {
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Nomor VA", binding.tvNomorVA.text)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(requireContext(), "Nomor VA berhasil disalin!", Toast.LENGTH_SHORT).show()
        }

        // Tombol Konfirmasi Bayar -> Pindah ke PesananSuksesFragment
        binding.btnKonfirmasiBayar.setOnClickListener {
            val checkedId = binding.rgMetodeBayar.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(requireContext(), "Pilih metode pembayaran terlebih dahulu", Toast.LENGTH_SHORT).show()
            } else {
                val namaMetode = when (checkedId) {
                    binding.rbVA.id -> "Transfer Virtual Account"
                    binding.rbQRIS.id -> "QRIS Instan"
                    binding.rbCOD.id -> "Bayar di Tempat (COD)"
                    binding.rbTempo.id -> "Limit Tempo Proyek"
                    binding.rbManual.id -> "Transfer Bank Manual"
                    else -> "Pembayaran Online"
                }
                bukaHalamanSukses(namaMetode)
            }
        }
    }

    private fun bukaHalamanSukses(metodeBayar: String) {
        // Hitung jumlah item di keranjang sebelum dikosongkan
        val jumlahItem = CartManager.daftarKeranjang.size
        val ringkasanPesanan = if (jumlahItem > 0) {
            "Pesanan Material ($jumlahItem Item)"
        } else {
            "Pesanan Material Konstruksi"
        }

        // Kosongkan keranjang karena transaksi selesai
        CartManager.daftarKeranjang.clear()

        // Siapkan PesananSuksesFragment dengan data transaksi
        val fragmentSukses = PesananSuksesFragment.newInstance(
            orderId = "#ORD-${System.currentTimeMillis().toString().takeLast(6)}",
            namaPesanan = ringkasanPesanan,
            metodeBayar = metodeBayar,
            totalBayar = totalTagihan
        )

        // Pindah ke PesananSuksesFragment
        val containerId = (requireView().parent as ViewGroup).id
        parentFragmentManager.beginTransaction()
            .replace(containerId, fragmentSukses)
            .commit()
    }

    private fun generateQrisCode(totalTagihan: String) {
        try {
            val qrisData = "HALOPANDA-QRIS-${System.currentTimeMillis()}-$totalTagihan"
            val writer = QRCodeWriter()
            val bitMatrix = writer.encode(qrisData, BarcodeFormat.QR_CODE, 500, 500)
            val width = bitMatrix.width
            val height = bitMatrix.height
            val bmp = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565)
            for (x in 0 until width) {
                for (y in 0 until height) {
                    bmp.setPixel(x, y, if (bitMatrix.get(x, y)) Color.BLACK else Color.WHITE)
                }
            }
            binding.ivQrCode.setImageBitmap(bmp)
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Gagal membuat QRIS: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}