package com.example.rey_halopanda.projek

data class Tukang(
    val id: String,
    val nama: String,
    val keahlian: String,
    val kategori: String, // "Bangunan", "Listrik", "Pipa / Ledeng", "Cat & Interior"
    val rating: Double,
    val jumlahUlasan: Int,
    val jarakKm: Double,
    val tarifHarian: String
)