package com.example.foodorderingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.foodorderingapp.ui.theme.FoodOrderingAppTheme

import androidx.compose.runtime.mutableStateListOf
import com.example.foodorderingapp.data.MenuItem
import com.example.foodorderingapp.screen.MenuScreen
import com.example.foodorderingapp.navigation.AppNavigation
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable

import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable


class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Menampilkan composable utama aplikasi
        setContent {

            // Menyimpan daftar menu makanan

            // Menyimpan state agar tidak hilang saat rotasi layar
            val menuList = rememberSaveable(

                saver = listSaver(

                    save = { list ->

                        list.flatMap {

                            listOf(
                                it.id,
                                it.name,
                                it.price,
                                it.quantity
                            )
                        }
                    },

                    restore = { savedList ->

                        mutableStateListOf<MenuItem>().apply {

                            savedList.chunked(4).forEach {

                                add(
                                    MenuItem(
                                        id = it[0] as Int,
                                        name = it[1] as String,
                                        price = it[2] as Int
                                    ).apply {

                                        quantity = it[3] as Int
                                    }
                                )
                            }
                        }
                    }
                )

            ) {

                mutableStateListOf(
                    MenuItem(1, "Siomay Bandung", 15000),
                    MenuItem(2, "Pempek Palembang", 35000),
                    MenuItem(3, "Es Degan Ijo", 10000),
                    MenuItem(4, "Sempol Ayam Asli", 12000),
                    MenuItem(5, "Pukis Coklat Keju", 6000),
                    MenuItem(6, "Molen Jumbo", 5000),
                    MenuItem(7, "Bakpao", 8000),
                    MenuItem(8, "Bakso Urat", 24000),
                    MenuItem(9, "Es Campur Durian", 22000),
                    MenuItem(10, "Pisang Aroma", 10000)


                )
            }


            FoodOrderingAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(menuList = menuList)
                }
            }


        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    FoodOrderingAppTheme {
//        Greeting("Android")
//    }
//}