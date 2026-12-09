package com.example.ucp2.modeldata

import com.google.gson.annotations.SerializedName

// Semua field dibuat nullable karena backend bisa mengirim null (misalnya deskripsi kosong)
data class DataKatalog(
    val id: Int? = null,
    val nama: String? = null,
    val jenis: String? = null,
    val harga: Int? = null,
    // Toleran terhadap beberapa kemungkinan nama field dari backend
    @SerializedName(
        value = "deskripsi",
        alternate = ["description", "keterangan", "desc", "deskripsi_hewan", "detail"]
    )
    val deskripsi: String? = null
)

data class LoginRequest(val email: String, val password: String)

data class LoginResponse(val token: String?, val message: String?)

data class ListKatalogResponse(val data: List<DataKatalog>)

data class KatalogResponse(val data: DataKatalog?)