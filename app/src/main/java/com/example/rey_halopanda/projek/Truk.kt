package com.example.rey_halopanda.projek

data class Truk(
    val id: String,
    val nama: String,
    val kategori: String, // "Pick Up", "Engkel (CDE)", "Double (CDD)", "Dump Truck"
    val kapasitas: String,
    val dimensiBak: String,
    val tarif: String
)