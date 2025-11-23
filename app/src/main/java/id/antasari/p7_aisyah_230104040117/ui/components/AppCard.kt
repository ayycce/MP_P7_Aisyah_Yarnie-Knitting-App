package id.antasari.p7_aisyah_230104040117.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppCard(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium, // Sudut sangat bulat (24.dp)
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface, // Warna dasar kartu (putih/krem)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) // Efek bayangan lembut
    ) {
        Column(
            modifier = Modifier.padding(16.dp) // Jarak isi konten dari pinggir kartu
        ) {
            content()
        }
    }
}