package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.ui.theme.*
import com.example.ucp2.viewmodel.DetailViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import com.example.ucp2.viewmodel.StatusUiDetail
import kotlinx.coroutines.launch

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
        containerColor = BgDasar,
        topBar = { HeaderApp(judul = "DETAIL HEWAN", onKembali = navigateBack) }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (val status = viewModel.statusUiDetail) {
                is StatusUiDetail.Loading ->
                    CircularProgressIndicator(Modifier.align(Alignment.Center), color = Oranye)

                is StatusUiDetail.Error -> Column(
                    Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(status.pesan.orEmpty(), color = MerahError)
                    Spacer(Modifier.height(12.dp))
                    TombolUtama(
                        teks = "Coba Lagi",
                        onClick = { scope.launch { viewModel.loadDetail() } },
                        modifier = Modifier.width(160.dp)
                    )
                }

                is StatusUiDetail.Success -> {
                    val item = status.katalog
                    val bentuk = RoundedCornerShape(12.dp)
                    Column(
                        Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .latarKartu(bentuk)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                item.nama.orEmpty(),
                                color = TeksUtama,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Text("Jenis: ${item.jenis.orEmpty()}", color = TeksRedup)
                            Text(
                                "Harga: ${formatRupiah(item.harga)}",
                                color = Oranye,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(
                                "Deskripsi: ${item.deskripsi?.takeIf { it.isNotBlank() } ?: "-"}",
                                color = TeksUtama
                            )
                        }

                        viewModel.pesanError?.let { errorMsg ->
                            Spacer(Modifier.height(8.dp))
                            Text(errorMsg.orEmpty(), color = MerahError, fontSize = 13.sp)
                        }

                        Spacer(Modifier.height(24.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            TombolUtama("Edit", navigateToEdit, Modifier.weight(1f))
                            TombolOutline(
                                teks = "Hapus",
                                onClick = { tampilDialog = true },
                                warna = MerahError,
                                warnaBorder = MerahError.copy(alpha = 0.5f),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }

    if (tampilDialog) {
        AlertDialog(
            onDismissRequest = { tampilDialog = false },
            containerColor = CardStart,
            titleContentColor = TeksUtama,
            textContentColor = TeksRedup,
            shape = RoundedCornerShape(16.dp),
            title = { Text("Hapus data?", fontWeight = FontWeight.Bold) },
            text = { Text("Data yang dihapus tidak dapat dikembalikan.") },
            confirmButton = {
                TextButton(onClick = {
                    tampilDialog = false
                    scope.launch { if (viewModel.hapusKatalog()) navigateBack() }
                }) { Text("Hapus", color = MerahError, fontWeight = FontWeight.Bold) }
            },
            dismissButton = {
                TextButton(onClick = { tampilDialog = false }) { Text("Batal", color = TeksUtama) }
            }
        )
    }
}