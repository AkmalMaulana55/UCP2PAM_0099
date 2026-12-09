package com.example.ucp2.view

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.modeldata.DataKatalog
import com.example.ucp2.ui.theme.*
import com.example.ucp2.viewmodel.HomeViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import com.example.ucp2.viewmodel.StatusUiKatalog
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit,
    onLogout: () -> Unit,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()

    // Muat ulang data setiap kali layar ini tampil
    LaunchedEffect(Unit) { viewModel.loadKatalog() }

    Scaffold(
        containerColor = BgDasar,
        topBar = {
            HeaderApp(
                judul = "TERNAKKU",
                aksi = {
                    TombolOutline(
                        teks = "Keluar",
                        kecil = true,
                        onClick = {
                            viewModel.logout()
                            onLogout()
                        }
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = navigateToEntry,
                containerColor = Oranye,
                contentColor = Color.White,
                shape = RoundedCornerShape(12.dp)
            ) { Text("+", fontSize = 26.sp, fontWeight = FontWeight.Bold) }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {

            // Kolom pencarian
            Box(
                Modifier
                    .fillMaxWidth()
                    .background(HeaderBg)
                    .padding(horizontal = 16.dp, vertical = 10.dp)
            ) {
                OutlinedTextField(
                    value = viewModel.kataCari,
                    onValueChange = { viewModel.updateKataCari(it) },
                    placeholder = { Text("Cari hewan atau jenis") },
                    singleLine = true,
                    shape = RoundedCornerShape(8.dp),
                    colors = fieldColors(),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = {
                        scope.launch { viewModel.loadKatalog() }
                    }),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            HorizontalDivider(color = BorderColor)

            when (val status = viewModel.statusUiKatalog) {
                is StatusUiKatalog.Loading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                    CircularProgressIndicator(color = Oranye)
                }

                is StatusUiKatalog.Error -> Column(
                    Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(status.pesan, color = MerahError)
                    Spacer(Modifier.height(12.dp))
                    TombolUtama(
                        teks = "Coba Lagi",
                        onClick = { scope.launch { viewModel.loadKatalog() } },
                        modifier = Modifier.width(160.dp)
                    )
                }

                is StatusUiKatalog.Success -> {
                    val data = status.katalog
                    if (data.isEmpty()) {
                        Box(Modifier.fillMaxSize(), Alignment.Center) {
                            Text("Belum ada data katalog", color = TeksRedup)
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(
                                start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp
                            ),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(data) { item ->
                                ItemKatalog(item) { item.id?.let(navigateToDetail) }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ItemKatalog(item: DataKatalog, onClick: () -> Unit) {
    val bentuk = RoundedCornerShape(12.dp)
    Column(
        Modifier
            .fillMaxWidth()
            .clip(bentuk)
            .latarKartu(bentuk)
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        Text(
            item.nama.orEmpty(),
            color = TeksUtama,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
        Text(item.jenis.orEmpty(), color = TeksRedup, fontSize = 14.sp)
        Spacer(Modifier.height(4.dp))
        Text(
            formatRupiah(item.harga),
            color = Oranye,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}
