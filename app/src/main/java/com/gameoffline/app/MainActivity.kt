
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

class MainActivity : Activity() {

    private val bg = Color.rgb(10, 12, 30)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showMenu()
    }

    private fun showMenu() {
        val scroll = ScrollView(this)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(25, 35, 25, 35)
            gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(bg)
        }

        scroll.addView(layout)

        val title = TextView(this).apply {
            text = "GAME OFFLINE"
            textSize = 30f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }
        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "PILIH PERMAINAN"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        layout.addView(subtitle)

        addMenu(layout, "SNAKE GAME") {
            showSnake()
        }

        addMenu(layout, "RACING GAME") {
            showMessage("Racing akan segera dibuat")
        }

        addMenu(layout, "SPACE SHOOTER") {
            showMessage("Space Shooter akan segera dibuat")
        }

        addMenu(layout, "PUZZLE GAME") {
            showMessage("Puzzle akan segera dibuat")
        }

        addMenu(layout, "KAMERA HD") {
            showMessage("Kamera sedang disiapkan")
        }

        addMenu(layout, "FOTO DAN GALERI") {
            showMessage("Galeri sedang disiapkan")
        }

        addMenu(layout, "REMOTE CAMERA") {
            showMessage("Remote Camera sedang disiapkan")
        }

        setContentView(scroll)
    }

    private fun addMenu(
        layout: LinearLayout,
        label: String,
        action: () -> Unit
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 18f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(35, 75, 160))
            isAllCaps = false
            setOnClickListener { action() }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            75
        )

        params.setMargins(0, 18, 0, 0)
        layout.addView(button, params)
    }

    private fun showSnake() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val back = Button(this).apply {
            text = "KEMBALI KE MENU"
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

    private fun showMessage(text: String) {
        android.widget.Toast.makeText(
            this,
            text,
            android.widget.Toast.LENGTH_SHORT
        ).show()
    }
}

