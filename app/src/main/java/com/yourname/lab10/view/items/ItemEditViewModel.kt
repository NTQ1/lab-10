package com.yourname.lab10.view.items

import androidx.compose.runtime.*
import androidx.lifecycle.*
import com.yourname.lab10.data.ItemDao
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ItemEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val itemDao: ItemDao
) : ViewModel() {

    private val itemId: Int = checkNotNull(savedStateHandle["itemId"])

    var itemUiState by mutableStateOf(ItemUiState())
        private set

    init {
        viewModelScope.launch {
            itemUiState = itemDao.getItem(itemId)
                .first()
                .toItemUiState(isEntryValid = true)
        }
    }

    fun updateUiState(itemDetails: ItemDetails) {
        itemUiState = ItemUiState(
            itemDetails = itemDetails,
            isEntryValid = itemDetails.name.isNotBlank()
        )
    }

    suspend fun updateItem() {
        itemDao.update(itemUiState.itemDetails.toItem())
    }
}