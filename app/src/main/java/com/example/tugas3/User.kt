package com.example.tugas3

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val nama: String,
    val nim: String,
    val tanggalLahir: String,
    val prodi: String,
    val gender: String,
    val hobi: String,
    val angkatan: String,
    val alamat: String,
    val motto: String,
    val imageUri: String? = null
) : Parcelable