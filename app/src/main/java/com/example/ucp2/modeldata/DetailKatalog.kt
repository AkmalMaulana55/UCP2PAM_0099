package com.example.ucp2.modeldata

data class UIStateKatalog(
    val detailKatalog: DetailKatalog = DetailKatalog(),
    val isEntryValid: Boolean = false
)

data class DetailKatalog(
    val id: Int = 0,
    val nama: String = "",
    val jenis: String = "",
    val harga: String = "",
    val deskripsi: String = ""
)

fun DetailKatalog.toDataKatalog(): DataKatalog = DataKatalog(
    id = if (id == 0) null else id,
    nama = nama,
    jenis = jenis,
    harga = harga.toIntOrNull() ?: 0,
    deskripsi = deskripsi
)

fun DataKatalog.toDetailKatalog(): DetailKatalog = DetailKatalog(
    id = id ?: 0,
    nama = nama.orEmpty(),
    jenis = jenis.orEmpty(),
    harga = harga?.toString() ?: "",
    deskripsi = deskripsi.orEmpty()
)

fun DataKatalog.toUIStateKatalog(isEntryValid: Boolean = false): UIStateKatalog =
    UIStateKatalog(
        detailKatalog = this.toDetailKatalog(),
        isEntryValid = isEntryValid
    )