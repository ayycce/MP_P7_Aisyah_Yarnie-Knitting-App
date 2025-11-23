package id.antasari.p7_aisyah_230104040117.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth() // Biar tombolnya lebar ke samping
            .height(50.dp), // Tinggi tombol biar pas di jempol
        shape = MaterialTheme.shapes.small // Mengambil shape rounded dari Shape.kt kita tadi
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge // Font label yang rapi
        )
    }
}