package com.example.ucp2.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ucp2.ui.theme.*
import com.example.ucp2.viewmodel.EditViewModel
import com.example.ucp2.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@Composable
fun EditScreen(
    navigateBack: () -> Unit,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val scope = rememberCoroutineScope()

    Scaffold(
        containerColor = BgDasar,
        topBar = { HeaderApp(judul = "EDIT HEWAN", onKembali = navigateBack) }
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

            viewModel.pesanError?.let { errorMsg ->
                Text(errorMsg.orEmpty(), color = MerahError, fontSize = 13.sp)
            }

            TombolUtama(
                teks = "Simpan Perubahan",
                onClick = { scope.launch { if (viewModel.editKatalog()) navigateBack() } },
                enabled = viewModel.uiStateKatalog.isEntryValid,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
