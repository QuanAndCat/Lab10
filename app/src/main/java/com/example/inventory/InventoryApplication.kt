package com.example.inventory
import android.app.Application
import com.example.inventory.data.*

class InventoryApplication : Application() {
    lateinit var container: ItemsRepository
    override fun onCreate() {
        super.onCreate()
        container = OfflineItemsRepository(InventoryDatabase.getDatabase(this).itemDao())
    }
}