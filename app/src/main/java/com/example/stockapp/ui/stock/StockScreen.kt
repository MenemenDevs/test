package com.example.stockapp.ui.stock

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.stockapp.data.StockItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StockScreen(viewModel: StockViewModel = viewModel()) {
    val stockItems by viewModel.stockItems.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf<StockItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Stock Items") })
        },
        floatingActionButton = {
            Button(onClick = { showAddDialog = true }) {
                Text("Add Item")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn {
                items(stockItems) { item ->
                    StockItemRow(
                        item = item,
                        onEdit = { showEditDialog = it },
                        onDelete = { viewModel.deleteStockItem(it) }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddStockItemDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { newItem ->
                viewModel.addStockItem(newItem)
                showAddDialog = false
            }
        )
    }

    showEditDialog?.let { item ->
        EditStockItemDialog(
            item = item,
            onDismiss = { showEditDialog = null },
            onConfirm = { updatedItem ->
                viewModel.updateStockItem(updatedItem)
                showEditDialog = null
            }
        )
    }
}

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import com.example.stockapp.ui.stock.StockViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun StockItemRow(
    item: StockItem,
    onEdit: (StockItem) -> Unit,
    onDelete: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = "Name: ${item.name}")
            Text(text = "Quantity: ${item.quantity}")
            Text(text = "Location: ${item.location}")
        }
        Row {
            Button(onClick = { onEdit(item) }) {
                Text("Edit")
            }
            Button(
                onClick = { onDelete(item.id) },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("Delete")
            }
        }
    }
}
