
package com.mytvhome.launcher

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.KeyEvent
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())
    private lateinit var clock: TextView

    private val updateClock = object : Runnable {
        override fun run() {
            val now = Date()
            clock.text = SimpleDateFormat("hh:mm", Locale.getDefault()).format(now)
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(10, 12, 22)
        window.navigationBarColor = Color.rgb(10, 12, 22)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(45, 35, 45, 30)
            gravity = Gravity.TOP
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(12, 17, 34),
                    Color.rgb(20, 27, 48),
                    Color.rgb(8, 11, 22)
                )
            )
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = TextView(this).apply {
            text = "MYTVHOME"
            textSize = 23f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            letterSpacing = 0.12f
        }

        val spacer = View(this)
        clock = TextView(this).apply {
            textSize = 38f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }

        top.addView(logo)
        top.addView(spacer, LinearLayout.LayoutParams(0, 1, 1f))
        top.addView(clock)
        root.addView(top)

        val date = TextView(this).apply {
            text = SimpleDateFormat(
                "EEEE, dd MMMM yyyy",
                Locale.getDefault()
            ).format(Date())
            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(0, 5, 0, 20)
        }
        root.addView(date)

        val weather = TextView(this).apply {
            text = "☀  Weather  •  Set your location in Settings"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(0, 5, 0, 25)
        }
        root.addView(weather)

        val heading = TextView(this).apply {
            text = "Your Entertainment"
            textSize = 25f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 10, 0, 18)
        }
        root.addView(heading)

        val grid = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val apps = listOf(
            "▶\nYouTube",
            "▣\nNetflix",
            "♫\nMusic",
            "⚙\nSettings"
        )

        for (app in apps) {
            val card = TextView(this).apply {
                text = app
                textSize = 19f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                isFocusable = true
                isFocusableInTouchMode = true
                background = GradientDrawable().apply {
                    setColor(Color.rgb(39, 49, 72))
                    cornerRadius = 22f
                    setStroke(2, Color.rgb(75, 95, 130))
                }
                setOnFocusChangeListener { view, focused ->
                    view.scaleX = if (focused) 1.07f else 1f
                    view.scaleY = if (focused) 1.07f else 1f
                    view.alpha = if (focused) 1f else 0.85f
                }
                setOnClickListener {
                    val name = app.substringAfter("\n")
                    Toast.makeText(
                        this@MainActivity,
                        "$name selected",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            val params = LinearLayout.LayoutParams(
                0, 125, 1f
            )
            params.setMargins(7, 5, 7, 5)
            grid.addView(card, params)
        }

        root.addView(grid)

        val bottom = TextView(this).apply {
            text = "MYTVHOME  •  Premium TV Experience"
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 40, 0, 0)
        }
        root.addView(bottom)

        setContentView(root)
        grid.getChildAt(0).requestFocus()
        handler.post(updateClock)
    }

    override fun onDestroy() {
        handler.removeCallbacks(updateClock)
        super.onDestroy()
    }
}
