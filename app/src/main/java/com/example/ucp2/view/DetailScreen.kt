package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.viewmodel.DetailViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import com.example.ucp2.viewmodel.StatusUiDetail
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navigateBack: () -> Unit,
    navigateToEdit: () -> Unit,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()
    var tampilDialog by remember { mutableStateOf(false) }

    // Muat ulang setiap kali layar tampil (agar data terbaru setelah edit)
    LaunchedEffect(Unit) { viewModel.loadDetail() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detail Hewan") },
                navigationIcon = { TextButton(onClick = navigateBack) { Text("Kembali") } }
            )
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (val status = viewModel.statusUiDetail) {
                is StatusUiDetail.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))

                is StatusUiDetail.Error -> Column(
                    Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(status.pesan.orEmpty(), color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { scope.launch { viewModel.loadDetail() } }) {
                        Text("Coba Lagi")
                    }
                }

                is StatusUiDetail.Success -> Column(Modifier.padding(16.dp)) {
                    val item = status.katalog
                    Text(item.nama.orEmpty(), style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(8.dp))
                    Text("Jenis: ${item.jenis.orEmpty()}")
                    Text("Harga: Rp ${item.harga ?: 0}")
                    Spacer(Modifier.height(8.dp))
                    Text(item.deskripsi.orEmpty())

                    viewModel.pesanError?.let { errorMsg ->
                        Spacer(Modifier.height(8.dp))
                        Text(errorMsg.orEmpty(), color = MaterialTheme.colorScheme.error)
                    }

                    Spacer(Modifier.height(24.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(onClick = navigateToEdit) { Text("Edit") }
                        OutlinedButton(onClick = { tampilDialog = true }) { Text("Hapus") }
                    }
                }
            }
        }
    }

    if (tampilDialog) {
        AlertDialog(
            onDismissRequest = { tampilDialog = false },
            title = { Text("Hapus data?") },
            text = { Text("Data yang dihapus tidak dapat dikembalikan.") },
            confirmButton = {
                TextButton(onClick = {
                    tampilDialog = false
                    scope.launch { if (viewModel.hapusKatalog()) navigateBack() }
                }) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { tampilDialog = false }) { Text("Batal") }
            }
        )
    }
}