package com.example.resepayamrumahan

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.util.*

class SplashActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var tvGreeting: TextView

    companion object {
        const val LOCATION_PERMISSION_REQUEST_CODE = 1001
        const val SPLASH_DELAY_MS = 4000L // Tunda 4 detik untuk Splash Screen
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        tvGreeting = findViewById(R.id.tv_greeting)
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        checkLocationPermission()
    }

    private fun checkLocationPermission() {
        // Cek apakah izin sudah diberikan
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            // Izin sudah ada, lanjutkan ambil lokasi
            getLocation()
        } else {
            // Minta izin
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE
            )
            // Walaupun user menolak, kita tetap lanjutkan ke Main Activity setelah delay
            startHomeActivityDelayed(SPLASH_DELAY_MS)
        }
    }

    private fun getLocation() {
        // Double check izin (wajib)
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Izin hilang saat dieksekusi, gunakan default
            displayDefaultGreeting()
            return
        }

        // Ambil lokasi terakhir yang diketahui
        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                // Lokasi berhasil didapatkan
                getCountryAndDisplayGreeting(location.latitude, location.longitude)
            } else {
                // Lokasi tidak tersedia
                displayDefaultGreeting()
            }
        }.addOnFailureListener {
            // Gagal mendapatkan lokasi (misalnya GPS mati)
            displayDefaultGreeting()
        }
        
        // Mulai timer agar splash screen tetap tampil selama 4 detik
        // meskipun proses lokasi cepat
        startHomeActivityDelayed(SPLASH_DELAY_MS)
    }

    private fun getCountryAndDisplayGreeting(lat: Double, lon: Double) {
        val geocoder = Geocoder(this, Locale.getDefault())
        try {
            // Mengubah koordinat menjadi alamat
            val addresses = geocoder.getFromLocation(lat, lon, 1)
            if (addresses != null && addresses.isNotEmpty()) {
                val countryName = addresses[0].countryName ?: "Negara Tidak Dikenal"
                val countryCode = addresses[0].countryCode ?: ""

                // Logika Pesan Sambutan dan Bendera
                val greetingText = when (countryCode.uppercase(Locale.ROOT)) {
                    "ID" -> "Selamat Datang di Resep Ayam! 🇮🇩" // Indonesia
                    "MY" -> "Selamat Datang di Resep Ayam! 🇲🇾" // Malaysia
                    "SG" -> "Hello, Welcome to Chicken Recipes! 🇸🇬" // Singapura
                    // Tambahkan negara lain sesuai kebutuhan Anda
                    else -> "Hello dari $countryName! 👋"
                }
                // Update UI di main thread
                Handler(Looper.getMainLooper()).post {
                    tvGreeting.text = greetingText
                }

            } else {
                displayDefaultGreeting()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            displayDefaultGreeting()
        }
    }

    private fun displayDefaultGreeting() {
        // Update UI di main thread
        Handler(Looper.getMainLooper()).post {
            tvGreeting.text = "Selamat Datang di Resep Ayam Rumahan! 🍗"
        }
    }

    private fun startHomeActivityDelayed(delay: Long) {
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Tutup SplashActivity agar tidak bisa kembali
        }, delay)
    }

    // Handle hasil permintaan izin
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Izin diberikan, panggil getLocation lagi
                getLocation()
            } else {
                // Izin ditolak, tampilkan default greeting
                displayDefaultGreeting()
            }
        }
    }
}