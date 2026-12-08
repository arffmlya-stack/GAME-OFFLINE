
package com.gameoffline.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMenu()
    }

    private fun showMenu() {
        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 35, 25, 35)
            setBackgroundColor(Color.rgb(10, 12, 30))
        }

        scroll.addView(layout)

        val title = TextView(this).apply {
            text = "🎮 GAME OFFLINE"
            textSize = 30f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }
        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "PLAY • ENJOY • EXPLORE"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        layout.addView(subtitle)

        addButton(layout, "🐍 GAME SNAKE") {
            showSnake()
        }

        addButton(layout, "🏎️ GAME RACING") {
            message("Game Racing akan dibuat berikutnya")
        }

        addButton(layout, "🚀 SPACE SHOOTER") {
            message("Space Shooter akan dibuat berikutnya")
        }

        addButton(layout, "🧩 GAME PUZZLE") {
            message("Game Puzzle akan dibuat berikutnya")
        }

        addButton(layout, "📷 KAMERA HD") {
            message("Kamera sedang disiapkan")
        }

        addButton(layout, "🖼️ FOTO & GALERI") {
            message("Galeri sedang disiapkan")
        }

        addButton(layout, "🌐 REMOTE CAMERA") {
            message("Remote Camera sedang disiapkan")
        }

        addButton(layout, "⚙️ PENGATURAN") {
            message("Pengaturan sedang disiapkan")
        }

        setContentView(scroll)
    }

    private fun addButton(
        layout: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 17f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(45, 55, 130))
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            65
        )

        params.setMargins(0, 12, 0, 0)
        layout.addView(button, params)
    }

    private fun showSnake() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(10, 12, 30))
        }

        val back = Button(this).apply {
            text = "⬅ KEMBALI"
            setOnClickListener { showMenu() }
        }

        layout.addView(back)

        val webView = WebView(this).apply {
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()
            loadUrl("file:///android_asset/snake.html")
        }

        layout.addView(
            webView,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(layout)
    }

    private fun message(text: String) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    }
}
