package com.example.resepayamrumahan

/**
 * Model data untuk menyimpan informasi satu resep ayam.
 * data class membantu pembuatan getter, setter, equals(), dan toString() secara otomatis.
 */
data class Resep(
    val id: Int,
    val nama: String,
    val deskripsi: String,
    val bahan: List<String>,
    val langkah: List<String>,
    // Resource ID dari gambar resep (misal: R.drawable.ayam_goreng)
    val gambarResId: Int 
)