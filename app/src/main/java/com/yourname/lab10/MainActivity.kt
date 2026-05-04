package com.yourname.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yourname.lab10.ui.theme.Lab10Theme
import com.yourname.lab10.view.homes.HomeScreen
import com.yourname.lab10.view.items.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab10Theme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        HomeScreen(
                            navigateToItemEntry = { navController.navigate("item_entry") },
                            navigateToItemUpdate = { navController.navigate("item_details/$it") }
                        )
                    }
                    composable("item_entry") {
                        ItemEntryScreen(navigateBack = { navController.popBackStack() })
                    }
                    composable("item_details/{itemId}") {
                        ItemDetailsScreen(
                            navigateToEditItem = { navController.navigate("item_edit/$it") },
                            navigateBack = { navController.popBackStack() }
                        )
                    }
                    composable("item_edit/{itemId}") {
                        ItemEditScreen(navigateBack = { navController.popBackStack() })
                    }
                }
            }
        }
    }
}