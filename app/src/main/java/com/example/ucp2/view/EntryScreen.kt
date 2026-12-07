package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.modeldata.DetailKatalog
import com.example.ucp2.viewmodel.EntryViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryScreen(
    navigateBack: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Hewan") },
                navigationIcon = { TextButton(onClick = navigateBack) { Text("Kembali") } }
            )
        }
    ) { padding ->
        Column(
            Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            FormKatalog(
                detailKatalog = viewModel.uiStateKatalog.detailKatalog,
                onValueChange = viewModel::updateUiState
            )

            viewModel.pesanError?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            Button(
                onClick = { scope.launch { if (viewModel.addKatalog()) navigateBack() } },
                enabled = viewModel.uiStateKatalog.isEntryValid,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Simpan") }
        }
    }
}

/* Form yang dipakai bersama oleh EntryScreen dan EditScreen */
@Composable
fun FormKatalog(
    detailKatalog: DetailKatalog,
    onValueChange: (DetailKatalog) -> Unit
) {
    OutlinedTextField(
        value = detailKatalog.nama,
        onValueChange = { onValueChange(detailKatalog.copy(nama = it)) },
        label = { Text("Nama") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.jenis,
        onValueChange = { onValueChange(detailKatalog.copy(jenis = it)) },
        label = { Text("Jenis") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.harga,
        onValueChange = { onValueChange(detailKatalog.copy(harga = it.filter { c -> c.isDigit() })) },
        label = { Text("Harga") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.deskripsi,
        onValueChange = { onValueChange(detailKatalog.copy(deskripsi = it)) },
        label = { Text("Deskripsi") },
        minLines = 3,
        modifier = Modifier.fillMaxWidth()
    )
}