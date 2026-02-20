package org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.delcom.pam_2026_p3_ifs23019_dessert.data.DummyData
import org.delcom.pam_2026_p3_ifs23019_dessert.data.DessertData
import org.delcom.pam_2026_p3_ifs23019_dessert.helper.RouteHelper
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.components.LoadingUI
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.components.TopAppBarComponent
import org.delcom.pam_2026_p3_ifs23019_dessert.ui.theme.theme.DelcomTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun DessertDetailScreen(
    navController: NavHostController,
    dessertName: String
) {
    var dessert by remember { mutableStateOf<DessertData?>(null) }

    LaunchedEffect(dessertName) {
        dessert = DummyData.getDessertData().find { it.nama == dessertName }
        if (dessert == null) {
            RouteHelper.back(navController)
        }
    }

    Scaffold(
        topBar = {
            if (dessert != null) {
                TopAppBarComponent(navController = navController, title = dessertName,)
            }
        },
        bottomBar = {
            // Tombol aksi di bawah
            if (dessert != null) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shadowElevation = 8.dp
                ) {
                    Button(
                        onClick = { /* Handle Order */ },
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Pesan Sekarang - ${dessert?.harga}", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { innerPadding ->
        if (dessert != null) {
            Box(modifier = Modifier.padding(innerPadding)) {
                DessertDetailUI(dessert = dessert!!)
            }
        } else {
            LoadingUI()
        }
    }
}

@Composable
fun DessertDetailUI(dessert: DessertData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // 1. Gambar Utama (Full Width)
        Image(
            painter = painterResource(id = dessert.gambar),
            contentDescription = dessert.nama,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(20.dp)) {
            // 2. Judul dan Rating Ringkas
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = dessert.nama,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(18.dp))
                        Text(text = dessert.rating.toString(), fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 4.dp))
                    }
                }
            }

            Text(
                text = "Kategori: Dessert Manis",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 3. Info Cards Group
            DetailCard(title = "Tentang Hidangan", content = dessert.deskripsi)

            Spacer(modifier = Modifier.height(8.dp))

            // 4. Spesifikasi Produk dengan Ikon
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Informasi Lengkap", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                    InfoIconRow(icon = Icons.Default.LocationOn, label = "Asal", value = dessert.asal)
                    InfoIconRow(icon = Icons.Default.Menu, label = "Bahan Utama", value = dessert.bahanUtama)
                    InfoIconRow(icon = Icons.Default.Info, label = "Kemanisan", value = dessert.tingkatKemanisan)
                    InfoIconRow(icon = Icons.Default.Star, label = "Energi", value = dessert.kalori)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun InfoIconRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = label, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.outline)
        Text(text = value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.outline)
        Text(text = value, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DetailCard(title: String, content: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            Text(text = content, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDessertDetailUI() {
    DelcomTheme {
        // Asumsi DummyData memiliki fungsi getDessertData()
        val sample = DessertData(
            nama = "Chocolate Cake",
            gambar = android.R.drawable.ic_menu_gallery, // Placeholder
            deskripsi = "Kue cokelat lembut dengan lapisan ganache premium.",
            asal = "Prancis",
            bahanUtama = "Cokelat, Tepung, Telur",
            tingkatKemanisan = "Tinggi",
            kalori = "350 kkal",
            harga = "Rp 45.000",
            rating = 4.8
        )
        DessertDetailUI(dessert = sample)
    }
}