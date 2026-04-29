package com.example.inventory

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.inventory.ui.home.HomeScreen
import com.example.inventory.ui.item.ItemDetailsScreen
import com.example.inventory.ui.item.ItemEditScreen
import com.example.inventory.ui.item.ItemEntryScreen
import com.example.inventory.ui.InventoryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InventoryTheme {
                InventoryApp()
            }
        }
    }
}

@Composable
fun InventoryApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        // 1. Màn hình danh sách
        composable("home") {
            HomeScreen(
                onNavigateToItemEntry = { navController.navigate("item_entry") },
                onItemClick = { id -> navController.navigate("item_details/$id") }
            )
        }
        // 2. Màn hình thêm mới
        composable("item_entry") {
            ItemEntryScreen(navigateBack = { navController.popBackStack() })
        }
        // 3. Màn hình chi tiết
        composable(
            route = "item_details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            ItemDetailsScreen(
                navigateToEditItem = { id -> navController.navigate("item_edit/$id") },
                navigateBack = { navController.popBackStack() }
            )
        }
        // 4. MÀN HÌNH SỬA (MỚI THÊM)
        composable(
            route = "item_edit/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) {
            ItemEditScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}