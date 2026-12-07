package com.example.ucp2.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.modeldata.DataKatalog
import com.example.ucp2.viewmodel.HomeViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import com.example.ucp2.viewmodel.StatusUiKatalog
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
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
        topBar = {
            TopAppBar(
                title = { Text("Katalog Ternak") },
                actions = {
                    TextButton(onClick = {
                        viewModel.logout()
                        onLogout()
                    }) { Text("Keluar") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = navigateToEntry) { Text("+") }
        }
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {

            OutlinedTextField(
                value = viewModel.kataCari,
                onValueChange = { viewModel.updateKataCari(it) },
                placeholder = { Text("Cari hewan...") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = {
                    scope.launch { viewModel.loadKatalog() }
                }),
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )

            when (val status = viewModel.statusUiKatalog) {
                is StatusUiKatalog.Loading -> Box(Modifier.fillMaxSize(), Alignment.Center) {
                    CircularProgressIndicator()
                }

                is StatusUiKatalog.Error -> Column(
                    Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(status.pesan, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = { scope.launch { viewModel.loadKatalog() } }) {
                        Text("Coba Lagi")
                    }
                }

                is StatusUiKatalog.Success ->
                    if (status.katalog.isEmpty()) {
                        Box(Modifier.fillMaxSize(), Alignment.Center) {
                            Text("Belum ada data katalog")
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(status.katalog) { item ->
                                ItemKatalog(item) { item.id?.let(navigateToDetail) }
                            }
                        }
                    }
            }
        }
    }
}

@Composable
private fun ItemKatalog(item: DataKatalog, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp)) {
            Text(item.nama, style = MaterialTheme.typography.titleMedium)
            Text(item.jenis)
            Text("Rp ${item.harga}")
        }
    }
}