package com.example.rey_halopanda.projek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R
import com.google.android.material.button.MaterialButton

class TrukAdapter(
    private var listTruk: List<Truk>,
    private val onSewaClick: (Truk) -> Unit
) : RecyclerView.Adapter<TrukAdapter.TrukViewHolder>() {

    inner class TrukViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaTruk)
        val tvKapasitas: TextView = itemView.findViewById(R.id.tvKapasitasTruk)
        val tvDimensi: TextView = itemView.findViewById(R.id.tvDimensiBak)
        val tvTarif: TextView = itemView.findViewById(R.id.tvTarifTruk)
        val btnSewa: MaterialButton = itemView.findViewById(R.id.btnSewaTruk)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrukViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_truk, parent, false)
        return TrukViewHolder(view)
    }

    override fun onBindViewHolder(holder: TrukViewHolder, position: Int) {
        val truk = listTruk[position]
        holder.tvNama.text = truk.nama
        holder.tvKapasitas.text = truk.kapasitas
        holder.tvDimensi.text = truk.dimensiBak
        holder.tvTarif.text = truk.tarif

        holder.btnSewa.setOnClickListener {
            onSewaClick(truk)
        }
    }

    override fun getItemCount(): Int = listTruk.size

    fun updateData(newList: List<Truk>) {
        listTruk = newList
        notifyDataSetChanged()
    }
}