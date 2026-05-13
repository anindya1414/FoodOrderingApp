package com.example.foodorderingapp.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodorderingapp.data.MenuItem
import androidx.compose.material3.Button

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height

import androidx.compose.foundation.clickable
import androidx.compose.runtime.getValue

import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue


// Menampilkan daftar menu makanan
@Composable
fun MenuScreen(
    menuList: List<MenuItem>,
    onAdd: (MenuItem) -> Unit,
    onMinus: (MenuItem) -> Unit,
    onItemClick: (Int) -> Unit
) {

    // Menghitung total item pesanan
    val totalItem = menuList.sumOf { it.quantity }

    // Menghitung total harga pesanan
    val totalPrice = menuList.sumOf {
        it.quantity * it.price
    }

    var dummyState by rememberSaveable {
        mutableIntStateOf(0)
    }


    Column {

        if (totalItem == 0) {

            Text(
                text = "No orders yet",
                modifier = Modifier.padding(16.dp)
            )

        } else {

            Text(
                text = "Total Item: $totalItem",
                modifier = Modifier.padding(16.dp)
            )

            Text(
                text = "Total Harga: Rp $totalPrice",
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))


        // Menampilkan list menu secara vertikal
        LazyColumn {

            items(menuList) { item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                        .clickable {
                            onItemClick(item.id)
                        }
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(
                                text = item.name,
                            )

                            Text(text = "Rp ${item.price}")
                        }

                        Row {
                            // Tombol mengurangi quantity
                            Button(
                                onClick = {
                                    onMinus(item)
                                }
                            ) {
                                Text("-")
                            }

                            Text(
                                text = item.quantity.toString(),
                                modifier = Modifier.padding(16.dp)
                            )

                            // Tombol menambah quantity
                            Button(
                                onClick = {
                                    onAdd(item)
                                }
                            ) {
                                Text("+")
                            }
                        }
                    }
                }
            }
        }
    }
}