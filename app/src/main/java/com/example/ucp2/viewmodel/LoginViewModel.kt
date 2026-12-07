package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.repositori.RepositoryAuth
import com.example.ucp2.repositori.pesanError

data class UIStateLogin(
    val username: String = "",
    val password: String = ""
)

class LoginViewModel(private val repositoryAuth: RepositoryAuth) : ViewModel() {
    var uiStateLogin by mutableStateOf(UIStateLogin())
        private set
    var pesanError by mutableStateOf<String?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set

    fun updateUiState(uiState: UIStateLogin) {
        uiStateLogin = uiState
    }

    /* Fungsi login, return true jika berhasil */
    suspend fun login(): Boolean {
        if (uiStateLogin.username.isBlank() || uiStateLogin.password.isBlank()) {
            pesanError = "Username dan password wajib diisi"
            return false
        }
        isLoading = true
        pesanError = null
        try {
            val res = repositoryAuth.login(uiStateLogin.username.trim(), uiStateLogin.password)
            if (res.isSuccessful && res.body()?.token != null) {
                isLoading = false
                return true
            }
            pesanError = pesanError(res.code())
        } catch (e: Exception) {
            pesanError = "Tidak dapat terhubung ke server"
        }
        isLoading = false
        return false
    }
}