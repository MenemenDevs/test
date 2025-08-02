package com.example.stockapp.ui.stock

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.stockapp.api.StockApi
import com.example.stockapp.data.StockItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StockViewModel : ViewModel() {

    private val stockApi = StockApi()

    private val _stockItems = MutableStateFlow<List<StockItem>>(emptyList())
    val stockItems: StateFlow<List<StockItem>> = _stockItems

    init {
        loadStockItems()
    }

    fun loadStockItems() {
        viewModelScope.launch {
            _stockItems.value = stockApi.getStockItems()
        }
    }

    fun addStockItem(item: StockItem) {
        viewModelScope.launch {
            stockApi.addStockItem(item)
            loadStockItems()
        }
    }

    fun updateStockItem(item: StockItem) {
        viewModelScope.launch {
            stockApi.updateStockItem(item)
            loadStockItems()
        }
    }

    fun deleteStockItem(itemId: String) {
        viewModelScope.launch {
            stockApi.deleteStockItem(itemId)
            loadStockItems()
        }
    }
}
