package id.antasari.p7_aisyah_230104040117.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.antasari.p7_aisyah_230104040117.ui.components.AppCard

@Composable
fun ProfileScreen() {
    // Setup Scroll (biar kalau HP kecil bisa discroll ke bawah)
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scrollState)
    ) {
        // --- 1. HEADER ESTETIK (Lengkungan Atas) ---
        Box(
            contentAlignment = Alignment.BottomCenter,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Background Gradient Melengkung
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp) // Tinggi header warna
                    .clip(RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp)) // Lengkung bawah
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    )
            )

            // Foto Profil (Floating)
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.background, // Border putih luar
                modifier = Modifier
                    .size(120.dp)
                    .offset(y = 60.dp) // Turunkan ke bawah
                    .border(4.dp, MaterialTheme.colorScheme.background, CircleShape),
                shadowElevation = 12.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.size(64.dp),
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
                    )
                }
            }
        }

        // Spacer buat ngasih jarak karena foto profilnya turun 60dp
        Spacer(modifier = Modifier.height(70.dp))

        // --- 2. IDENTITAS USER ---
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp)
        ) {
            Text(
                text = "Aisyah Knitter",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Badge Level (GANTI JADI ICON LOVE DI SINI)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite, // <--- KEMBALI KE LOVE
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary, // Warna Sage Green
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Intermediate Crafter",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 3. STATISTIK BAR ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ProfileStatItem("12", "Projects")
            ProfileStatItem("45", "Stash")
            ProfileStatItem("120h", "Knitting")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 4. MENU OPTIONS (Grouped) ---

        // Group 1: My Collections
        Text(
            text = "My Collections",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
        )

        AppCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Column {
                ProfileMenuItem("Saved Patterns", Icons.Default.FavoriteBorder)
                Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                ProfileMenuItem("Shopping List", Icons.Default.ShoppingCart)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Group 2: General
        Text(
            text = "General",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
        )

        AppCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        ) {
            Column {
                ProfileMenuItem("Edit Profile", Icons.Default.Edit)
                Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                ProfileMenuItem("App Settings", Icons.Default.Settings)
                Divider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                ProfileMenuItem("Log Out", Icons.Default.ExitToApp, isDestructive = true)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

// --- KOMPONEN PENDUKUNG KECIL ---

@Composable
fun ProfileStatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

@Composable
fun ProfileMenuItem(text: String, icon: ImageVector, isDestructive: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = CircleShape,
            color = if (isDestructive) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.3f),
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
            color = if (isDestructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.weight(1f))

        Icon(
            imageVector = Icons.Default.ArrowForward,
            contentDescription = null,
            tint = Color.LightGray
        )
    }
}