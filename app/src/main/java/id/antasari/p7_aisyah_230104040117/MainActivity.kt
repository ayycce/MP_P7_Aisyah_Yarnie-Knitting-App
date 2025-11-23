package id.antasari.p7_aisyah_230104040117

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme // Import ini penting buat deteksi tema HP
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import id.antasari.p7_aisyah_230104040117.ui.screen.HomeScreen
import id.antasari.p7_aisyah_230104040117.ui.screen.LoginScreen
import id.antasari.p7_aisyah_230104040117.ui.theme.P7_Aisyah_230104040117Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 1. LOGIKA TEMA (DARK MODE)
            // Kita cek dulu setingan HP user (Dark/Light), jadikan default
            val systemTheme = isSystemInDarkTheme()
            // Variabel ini yang mengontrol warna seluruh aplikasi
            var isAppDarkTheme by remember { mutableStateOf(systemTheme) }

            // 2. TERAPKAN TEMA
            // Kita masukkan variabel 'isAppDarkTheme' ke dalam Tema kita
            P7_Aisyah_230104040117Theme(
                darkTheme = isAppDarkTheme // <--- Ini kuncinya! Kalau true jadi gelap, false jadi terang
            ) {
                // Surface adalah wadah utama aplikasi
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // 3. LOGIKA LOGIN
                    var isLoggedIn by remember { mutableStateOf(false) }

                    if (isLoggedIn) {
                        // 4. MASUK KE HOME (DENGAN MEMBAWA KONTROL TEMA)
                        HomeScreen(
                            isDarkTheme = isAppDarkTheme, // Kirim status tema ke Home -> Settings
                            onThemeChanged = { newThemeValue ->
                                // Fungsi ini akan dipanggil saat tombol Switch di Settings digeser
                                isAppDarkTheme = newThemeValue
                            }
                        )
                    } else {
                        // TAMPILAN LOGIN
                        LoginScreen(
                            onLoginClicked = {
                                isLoggedIn = true
                            }
                        )
                    }
                }
            }
        }
    }
}