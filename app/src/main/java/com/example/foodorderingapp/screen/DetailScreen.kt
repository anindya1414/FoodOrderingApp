package com.example.foodorderingapp.screen



import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodorderingapp.data.MenuItem

// Menampilkan detail menu makanan
@Composable
fun DetailScreen(
    item: MenuItem,
    onAdd: () -> Unit,
    onMinus: () -> Unit,
    onBack: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Tombol kembali ke halaman menu
        Button(
            onClick = {
                onBack()
            }
        ) {
            Text("Back")
        }

        Text(text = item.name)

        Text(
            text = "Rp ${item.price}",
            modifier = Modifier.padding(top = 8.dp)
        )

        Text(
            text = "Jumlah: ${item.quantity}",
            modifier = Modifier.padding(16.dp)
        )

        // Tombol untuk mengatur jumlah pesanan
        Row {

            Button(
                onClick = {
                    onMinus()
                }
            ) {
                Text("-")
            }

            Button(
                onClick = {
                    onAdd()
                },
                modifier = Modifier.padding(start = 16.dp)
            ) {
                Text("+")
            }
        }
    }
}