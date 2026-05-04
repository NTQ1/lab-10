package com.yourname.lab10

import android.app.Application
import com.yourname.lab10.data.InventoryDatabase

class InventoryApp : Application() {
    val database: InventoryDatabase by lazy {
        InventoryDatabase.getDatabase(this)
    }
}