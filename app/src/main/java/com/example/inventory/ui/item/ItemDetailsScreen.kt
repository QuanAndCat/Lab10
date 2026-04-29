package com.example.inventory.ui.item

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.ui.AppViewModelProvider
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailsScreen(
    navigateToEditItem: (Int) -> Unit,
    navigateBack: () -> Unit,
    viewModel: ItemDetailsViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val uiState by viewModel.uiState.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Chi tiết sản phẩm") }) }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Tên: ${uiState.itemDetails.name}", style = MaterialTheme.typography.headlineMedium)
            Text("Giá: ${uiState.itemDetails.price}")
            Text("Số lượng: ${uiState.itemDetails.quantity}")

            Button(onClick = { navigateToEditItem(uiState.itemDetails.id) }, modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                Text("Sửa sản phẩm (Update)")
            }

            OutlinedButton(onClick = {
                coroutineScope.launch {
                    viewModel.deleteItem()
                    navigateBack()
                }
            }, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                Text("Xóa sản phẩm (Delete)")
            }
        }
    }
}