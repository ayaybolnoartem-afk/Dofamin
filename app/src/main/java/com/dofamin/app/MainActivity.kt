package com.dofamin.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Switch
import android.widget.ScrollView

class MainActivity : Activity() {
    private val purple = Color.rgb(130, 75, 220)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(18, 16, 25))
        }

        val heading = TextView(this).apply {
            text = "DOFAMIN"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        page.addView(heading)

        val subtitle = TextView(this).apply {
            text = "ESP DEMO"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }
        page.addView(subtitle)

        listOf("Box", "Nick", "HP", "Weapon", "Line").forEach { name ->
            val toggle = Switch(this).apply {
                text = name
                textSize = 17f
                setTextColor(Color.WHITE)
                isChecked = true
                setPadding(4, 12, 4, 12)
            }
            page.addView(toggle)
        }

        val note = TextView(this).apply {
            text = "Автономная демонстрация интерфейса. Не подключается к Standoff 2."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 24, 0, 0)
        }
        page.addView(note)

        scroll.addView(page)
        setContentView(scroll)
    }
}
