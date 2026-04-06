package com.example.tugas3

import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.util.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View
        val etNama = findViewById<TextInputEditText>(R.id.etNama)
        val etNim = findViewById<TextInputEditText>(R.id.etNim)
        val etTanggalLahir = findViewById<TextInputEditText>(R.id.etTanggalLahir)
        val etAlamat = findViewById<TextInputEditText>(R.id.etAlamat)
        val etAngkatan = findViewById<TextInputEditText>(R.id.etAngkatan)
        val etMotto = findViewById<TextInputEditText>(R.id.etMotto)
        
        val spinnerProdi = findViewById<Spinner>(R.id.spinnerProdi)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        
        val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
        val cbMusik = findViewById<CheckBox>(R.id.cbMusik)
        val cbOlahraga = findViewById<CheckBox>(R.id.cbOlahraga)
        val cbTraveling = findViewById<CheckBox>(R.id.cbTraveling)
        val cbMemasak = findViewById<CheckBox>(R.id.cbMemasak)
        val cbFotografi = findViewById<CheckBox>(R.id.cbFotografi)
        val cbGaming = findViewById<CheckBox>(R.id.cbGaming)
        val cbLainnya = findViewById<CheckBox>(R.id.cbLainnya)
        
        val tilHobiLainnya = findViewById<TextInputLayout>(R.id.tilHobiLainnya)
        val etHobiLainnya = findViewById<TextInputEditText>(R.id.etHobiLainnya)
        
        val btnTampilkan = findViewById<Button>(R.id.btnTampilkan)

        // Custom Spinner Adapter
        val prodiArray = resources.getStringArray(R.array.prodi_array)
        val adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, prodiArray) {
            override fun isEnabled(position: Int): Boolean = position != 0
            override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getDropDownView(position, convertView, parent)
                val tv = view as TextView
                tv.setTextColor(if (position == 0) Color.GRAY else Color.BLACK)
                return view
            }
        }
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapter

        // Hobi Lainnya visibility logic
        cbLainnya.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                tilHobiLainnya.visibility = View.VISIBLE
                etHobiLainnya.requestFocus()
            } else {
                tilHobiLainnya.visibility = View.GONE
                etHobiLainnya.text?.clear()
            }
        }

        // Date Picker logic
        etTanggalLahir.setOnClickListener {
            val calendar = Calendar.getInstance()
            DatePickerDialog(this, { _, year, month, day ->
                etTanggalLahir.setText(String.format(Locale.getDefault(), "%02d/%02d/%04d", day, month + 1, year))
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show()
        }

        btnTampilkan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()
            val tglLahir = etTanggalLahir.text.toString().trim()
            val alamat = etAlamat.text.toString().trim()
            val angkatan = etAngkatan.text.toString().trim()
            val motto = etMotto.text.toString().trim()
            val prodi = spinnerProdi.selectedItem.toString()
            val prodiIndex = spinnerProdi.selectedItemPosition

            val selectedGenderId = rgGender.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) findViewById<RadioButton>(selectedGenderId).text.toString() else ""

            val listHobi = mutableListOf<String>()
            val checkboxes = listOf(cbMembaca, cbCoding, cbMusik, cbOlahraga, cbTraveling, cbMemasak, cbFotografi, cbGaming)
            for (cb in checkboxes) if (cb.isChecked) listHobi.add(cb.text.toString())
            
            if (cbLainnya.isChecked) {
                val hobiLain = etHobiLainnya.text.toString().trim()
                if (hobiLain.isNotEmpty()) listHobi.add(hobiLain)
                else {
                    etHobiLainnya.error = "Tuliskan hobi lainnya"; return@setOnClickListener
                }
            }

            val hobiString = if (listHobi.isEmpty()) "Tidak ada hobi" else listHobi.joinToString(", ")

            if (nama.isEmpty() || nim.isEmpty() || tglLahir.isEmpty() || alamat.isEmpty() || angkatan.isEmpty() || motto.isEmpty() || prodiIndex == 0 || gender.isEmpty()) {
                Toast.makeText(this, "Harap lengkapi semua data!", Toast.LENGTH_SHORT).show(); return@setOnClickListener
            }

            val userData = User(nama, nim, tglLahir, prodi, gender, hobiString, angkatan, alamat, motto)
            
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("EXTRA_USER", userData)
            startActivity(intent)
        }
    }
}