package com.example.rey_halopanda.projek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton

class TukangAdapter(
    private var listTukang: List<Tukang>,
    private val onPilihClick: (Tukang) -> Unit
) : RecyclerView.Adapter<TukangAdapter.TukangViewHolder>() {

    inner class TukangViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaTukang)
        val tvKeahlian: TextView = itemView.findViewById(R.id.tvKeahlian)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        val tvJarak: TextView = itemView.findViewById(R.id.tvJarak)
        val tvTarif: TextView = itemView.findViewById(R.id.tvTarif)
        val btnPilih: MaterialButton = itemView.findViewById(R.id.btnPilihTukang)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TukangViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tukang, parent, false)
        return TukangViewHolder(view)
    }

    override fun onBindViewHolder(holder: TukangViewHolder, position: Int) {
        val tukang = listTukang[position]
        holder.tvNama.text = tukang.nama
        holder.tvKeahlian.text = tukang.keahlian
        holder.tvRating.text = "${tukang.rating} (${tukang.jumlahUlasan} ulasan)"
        holder.tvJarak.text = "• ${tukang.jarakKm} km"
        holder.tvTarif.text = tukang.tarifHarian

        holder.btnPilih.setOnClickListener {
            onPilihClick(tukang)
        }
    }

    override fun getItemCount(): Int = listTukang.size

    fun updateData(newList: List<Tukang>) {
        listTukang = newList
        notifyDataSetChanged()
    }
}