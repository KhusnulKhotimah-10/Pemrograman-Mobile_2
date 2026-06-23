// ... (Bagian import)

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memuat layout activity_main.xml
        setContentView(R.layout.activity_main) 

        // Mengambil data dan menampilkan status
        val daftarResep = DataResep.daftarResep
        val totalResep = daftarResep.size

        // Pastikan R.id.tv_status ada di activity_main.xml
        val tvStatus = findViewById<TextView>(R.id.tv_status) 
        
        tvStatus.text = "Berhasil Memuat Data! Ditemukan $totalResep Resep Ayam Rumahan. \n\n" +
                        "Resep Pertama: ${daftarResep[0].nama}"
    }
}