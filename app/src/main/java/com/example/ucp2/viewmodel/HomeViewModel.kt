package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.modeldata.DataKatalog
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.RepositoryKatalog
import com.example.ucp2.repositori.pesanError

sealed interface StatusUiKatalog {
    data class Success(val katalog: List<DataKatalog>) : StatusUiKatalog
    data class Error(val pesan: String) : StatusUiKatalog
    object Loading : StatusUiKatalog
}

class HomeViewModel(
    private val repositoryKatalog: RepositoryKatalog,
    private val repositoryAuth: RepositoryAuth
) : ViewModel() {
    var statusUiKatalog: StatusUiKatalog by mutableStateOf(StatusUiKatalog.Loading)
        private set
    var kataCari by mutableStateOf("")
        private set

    fun updateKataCari(kata: String) {
        kataCari = kata
    }

    /* Fungsi mengambil (dan mencari) data katalog */
    suspend fun loadKatalog() {
        statusUiKatalog = StatusUiKatalog.Loading
        statusUiKatalog = try {
            val res = repositoryKatalog.getKatalog(kataCari.ifBlank { null })
            if (res.isSuccessful) {
                StatusUiKatalog.Success(res.body()?.data ?: emptyList())
            } else {
                StatusUiKatalog.Error(pesanError(res.code()))
            }
        } catch (e: Exception) {
            StatusUiKatalog.Error("Tidak dapat terhubung ke server")
        }
    }

    fun logout() = repositoryAuth.logout()
}