package com.example.rey_halopanda.projek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton

class WishlistAdapter(
    private val items: MutableList<WishlistItem>,
    private val onDeleteClick: (WishlistItem, Int) -> Unit,
    private val onOrderClick: (WishlistItem) -> Unit
) : RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder>() {

    inner class WishlistViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvKategori: TextView = view.findViewById(R.id.tvKategoriWishlist)
        val tvNama: TextView = view.findViewById(R.id.tvNamaWishlist)
        val tvInfo: TextView = view.findViewById(R.id.tvInfoWishlist)
        val tvHarga: TextView = view.findViewById(R.id.tvHargaWishlist)
        val btnHapus: ImageButton = view.findViewById(R.id.btnHapusWishlist)
        val btnPesan: MaterialButton = view.findViewById(R.id.btnPesanWishlist)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WishlistViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wishlist, parent, false)
        return WishlistViewHolder(view)
    }

    override fun onBindViewHolder(holder: WishlistViewHolder, position: Int) {
        val item = items[position]
        holder.tvKategori.text = item.kategori
        holder.tvNama.text = item.nama
        holder.tvInfo.text = item.lokasiOrSatuan
        holder.tvHarga.text = item.harga

        holder.btnHapus.setOnClickListener {
            val currentPos = holder.adapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                onDeleteClick(item, currentPos)
            }
        }

        holder.btnPesan.setOnClickListener {
            onOrderClick(item)
        }
    }

    override fun getItemCount(): Int = items.size
}