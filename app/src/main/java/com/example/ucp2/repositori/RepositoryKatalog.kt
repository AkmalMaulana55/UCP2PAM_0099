package com.example.ucp2.repositori

import com.example.ucp2.apiservice.ServiceApiKatalog
import com.example.ucp2.modeldata.*
import retrofit2.Response

interface RepositoryKatalog {
    suspend fun getKatalog(search: String?): Response<ListKatalogResponse>
    suspend fun getSatuKatalog(id: Int): Response<KatalogResponse>
    suspend fun postKatalog(dataKatalog: DataKatalog): Response<Void>
    suspend fun editKatalog(id: Int, dataKatalog: DataKatalog): Response<Void>
    suspend fun deleteKatalog(id: Int): Response<Void>
}

class JaringanRepositoryKatalog(
    private val serviceApi: ServiceApiKatalog
) : RepositoryKatalog {
    override suspend fun getKatalog(search: String?) = serviceApi.getKatalog(search)
    override suspend fun getSatuKatalog(id: Int) = serviceApi.getSatuKatalog(id)
    override suspend fun postKatalog(dataKatalog: DataKatalog) = serviceApi.postKatalog(dataKatalog)
    override suspend fun editKatalog(id: Int, dataKatalog: DataKatalog) =
        serviceApi.editKatalog(id, dataKatalog)
    override suspend fun deleteKatalog(id: Int) = serviceApi.deleteKatalog(id)
}

/* Pesan error sesuai kode HTTP */
fun pesanError(code: Int): String = when (code) {
    400 -> "Permintaan tidak valid"
    401 -> "Sesi habis, silakan login ulang"
    403 -> "Akses ditolak"
    404 -> "Data tidak ditemukan"
    500 -> "Terjadi kesalahan pada server"
    else -> "Terjadi kesalahan ($code)"
}