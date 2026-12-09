package com.lin.preloved

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView // <-- 1. TAMBAHAN: biar bisa panggil foto
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

// 1. Data barang cuma ditulis di sini, 1x aja!
// DITAMBAHIN: val gambar: Int buat nyimpen foto tiap barang
data class Barang(val nama: String, val harga: String, val kondisi: String, val gambar: Int)

class MainActivity : Activity() {

    private val listBarang = listOf(
        // DITAMBAHIN: R.drawable.xxx di belakang tiap barang
        Barang("Crewneck Putih", "Rp 45.000", "Like New", R.drawable.crewneck),
        Barang("Kemeja Oversize", "Rp 60.000", "Good", R.drawable.kemeja),
        Barang("Tas Tote Canvas", "Rp 35.000", "Like New", R.drawable.tas),
        Barang("Jeans High Waist", "Rp 75.000", "Good", R.drawable.jeans)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    // 2. Fungsi bikin teks, dipakai berkali-kali, gak usah ngetik ulang
    private fun buatTeks(teks: String, ukuran: Float = 16f, tebal: Boolean = false): TextView {
        return TextView(this).apply {
            text = teks
            textSize = ukuran
            if (tebal) setTypeface(null, android.graphics.Typeface.BOLD)
            setPadding(20, 20, 20, 20)
        }
    }

    // TAMBAHAN BARU: Fungsi bikin gambar, dipakai berkali-kali
    private fun buatGambar(gambar: Int): ImageView {
        return ImageView(this).apply {
            setImageResource(gambar)
            layoutParams = LinearLayout.LayoutParams(500, 500).apply {
                gravity = Gravity.CENTER
            }
            setPadding(20, 20, 20, 20)
            scaleType = ImageView.ScaleType.CENTER_CROP
        }
    }

    // 3. Fungsi bikin 1 kartu barang, dipakai buat 4 barang
    // DIUBAH: dari TextView jadi LinearLayout biar bisa ada foto + teks
    private fun buatKartuBarang(barang: Barang): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.WHITE)
            setPadding(20, 20, 20, 20)
            // TAMBAHAN: Masukkin gambar ke 4 barang di sini
            addView(buatGambar(barang.gambar))
            addView(TextView(context).apply {
                text = "\n${barang.nama}\n${barang.harga}\nKondisi: ${barang.kondisi}"
                textSize = 16f
            })
            setOnClickListener { showDetail(barang) }
        }
    }

    private fun showHome() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.parseColor("#FCE4EC"))
        }

        // TAMBAHAN: Banner profil di atas Home, kayak yang dilingkari hijau tadi
        layout.addView(buatGambar(R.drawable.profil))

        layout.addView(buatTeks("🌸 PrelovedByLin", 24f, true))
        layout.addView(buatTeks("Barang preloved pilihan, masih bagus!"))

        val tombolProfil = Button(this).apply {
            text = "LIHAT PROFIL TOKO"
            setOnClickListener { showProfile() }
        }
        layout.addView(tombolProfil)

        // 4. Ini yang bikin gak ngulang: 1 perulangan buat 4 barang!
        for (barang in listBarang) {
            layout.addView(buatKartuBarang(barang))
        }

        val scroll = ScrollView(this).apply { addView(layout) }
        setContentView(scroll)
    }

    private fun showDetail(barang: Barang) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 30, 30, 30)
            setBackgroundColor(Color.parseColor("#FCE4EC"))
            gravity = Gravity.CENTER
        }

        layout.addView(buatTeks("Detail Barang", 22f, true))
        // TAMBAHAN: Foto barang muncul di Detail juga
        layout.addView(buatGambar(barang.gambar))
        layout.addView(buatTeks("\n${barang.nama}\n${barang.harga}\nKondisi: ${barang.kondisi}", 18f))
        layout.addView(buatTeks("Stok: Tersedia\nPengiriman: Medan"))

        val tombolOrder = Button(this).apply {
            text = "ORDER SEKARANG"
            setOnClickListener { showOrder(barang) }
        }
        layout.addView(tombolOrder)

        val tombolKembali = Button(this).apply {
            text = "KEMBALI"
            setOnClickListener { showHome() }
        }
        layout.addView(tombolKembali)

        setContentView(layout)
    }

    private fun showOrder(barang: Barang) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 30, 30, 30)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#FCE4EC"))
        }
        layout.addView(buatTeks("Order Berhasil! 🎉", 22f, true))
        layout.addView(buatTeks("Kamu order:\n${barang.nama}\n${barang.harga}"))
        layout.addView(buatTeks("Silakan chat penjual di WhatsApp ya!"))

        val tombolKembali = Button(this).apply {
            text = "KEMBALI KE HOME"
            setOnClickListener { showHome() }
        }
        layout.addView(tombolKembali)
        setContentView(layout)

    private fun showProfile() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 30, 30, 30)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#FCE4EC"))
        }
        layout.addView(buatTeks("Profil Toko", 22f, true))
        // TAMBAHAN: Panggil foto profil di sini
        layout.addView(buatGambar(R.drawable.profil))
        layout.addView(buatTeks("🌸 PrelovedByLin\nMedan, Indonesia\nPreloved murah, masih like new!"))
        val tombolKembali = Button(this).apply {
            text = "KEMBALI"
            setOnClickListener { showHome() }
        }
        layout.addView(tombolKembali)
        setContentView(layout)
    }
}