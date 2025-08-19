package com.example.iceav2

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class DataHino(
    val codigo: String,
    val nome: String,
    val estrofe1: String,
    val refrao: String,
    val estrofes: String,
    val tipo: String,
    val cifra: String?
    ) : Parcelable