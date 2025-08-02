package com.example.stockapp.api

import com.example.stockapp.data.StockItem
import kotlinx.coroutines.delay

class StockApi {

    private val stockItems = mutableListOf(
        StockItem("1", "Apples", 100, "Aisle 1"),
        StockItem("2", "Bananas", 150, "Aisle 2"),
        StockItem("3", "Oranges", 200, "Aisle 3")
    )

    suspend fun getStockItems(): List<StockItem> {
        delay(1000) // Simulate network delay
        return stockItems
    }

    suspend fun addStockItem(item: StockItem) {
        delay(500) // Simulate network delay
        stockItems.add(item)
    }

    suspend fun updateStockItem(item: StockItem) {
        delay(500) // Simulate network delay
        val index = stockItems.indexOfFirst { it.id == item.id }
        if (index != -1) {
            stockItems[index] = item
        }
    }

    suspend fun deleteStockItem(itemId: String) {
        delay(500) // Simulate network delay
        stockItems.removeAll { it.id == itemId }
    }
}
