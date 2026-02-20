package org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.components.BottomNavComponent
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.theme.DelcomTheme

@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold(
        topBar = { TopAppBarComponent(navController = navController, title = "Home", showBackButton = false) },
        bottomBar = { BottomNavComponent(navController = navController) }
    ) { innerPadding ->
        // Gunakan Modifier.padding(innerPadding) agar konten tidak tertutup TopBar/BottomBar
        Box(modifier = Modifier.padding(innerPadding)) {
            HomeUI(onExploreClick = {
                navController.navigate("dessert")
            })
        }
    }
}

@Composable
fun HomeUI(onExploreClick: () -> Unit) {
    // SEMUA konten harus masuk ke dalam Column ini agar tersusun vertikal
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // 1. GREETING
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Halo, Anny! 👋",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Mau cari dessert apa hari ini?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.outline
                )
            }

            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(20.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFFFFB300)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "Gold Member",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 2. BANNER PROMO
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    "Promo IT Del! ✨",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Diskon 20% Macaron khusus mahasiswa. Cukup tunjukkan KTM kamu saat di kasir!",
                    color = Color.White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 3. CATEGORIES (Sekarang sudah di dalam Column utama)
        Text(
            "Kategori Populer",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly // Gunakan SpaceEvenly agar lebih rapi
        ) {
            CategoryItem("🍦", "Es Krim")
            CategoryItem("🍩", "Donat")
            CategoryItem("🍪", "Kue")
            CategoryItem("🍫", "Cokelat")
        }

        // Tambahkan Spacer di bawah agar tidak terlalu mepet dengan BottomBar
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun CategoryItem(emoji: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Card(
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(2.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Box(
                modifier = Modifier.padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 28.sp)
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium
        )
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewHomeUI() {
    DelcomTheme {
        HomeUI(onExploreClick = {})
    }
}
