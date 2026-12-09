package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.modeldata.*
import com.example.ucp2.repositori.RepositoryKatalog
import com.example.ucp2.repositori.pesanError
import kotlinx.coroutines.launch
import java.io.IOException

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryKatalog: RepositoryKatalog
) : ViewModel() {
    private val idKatalog: Int = checkNotNull(savedStateHandle["id"])

    var uiStateKatalog by mutableStateOf(UIStateKatalog())
        private set
    var pesanError by mutableStateOf<String?>(null)
        private set

    init {
        reloadDetail()
    }

    fun clearError() {
        pesanError = null
    }

    fun reloadDetail() {
        viewModelScope.launch {
            pesanError = null
            try {
                val res = repositoryKatalog.getSatuKatalog(idKatalog)
                if (res.isSuccessful) {
                    res.body()?.data?.let {
                        uiStateKatalog = it.toUIStateKatalog(isEntryValid = true)
                    }
                } else {
                    pesanError = pesanError(res.code())
                }
            } catch (e: IOException) {
                pesanError = "Tidak dapat terhubung ke server"
            } catch (e: Exception) {
                pesanError = "Gagal memuat data"
            }
        }
    }

    private fun validasiInput(uiState: DetailKatalog = uiStateKatalog.detailKatalog): Boolean {
        return with(uiState) {
            nama.isNotBlank() && jenis.isNotBlank() && harga.isNotBlank()
        }
    }

    fun updateUiState(detailKatalog: DetailKatalog) {
        pesanError = null
        uiStateKatalog = UIStateKatalog(
            detailKatalog = detailKatalog,
            isEntryValid = validasiInput(detailKatalog)
        )
    }

    /* Fungsi menyimpan perubahan, return true jika berhasil */
    suspend fun editKatalog(): Boolean {
        if (!validasiInput()) return false
        return try {
            val res = repositoryKatalog.editKatalog(
                idKatalog,
                uiStateKatalog.detailKatalog.toDataKatalog()
            )
            if (res.isSuccessful) {
                pesanError = null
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