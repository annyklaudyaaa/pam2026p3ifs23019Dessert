package org.delcom.pam_2026_p3_ifs23019_dessert.data

import org.delcom.pam_2026_p3_ifs23019_dessert.R

object DummyData {

    fun getDessertData(): List<DessertData> {
        return listOf(

            DessertData(
                nama = "Cheesecake",
                gambar = R.drawable.img_cheesecake,
                deskripsi = "Kue lembut bertekstur creamy dengan rasa keju yang kaya dan sedikit asam.",
                asal = "Yunani / Amerika",
                bahanUtama = "Cream cheese, gula, telur, biskuit",
                tingkatKemanisan = "Sedang",
                kalori = "321 kkal per slice",
                harga = "Rp35.000",
                rating = 4.8
            ),

            DessertData(
                nama = "Brownies",
                gambar = R.drawable.img_brownies,
                deskripsi = "Kue cokelat padat dengan tekstur moist dan rasa manis legit.",
                asal = "Amerika Serikat",
                bahanUtama = "Cokelat, mentega, gula, tepung",
                tingkatKemanisan = "Tinggi",
                kalori = "250 kkal per potong",
                harga = "Rp25.000",
                rating = 4.7
            ),

            DessertData(
                nama = "Churros",
                gambar = R.drawable.img_churros,
                deskripsi = "Camilan manis berbentuk panjang dengan taburan gula dan saus cokelat.",
                asal = "Spanyol",
                bahanUtama = "Tepung, mentega, gula",
                tingkatKemanisan = "Tinggi",
                kalori = "280 kkal per porsi",
                harga = "Rp22.000",
                rating = 4.5
            ),

            DessertData(
                nama = "Donat",
                gambar = R.drawable.img_donat,
                deskripsi = "Kue berbentuk cincin dengan berbagai topping seperti cokelat dan gula halus.",
                asal = "Belanda / Amerika",
                bahanUtama = "Tepung, ragi, gula, mentega",
                tingkatKemanisan = "Tinggi",
                kalori = "270 kkal per pcs",
                harga = "Rp12.000",
                rating = 4.4
            ),

            DessertData(
                nama = "Es Krim",
                gambar = R.drawable.img_eskrim,
                deskripsi = "Dessert dingin dengan berbagai varian rasa seperti cokelat dan vanila.",
                asal = "Tiongkok Kuno",
                bahanUtama = "Susu, gula, krim",
                tingkatKemanisan = "Sedang - Tinggi",
                kalori = "200 kkal per scoop",
                harga = "Rp18.000",
                rating = 4.7
            ),

            DessertData(
                nama = "Klepon",
                gambar = R.drawable.img_klepon,
                deskripsi = "Kue tradisional Indonesia berisi gula merah cair dan balutan kelapa parut.",
                asal = "Indonesia",
                bahanUtama = "Tepung ketan, gula merah, kelapa",
                tingkatKemanisan = "Sedang",
                kalori = "120 kkal per pcs",
                harga = "Rp10.000",
                rating = 4.5
            ),

            DessertData(
                nama = "Macaron",
                gambar = R.drawable.img_macaron,
                deskripsi = "Kue kecil warna-warni dengan tekstur renyah di luar dan lembut di dalam.",
                asal = "Prancis",
                bahanUtama = "Putih telur, almond powder, gula halus",
                tingkatKemanisan = "Tinggi",
                kalori = "100 kkal per pcs",
                harga = "Rp15.000",
                rating = 4.6
            ),

            DessertData(
                nama = "Panna Cotta",
                gambar = R.drawable.img_pannacotta,
                deskripsi = "Dessert Italia berbasis krim dengan tekstur lembut seperti puding.",
                asal = "Italia",
                bahanUtama = "Krim, gula, gelatin",
                tingkatKemanisan = "Rendah - Sedang",
                kalori = "220 kkal per cup",
                harga = "Rp30.000",
                rating = 4.6
            ),

            DessertData(
                nama = "Red Velvet",
                gambar = R.drawable.img_redvelvet,
                deskripsi = "Kue berwarna merah dengan tekstur lembut dan frosting cream cheese.",
                asal = "Amerika",
                bahanUtama = "Cokelat bubuk, buttermilk, cream cheese",
                tingkatKemanisan = "Sedang",
                kalori = "350 kkal per slice",
                harga = "Rp38.000",
                rating = 4.8
            ),

            DessertData(
                nama = "Tiramisu",
                gambar = R.drawable.img_tiramisu,
                deskripsi = "Dessert khas Italia dengan perpaduan kopi, mascarpone, dan bubuk cokelat.",
                asal = "Italia",
                bahanUtama = "Mascarpone, kopi, ladyfinger",
                tingkatKemanisan = "Sedang",
                kalori = "300 kkal per slice",
                harga = "Rp40.000",
                rating = 4.9
            ),

            DessertData(
                nama = "Martabak Manis",
                gambar = R.drawable.img_martabak, // Pastikan file gambar ada
                deskripsi = "Adonan tebal nan lembut dengan berbagai pilihan topping seperti keju, cokelat, dan kacang.",
                asal = "Indonesia",
                bahanUtama = "Tepung terigu, telur, ragi, mentega",
                tingkatKemanisan = "Sangat Tinggi",
                kalori = "400 kkal per slice",
                harga = "Rp25.000",
                rating = 4.9
            ),

            DessertData(
                nama = "Mochi",
                gambar = R.drawable.img_mochi,
                deskripsi = "Kue bulat kenyal dari tepung ketan dengan isian manis seperti kacang merah atau es krim.",
                asal = "Jepang",
                bahanUtama = "Tepung ketan, gula, air",
                tingkatKemanisan = "Sedang",
                kalori = "100 kkal per pcs",
                harga = "Rp10.000",
                rating = 4.6
            ),

            DessertData(
                nama = "Crème Brûlée",
                gambar = R.drawable.img_cremebrulee,
                deskripsi = "Puding custard lembut dengan lapisan gula karamel renyah di atasnya yang dibakar.",
                asal = "Prancis",
                bahanUtama = "Krim, kuning telur, gula, vanila",
                tingkatKemanisan = "Sedang",
                kalori = "300 kkal per cup",
                harga = "Rp45.000",
                rating = 4.7
            ),

            DessertData(
                nama = "Gelato",
                gambar = R.drawable.img_gelato,
                deskripsi = "Es krim khas Italia yang lebih padat dan rendah lemak namun sangat creamy.",
                asal = "Italia",
                bahanUtama = "Susu, gula, perasa alami",
                tingkatKemanisan = "Sedang",
                kalori = "150 kkal per scoop",
                harga = "Rp25.000",
                rating = 4.8
            ),

            DessertData(
                nama = "Apple Pie",
                gambar = R.drawable.img_applepie,
                deskripsi = "Pai renyah dengan isian potongan apel manis yang dibumbui kayu manis yang harum.",
                asal = "Inggris / Amerika",
                bahanUtama = "Apel, tepung terigu, mentega, kayu manis",
                tingkatKemanisan = "Sedang",
                kalori = "230 kkal per slice",
                harga = "Rp28.000",
                rating = 4.5
            )
        )
    }
}
