package com.example.inventory.ui.home

import androidx.compose.foundation.clickable // Cần import thêm cái này
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventory.data.Item
import com.example.inventory.ui.AppViewModelProvider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToItemEntry: () -> Unit,
    onItemClick: (Int) -> Unit, // THÊM DÒNG NÀY
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = AppViewModelProvider.Factory)
) {
    val homeUiState by viewModel.homeUiState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Inventory (Kho hàng)") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToItemEntry) {
                Icon(Icons.Default.Add, contentDescription = "Thêm")
            }
        }
    ) { innerPadding ->
        Column(modifier = modifier.padding(innerPadding)) {
            if (homeUiState.itemList.isEmpty()) {
                Text("Chưa có sản phẩm nào.", modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn {
                    items(homeUiState.itemList) { item ->
                        ItemCard(
                            item = item,
                            modifier = Modifier.clickable { onItemClick(item.id) } // THÊM DÒNG NÀY
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ItemCard(item: Item, modifier: Modifier = Modifier) {
    Card(modifier = modifier.fillMaxWidth().padding(8.dp)) { // Sử dụng modifier truyền vào
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.name, style = MaterialTheme.typography.titleLarge)
            Text(text = "Giá: ${item.price} - Số lượng: ${item.quantity}")
        }
    }
}