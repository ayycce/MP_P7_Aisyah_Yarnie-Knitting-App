package id.antasari.p7_aisyah_230104040117.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    // Small: Biasanya untuk tombol kecil, text field, atau chip
    // Kita kasih 12.dp biar gak kaku, tapi tetap rapi.
    small = RoundedCornerShape(12.dp),

    // Medium: Biasanya untuk Card (Kartu) atau Dialog
    // Kita kasih 24.dp biar melengkungnya kerasa banget, kayak bantal! ☁️
    medium = RoundedCornerShape(24.dp),

    // Large: Biasanya untuk Modal Drawer atau Container besar
    // Kita kasih 32.dp, ini udah hampir bulat penuh di ujungnya.
    large = RoundedCornerShape(32.dp)
)