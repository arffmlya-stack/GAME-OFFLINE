
package com.gameoffline.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(10, 12, 30))
        }

        val title = TextView(this).apply {
            text = "🎮 GAME OFFLINE"
            textSize = 30f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        layout.addView(title)

        val subtitle = TextView(this).apply {
            text = "PLAY • ENJOY • EXPLORE"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(subtitle)

        fun addMenuButton(label: String) {
            val button = Button(this).apply {
                text = label
                textSize = 17f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(45, 55, 130))
            }

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                65
            )
            params.setMargins(0, 15, 0, 0)
            layout.addView(button, params)
        }

        addMenuButton("🎮  PLAY GAME")
        addMenuButton("📷  KAMERA HD")
        addMenuButton("🖼️  FOTO & GALERI")
        addMenuButton("🌐  REMOTE CAMERA")
        addMenuButton("⚙️  PENGATURAN")

        setContentView(layout)
    }
}
