
package com.gameoffline.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.webkit.WebView
import android.webkit.WebViewClient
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
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(24, 35, 24, 35)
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
            text = "PILIH PERMAINAN FAVORITMU"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        layout.addView(subtitle)

        addCard(layout, "🐍", "SNAKE GAME") {
            showSnake()
        }

        addCard(layout, "🏎️", "RACING GAME") {
            message("Racing akan segera dibuat")
        }

        addCard(layout, "🚀", "SPACE SHOOTER") {
            message("Space Shooter akan segera dibuat")
        }

        addCard(layout, "🧩", "PUZZLE GAME") {
            message("Puzzle akan segera dibuat")
        }

        addCard(layout, "📷", "KAMERA HD") {
            message("Kamera sedang disiapkan")
        }

        addCard(layout, "🖼️", "FOTO & GALERI") {
            message("Galeri sedang disiapkan")
        }

        addCard(layout, "🌐", "REMOTE CAMERA") {
            message("Remote Camera sedang disiapkan")
        }

        setContentView(scroll)
    }

    private fun addCard(
        layout: LinearLayout,
        icon: String,
        label: String,
        action: () -> Unit
    ) {
        val card = TextView(this).apply {
            text = "$icon     $label"
            textSize = 22f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER_VERTICAL
            setPadding(25, 15, 15, 15)

            background = GradientDrawable().apply {
                setColor(Color.WHITE)
                cornerRadius = 22f
            }

            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            85
        )

        params.setMargins(0, 18, 0, 0)
        layout.addView(card, params)
    }

    private fun showSnake() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(10, 12, 30))
        }

        val back = TextView(this).apply {
            text = "⬅ KEMBALI KE MENU"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(10, 15, 10, 15)
            setOnClickListener { showMenu() }
        }

        layout.addView(back)

        val web = WebView(this).apply {
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()
            loadUrl("file:///android_asset/snake.html")
        }

        layout.addView(
            web,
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
