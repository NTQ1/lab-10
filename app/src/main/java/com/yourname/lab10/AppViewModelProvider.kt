package com.yourname.lab10

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.yourname.lab10.view.homes.HomeViewModel
import com.yourname.lab10.view.items.ItemDetailsViewModel
import com.yourname.lab10.view.items.ItemEditViewModel
import com.yourname.lab10.view.items.ItemEntryViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(
                (this[APPLICATION_KEY] as InventoryApp).database.itemDao()
            )
        }
        initializer {
            ItemEntryViewModel(
                (this[APPLICATION_KEY] as InventoryApp).database.itemDao()
            )
        }
        initializer {
            ItemDetailsViewModel(
                createSavedStateHandle(),
                (this[APPLICATION_KEY] as InventoryApp).database.itemDao()
            )
        }
        initializer {
            ItemEditViewModel(
                createSavedStateHandle(),
                (this[APPLICATION_KEY] as InventoryApp).database.itemDao()
            )
        }
    }
}