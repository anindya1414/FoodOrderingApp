package com.example.foodorderingapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.foodorderingapp.data.MenuItem
import com.example.foodorderingapp.screen.DetailScreen
import com.example.foodorderingapp.screen.MenuScreen

// Navigation untuk perpindahan antar halaman
@Composable
fun AppNavigation(
    menuList: List<MenuItem>
) {

    val navController = rememberNavController()

    // Menentukan halaman awal aplikasi
    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {
        // Halaman daftar menu makanan
        composable("menu") {

            MenuScreen(

                menuList = menuList,

                onAdd = { item ->
                    item.quantity++
                },

                onMinus = { item ->

                    if (item.quantity > 0) {
                        item.quantity--
                    }
                },

                onItemClick = { itemId ->

                    navController.navigate("detail/$itemId")
                }
            )
        }

        // Halaman detail berdasarkan id makanan
        composable(
            route = "detail/{itemId}",

            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val itemId =
                backStackEntry.arguments?.getInt("itemId")

            // Mencari item berdasarkan id
            val selectedItem =
                menuList.find {
                    it.id == itemId
                }

            selectedItem?.let { item ->

                DetailScreen(

                    item = item,

                    onAdd = {
                        item.quantity++
                    },

                    onMinus = {

                        if (item.quantity > 0) {
                            item.quantity--
                        }
                    },

                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}