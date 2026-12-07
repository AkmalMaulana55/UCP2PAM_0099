package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.modeldata.*
import com.example.ucp2.repositori.RepositoryKatalog
import com.example.ucp2.repositori.pesanError
import retrofit2.Response

class EntryViewModel(private val repositoryKatalog: RepositoryKatalog) : ViewModel() {
    var uiStateKatalog by mutableStateOf(UIStateKatalog())
        private set
    var pesanError by mutableStateOf<String?>(null)
        private set

    /* Fungsi untuk memvalidasi input */
    private fun validasiInput(uiState: DetailKatalog = uiStateKatalog.detailKatalog): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenis.isNotBlank() && harga.isNotBlank()
        }
    }

    fun updateUiState(detailKatalog: DetailKatalog) {
        uiStateKatalog = UIStateKatalog(
            detailKatalog = detailKatalog,
            isEntryValid = validasiInput(detailKatalog)
        )
    }

    /* Fungsi untuk menyimpan data yang di-entry, return true jika berhasil */
    suspend fun addKatalog(): Boolean {
        if (!validasiInput()) return false
        return try {
            val res: Response<Void> = repositoryKatalog.postKatalog(
                uiStateKatalog.detailKatalog.toDataKatalog()
            )
            if (res.isSuccessful) {
                println("Sukses Tambah Data")
                true
            } else {
                pesanError = pesanError(res.code())
                println("Gagal tambah data : ${res.errorBody()}")
                false
            }
        } catch (e: Exception) {
            pesanError = "Tidak dapat terhubung ke server"
            false
        }
    }
}