package com.example.rey_halopanda.projek

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class WishlistItem(
    val id: String,
    val nama: String,
    val kategori: String,
    val harga: String,
    val lokasiOrSatuan: String
)

object WishlistManager {
    private const val PREF_NAME = "HALOPANDA_WISHLIST_PREF"
    private const val KEY_ITEMS = "wishlist_items"

    fun getWishlist(context: Context): MutableList<WishlistItem> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val jsonString = prefs.getString(KEY_ITEMS, null) ?: return getDefaultDummyData()
        val list = mutableListOf<WishlistItem>()
        try {
            val jsonArray = JSONArray(jsonString)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                list.add(
                    WishlistItem(
                        id = obj.getString("id"),
                        nama = obj.getString("nama"),
                        kategori = obj.getString("kategori"),
                        harga = obj.getString("harga"),
                        lokasiOrSatuan = obj.getString("lokasiOrSatuan")
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return list
    }

    private fun saveWishlist(context: Context, list: List<WishlistItem>) {
        val jsonArray = JSONArray()
        list.forEach { item ->
            val obj = JSONObject().apply {
                put("id", item.id)
                put("nama", item.nama)
                put("kategori", item.kategori)
                put("harga", item.harga)
                put("lokasiOrSatuan", item.lokasiOrSatuan)
            }
            jsonArray.put(obj)
        }
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_ITEMS, jsonArray.toString()).apply()
    }

    fun toggleWishlist(context: Context, item: WishlistItem): Boolean {
        val currentList = getWishlist(context)
        val existingIndex = currentList.indexOfFirst { it.id == item.id }
        return if (existingIndex != -1) {
            currentList.removeAt(existingIndex)
            saveWishlist(context, currentList)
            false // Dihapus dari favorit
        } else {
            currentList.add(0, item)
            saveWishlist(context, currentList)
            true // Ditambahkan ke favorit
        }
    }

    fun removeItem(context: Context, id: String) {
        val currentList = getWishlist(context)
        currentList.removeAll { it.id == id }
        saveWishlist(context, currentList)
    }

    fun isFavorite(context: Context, id: String): Boolean {
        return getWishlist(context).any { it.id == id }
    }

    // Data awal contoh agar halaman tidak kosong saat pertama dibuka
    private fun getDefaultDummyData(): MutableList<WishlistItem> {
        return mutableListOf(
            WishlistItem("MAT-01", "Semen Tiga Roda 50 Kg", "Material Bangunan", "Rp 68.000", "Per Sak • Stok Tersedia"),
            WishlistItem("MAT-02", "Baja Ringan Kanal C75", "Rangka & Atap", "Rp 92.000", "Per Batang (6m) • Diskon 25%"),
            WishlistItem("TKG-01", "Pak Hendra (Mandor & Tukang Batu)", "Jasa Tukang", "Rp 180.000", "Per Hari • Rating 4.9 ★")
        )
    }
}