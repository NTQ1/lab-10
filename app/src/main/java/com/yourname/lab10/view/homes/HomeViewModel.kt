package com.yourname.lab10.view.homes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourname.lab10.data.Item
import com.yourname.lab10.data.ItemDao
import kotlinx.coroutines.flow.*

data class HomeUiState(val itemList: List<Item> = emptyList())

class HomeViewModel(private val itemDao: ItemDao) : ViewModel() {
    val homeUiState: StateFlow<HomeUiState> =
        itemDao.getAllItems()
            .map { HomeUiState(it) }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = HomeUiState()
            )
}