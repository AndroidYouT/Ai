package com.example.xphanterultra

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.*

class MainActivity : Activity() {
    private lateinit var status: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val panel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 34, 24, 24)
            setBackgroundColor(0xFF090D18.toInt())
        }
        fun text(s: String, size: Float, color: Int = 0xFFFFFFFF.toInt()) =
            TextView(this).apply { text = s; textSize = size; setTextColor(color); setPadding(0, 8, 0, 12) }
        panel.addView(text("X PHANTER  ULTRA", 27f, 0xFF6DE7FF.toInt()))
        panel.addView(text("ROOT GAMING CONTROL CENTER", 11f, 0xFF8C9AB5.toInt()))
        status = text("Memeriksa akses root…", 14f, 0xFFFFC857.toInt())
        panel.addView(status)
        panel.addView(text("GAME MODE", 13f, 0xFF6DE7FF.toInt()))
        panel.addView(text("Pilih profil untuk mengatur perilaku aplikasi. Perubahan kernel hanya dilakukan jika perangkat menyediakan antarmuka yang dikenali.", 13f, 0xFFB7C3D9.toInt()))
        listOf("PERFORMANCE", "BALANCED", "BATTERY SAVER").forEach { label ->
            val b = Button(this).apply { text = label; isAllCaps = false }
            b.setOnClickListener { status.text = "Profil $label dipilih. Tidak semua kernel mendukung perubahan governor." }
            panel.addView(b)
        }
        panel.addView(text("FLOATING GAME PANEL", 13f, 0xFF6DE7FF.toInt()))
        val overlay = Button(this).apply { text = "Aktifkan panel mengambang"; isAllCaps = false }
        overlay.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
            } else startService(Intent(this, GamePanelService::class.java))
        }
        panel.addView(overlay)
        val rootCheck = Button(this).apply { text = "Periksa akses root"; isAllCaps = false }
        rootCheck.setOnClickListener { checkRoot() }
        panel.addView(rootCheck)
        panel.addView(text("Catatan: FPS unlock, GPU overclock, dan pengubahan thermal tidak dijanjikan. Dukungan bergantung pada game, driver, kernel, dan perangkat.", 12f, 0xFF8794AA.toInt()))
        setContentView(ScrollView(this).apply { addView(panel) })
        checkRoot()
    }
    private fun checkRoot() {
        Thread {
            val result = RootAccess.run("id")
            runOnUiThread {
                status.text = if (result.contains("uid=0")) "ROOT TERDETEKSI • Magisk/KernelSU compatible" else "ROOT TIDAK TERDETEKSI • Fitur root tidak aktif"
            }
        }.start()
    }
}