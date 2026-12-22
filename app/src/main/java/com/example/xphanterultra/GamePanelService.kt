package com.example.xphanterultra

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class GamePanelService : Service() {
    private lateinit var wm: WindowManager
    private var view: LinearLayout? = null
    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            setBackgroundColor(0xEE101827.toInt())
        }
        box.addView(TextView(this).apply {
            text = "X PHANTER ULTRA  •  GAME PANEL"
            setTextColor(0xFF6DE7FF.toInt()); textSize = 13f
        })
        box.addView(TextView(this).apply {
            text = "Gaming overlay aktif"
            setTextColor(Color.WHITE); textSize = 12f
        })
        box.addView(Button(this).apply {
            text = "Tutup panel"
            setOnClickListener { stopSelf() }
        })
        val type = if (android.os.Build.VERSION.SDK_INT >= 26)
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
        else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            type,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.TOP or Gravity.END; x = 18; y = 140 }
        view = box
        wm.addView(box, params)
    }
    override fun onDestroy() {
        view?.let { try { wm.removeView(it) } catch (_: Exception) {} }
        view = null
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}