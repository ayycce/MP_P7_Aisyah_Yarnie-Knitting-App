package id.antasari.p7_aisyah_230104040117.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isError: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        modifier = modifier.fillMaxWidth(), // Lebar penuh
        shape = MaterialTheme.shapes.small, // Sudut melengkung 12.dp
        textStyle = MaterialTheme.typography.bodyLarge, // Font isi teks
        isError = isError,
        singleLine = true // Biar teksnya lurus satu baris aja
    )
}