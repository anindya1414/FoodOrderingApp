package com.example.foodorderingapp.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue


// Data class untuk menyimpan informasi menu makanan
data class MenuItem(
    val id: Int,
    val name: String,
    val price: Int
) {

    var quantity by mutableIntStateOf(0)
}