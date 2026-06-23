package com.example.resepayamrumahan

import com.example.resepayamrumahan.R

object DataResep {

    val daftarResep: List<Resep> = listOf(
        Resep(
            id = 1,
            nama = "Ayam Goreng Bumbu Kuning",
            deskripsi = "Ayam goreng klasik Indonesia dengan bumbu kunyit, lengkuas, dan rempah yang meresap sempurna.",
            bahan = listOf( // <--- PERHATIKAN FORMAT LIST DI SINI
                "1 kg ayam potong",
                "2 sdm air asam jawa",
                "1 ruas kunyit",
                "3 siung bawang putih",
                "Garam dan penyedap rasa"
            ),
            langkah = listOf( // <--- PERHATIKAN FORMAT LIST DI SINI
                "Haluskan semua bumbu hingga merata.",
                "Lumuri ayam dengan bumbu halus dan air asam jawa. Diamkan minimal 30 menit.",
                "Rebus ayam dalam panci bersama sisa bumbu hingga air menyusut (proses ungkep).",
                "Goreng ayam dalam minyak panas dengan api sedang hingga kecoklatan dan matang."
            ),
            gambarResId = R.drawable.logo_ayam
        ),
        Resep(
            id = 2,
            nama = "Opor Ayam Kuah Putih",
            deskripsi = "Hidangan khas Lebaran dengan kuah santan kental, gurih, dan kaya akan rempah aromatik.",
            bahan = listOf(
                "1 ekor ayam utuh",
                "500 ml santan kental",
                "2 lembar daun salam",
                "1 batang serai",
                "Bumbu halus (bawang merah, bawang putih, ketumbar)"
            ),
            langkah = listOf(
                "Tumis bumbu halus, daun salam, dan serai hingga harum.",
                "Masukkan potongan ayam, masak sebentar hingga ayam berubah warna.",
                "Tuang santan, didihkan sambil terus diaduk agar santan tidak pecah.",
                "Masak dengan api kecil hingga ayam matang dan kuah mengental."
            ),
            gambarResId = R.drawable.logo_ayam
        )
    )
}