package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.viewmodel.EditViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    navigateBack: () -> Unit,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Edit Hewan") },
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

            viewModel.pesanError?.let { errorMsg ->
                Text(errorMsg.orEmpty(), color = MaterialTheme.colorScheme.error)
            }

            Button(
                onClick = { scope.launch { if (viewModel.editKatalog()) navigateBack() } },
                enabled = viewModel.uiStateKatalog.isEntryValid,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Simpan Perubahan") }
        }
    }
}