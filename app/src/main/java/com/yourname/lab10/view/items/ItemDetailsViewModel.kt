package com.yourname.lab10.view.items

import androidx.lifecycle.*
import com.yourname.lab10.data.ItemDao
import kotlinx.coroutines.flow.*

data class ItemDetailsUiState(val itemDetails: ItemDetails = ItemDetails())

class ItemDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    private val itemDao: ItemDao
) : ViewModel() {

    private val itemId: Int = checkNotNull(savedStateHandle["itemId"])

    val uiState: StateFlow<ItemDetailsUiState> =
        itemDao.getItem(itemId)
            .map { ItemDetailsUiState(itemDetails = it.toItemUiState().itemDetails) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = ItemDetailsUiState()
            )

    suspend fun deleteItem() {
        itemDao.delete(uiState.value.itemDetails.toItem())
    }

    suspend fun sellItem() {
        val item = uiState.value.itemDetails.toItem()
        if (item.quantity > 0) {
            itemDao.update(item.copy(quantity = item.quantity - 1))
        }
    }

    fun isOutOfStock(): Boolean =
        uiState.value.itemDetails.quantity.toIntOrNull() == 0
}