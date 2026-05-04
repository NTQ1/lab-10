package com.yourname.lab10.view.items

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.yourname.lab10.data.Item
import com.yourname.lab10.data.ItemDao

data class ItemDetails(
    val id: Int = 0,
    val name: String = "",
    val price: String = "",
    val quantity: String = ""
)

data class ItemUiState(
    val itemDetails: ItemDetails = ItemDetails(),
    val isEntryValid: Boolean = false
)

fun ItemDetails.toItem() = Item(
    id = id,
    name = name,
    price = price.toDoubleOrNull() ?: 0.0,
    quantity = quantity.toIntOrNull() ?: 0
)

fun Item.toItemUiState(isEntryValid: Boolean = false) = ItemUiState(
    itemDetails = ItemDetails(
        id = id,
        name = name,
        price = price.toString(),
        quantity = quantity.toString()
    ),
    isEntryValid = isEntryValid
)

class ItemEntryViewModel(private val itemDao: ItemDao) : ViewModel() {

    var itemUiState by mutableStateOf(ItemUiState())
        private set

    fun updateUiState(itemDetails: ItemDetails) {
        itemUiState = ItemUiState(
            itemDetails = itemDetails,
            isEntryValid = validateInput(itemDetails)
        )
    }

    private fun validateInput(uiState: ItemDetails = itemUiState.itemDetails): Boolean {
        return uiState.name.isNotBlank() &&
                uiState.price.isNotBlank() &&
                uiState.quantity.isNotBlank()
    }

    suspend fun saveItem() {
        if (validateInput()) {
            itemDao.insert(itemUiState.itemDetails.toItem())
        }
    }
}