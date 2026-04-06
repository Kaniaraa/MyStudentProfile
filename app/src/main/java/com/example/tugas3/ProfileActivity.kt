package com.example.tugas3

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.io.InputStream

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvNama = findViewById<TextView>(R.id.tvResultNama)
        val tvNim = findViewById<TextView>(R.id.tvResultNim)
        val tvMotto = findViewById<TextView>(R.id.tvResultMotto)
        val tvTanggalLahir = findViewById<TextView>(R.id.tvResultTanggalLahir)
        val tvProdi = findViewById<TextView>(R.id.tvResultProdi)
        val tvAngkatan = findViewById<TextView>(R.id.tvResultAngkatan)
        val tvGender = findViewById<TextView>(R.id.tvResultGender)
        val tvAlamat = findViewById<TextView>(R.id.tvResultAlamat)
        val tvHobi = findViewById<TextView>(R.id.tvResultHobi)
        val ivResultProfile = findViewById<ImageView>(R.id.ivResultProfile)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Mengambil data Parcelable
        val user = intent.getParcelableExtra<User>("EXTRA_USER")

        user?.let {
            tvNama.text = it.nama
            tvNim.text = it.nim
            tvMotto.text = "\"${it.motto}\""
            tvTanggalLahir.text = it.tanggalLahir
            tvProdi.text = it.prodi
            tvAngkatan.text = it.angkatan
            tvGender.text = it.gender
            tvAlamat.text = it.alamat
            tvHobi.text = it.hobi
            
            it.imageUri?.let { uriString ->
                try {
                    val uri = Uri.parse(uriString)
                    
                    // Cara paling aman memuat gambar dari URI dengan izin akses:
                    val inputStream: InputStream? = contentResolver.openInputStream(uri)
                    val bitmap = BitmapFactory.decodeStream(inputStream)
                    
                    if (bitmap != null) {
                        ivResultProfile.setImageBitmap(bitmap)
                        ivResultProfile.scaleType = ImageView.ScaleType.CENTER_CROP
                        ivResultProfile.clearColorFilter()
                        ivResultProfile.setPadding(0, 0, 0, 0)
                    }
                    inputStream?.close()
                } catch (e: Exception) {
                    e.printStackTrace()
                    // Jika gagal, biarkan menggunakan icon default
                }
            }
        }

        btnBack.setOnClickListener {
            onBackPressed()
        }
    }
}