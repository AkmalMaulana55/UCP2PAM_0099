package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.ucp2.modeldata.DataKatalog
import com.example.ucp2.repositori.RepositoryKatalog
import com.example.ucp2.repositori.pesanError

sealed interface StatusUiDetail {
    data class Success(val katalog: DataKatalog) : StatusUiDetail
    data class Error(val pesan: String) : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryKatalog: RepositoryKatalog
) : ViewModel() {
    private val idKatalog: Int = checkNotNull(savedStateHandle["id"])

    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set
    var pesanError by mutableStateOf<String?>(null)
        private set

    suspend fun loadDetail() {
        statusUiDetail = StatusUiDetail.Loading
        statusUiDetail = try {
            val res = repositoryKatalog.getSatuKatalog(idKatalog)
            val data = res.body()?.data
            if (res.isSuccessful && data != null) {
                StatusUiDetail.Success(data)
            } else {
                StatusUiDetail.Error(pesanError(res.code()))
            }
        } catch (e: Exception) {
            StatusUiDetail.Error("Tidak dapat terhubung ke server")
        }
    }

    /* Fungsi menghapus data, return true jika berhasil */
    suspend fun hapusKatalog(): Boolean {
        return try {
            val res = repositoryKatalog.deleteKatalog(idKatalog)
            if (res.isSuccessful) {
                true
            } else {
                pesanError = pesanError(res.code())
                false
            }
        } catch (e: Exception) {
            pesanError = "Tidak dapat terhubung ke server"
            false
        }
    }
}