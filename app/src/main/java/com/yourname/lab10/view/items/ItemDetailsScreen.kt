package com.yourname.lab10.view.items

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.yourname.lab10.AppViewModelProvider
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
    var deleteConfirmation by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Item Details") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            with(uiState.itemDetails) {
                Text("Name: $name", style = MaterialTheme.typography.titleLarge)
                Text("Price: $$price")
                Text("Quantity: $quantity")
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { coroutineScope.launch { viewModel.sellItem() } },
                enabled = !viewModel.isOutOfStock(),
                modifier = Modifier.fillMaxWidth()
            ) { Text("Sell") }
            OutlinedButton(
                onClick = { navigateToEditItem(uiState.itemDetails.id) },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Edit") }
            OutlinedButton(
                onClick = { deleteConfirmation = true },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Delete") }
        }
    }

    if (deleteConfirmation) {
        AlertDialog(
            onDismissRequest = { deleteConfirmation = false },
            title = { Text("Confirm Delete") },
            text = { Text("Are you sure you want to delete this item?") },
            confirmButton = {
                TextButton(onClick = {
                    coroutineScope.launch {
                        viewModel.deleteItem()
                        navigateBack()
                    }
                }) { Text("Yes") }
            },
            dismissButton = {
                TextButton(onClick = { deleteConfirmation = false }) { Text("No") }
            }
        )
    }
}