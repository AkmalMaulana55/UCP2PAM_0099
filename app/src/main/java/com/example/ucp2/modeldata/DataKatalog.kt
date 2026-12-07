package com.example.ucp2.modeldata

data class DataKatalog(
    val id: Int? = null,
    val nama: String,
    val jenis: String,
    val harga: Int,
    val deskripsi: String
)

data class LoginRequest(val email: String, val password: String)

data class LoginResponse(val token: String?, val message: String?)

data class ListKatalogResponse(val data: List<DataKatalog>)

data class KatalogResponse(val data: DataKatalog?)