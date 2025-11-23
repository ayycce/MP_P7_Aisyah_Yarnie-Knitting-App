package id.antasari.p7_aisyah_230104040117.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.antasari.p7_aisyah_230104040117.ui.components.AppCard

@Composable
fun SettingsScreen(
    // PERBAIKAN 1: Kita tambahkan parameter ini untuk menerima status dari MainActivity
    isDarkTheme: Boolean,
    onThemeChanged: (Boolean) -> Unit
) {

    // PERBAIKAN 2: Hapus 'var isDarkMode' lokal, karena kita pakai 'isDarkTheme' dari atas.
    // State untuk notifikasi tetap lokal karena belum ada fungsinya
    var isNotifEnabled by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp)
    ) {
        // 1. HEADER
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = "Customize your Yarnie experience",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // 2. SECTION: APPEARANCE
        SettingsSectionTitle("Appearance")
        AppCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                // Menu Dark Mode
                SettingsSwitchItem(
                    title = "Dark Mode",
                    icon = Icons.Default.Face, // PERBAIKAN 3: Tambahkan 'icon ='
                    checked = isDarkTheme, // Pakai nilai dari MainActivity
                    onCheckedChange = { onThemeChanged(it) } // Lapor ke MainActivity
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 3. SECTION: NOTIFICATIONS
        SettingsSectionTitle("Notifications")
        AppCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                SettingsSwitchItem(
                    title = "Daily Reminders",
                    icon = Icons.Outlined.Notifications,
                    checked = isNotifEnabled,
                    onCheckedChange = { isNotifEnabled = it }
                )
                Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                SettingsActionItem(
                    title = "Notification Sounds",
                    icon = Icons.Default.PlayArrow,
                    onClick = {}
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 4. SECTION: ABOUT
        SettingsSectionTitle("About Yarnie")
        AppCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                SettingsActionItem(
                    title = "Version 1.0.0 (Beta)",
                    icon = Icons.Outlined.Info,
                    onClick = {}
                )
                Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))
                SettingsActionItem(
                    title = "Privacy Policy",
                    icon = Icons.Default.Lock,
                    onClick = {}
                )
            }
        }
    }
}

// --- KOMPONEN KECIL (Helper) ---

@Composable
fun SettingsSectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
    )
}

// Menu yang ada Switch-nya (On/Off)
@Composable
fun SettingsSwitchItem(
    title: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                checkedTrackColor = MaterialTheme.colorScheme.primary
            )
        )
    }
}

// Menu biasa yang bisa diklik (Panah kanan)
@Composable
fun SettingsActionItem(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.weight(1f)
        )
        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = null,
            tint = Color.Gray
        )
    }
}