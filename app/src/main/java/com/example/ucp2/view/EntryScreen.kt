package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.modeldata.DetailKatalog
import com.example.ucp2.ui.theme.*
import com.example.ucp2.viewmodel.EntryViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@Composable
fun EntryScreen(
    navigateBack: () -> Unit,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()

    Scaffold(
        containerColor = BgDasar,
        topBar = { HeaderApp(judul = "TAMBAH HEWAN", onKembali = navigateBack) }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .latarKartu(RoundedCornerShape(12.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FormKatalog(
                    detailKatalog = viewModel.uiStateKatalog.detailKatalog,
                    onValueChange = viewModel::updateUiState
                )
            }

            viewModel.pesanError?.let { Text(it, color = MerahError, fontSize = 13.sp) }

            TombolUtama(
                teks = "Simpan",
                onClick = { scope.launch { if (viewModel.addKatalog()) navigateBack() } },
                enabled = viewModel.uiStateKatalog.isEntryValid,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

/* Form yang dipakai bersama oleh EntryScreen dan EditScreen */
@Composable
fun FormKatalog(
    detailKatalog: DetailKatalog,
    onValueChange: (DetailKatalog) -> Unit
) {
    val bentuk = RoundedCornerShape(8.dp)
    OutlinedTextField(
        value = detailKatalog.nama,
        onValueChange = { onValueChange(detailKatalog.copy(nama = it)) },
        label = { Text("Nama") },
        singleLine = true,
        shape = bentuk,
        colors = fieldColors(),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.jenis,
        onValueChange = { onValueChange(detailKatalog.copy(jenis = it)) },
        label = { Text("Jenis") },
        singleLine = true,
        shape = bentuk,
        colors = fieldColors(),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.harga,
        onValueChange = { onValueChange(detailKatalog.copy(harga = it.filter { c -> c.isDigit() })) },
        label = { Text("Harga") },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = bentuk,
        colors = fieldColors(),
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = detailKatalog.deskripsi,
        onValueChange = { onValueChange(detailKatalog.copy(deskripsi = it)) },
        label = { Text("Deskripsi") },
        minLines = 3,
        shape = bentuk,
        colors = fieldColors(),
        modifier = Modifier.fillMaxWidth()
    )
}
