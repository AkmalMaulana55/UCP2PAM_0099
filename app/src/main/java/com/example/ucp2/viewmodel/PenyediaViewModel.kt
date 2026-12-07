package com.example.ucp2.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ucp2.repositori.AplikasiTernak

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasiTernak().container.repositoryAuth) }
        initializer {
            HomeViewModel(
                aplikasiTernak().container.repositoryKatalog,
                aplikasiTernak().container.repositoryAuth
            )
        }
        initializer { EntryViewModel(aplikasiTernak().container.repositoryKatalog) }
        initializer {
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasiTernak().container.repositoryKatalog
            )
        }
        initializer {
            EditViewModel(
                this.createSavedStateHandle(),
                aplikasiTernak().container.repositoryKatalog
            )
        }
    }
}

fun CreationExtras.aplikasiTernak(): AplikasiTernak =
    (this[APPLICATION_KEY] as AplikasiTernak)