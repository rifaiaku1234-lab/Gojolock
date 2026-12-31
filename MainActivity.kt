package id.rifai.gojolock

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.content.Context
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val pin = StringBuilder()
    private lateinit var pinDisplay: TextView
    private lateinit var message: TextView
    private lateinit var keypad: GridLayout
    private lateinit var lockScreen: LinearLayout
    private lateinit var unlockedScreen: LinearLayout
    private val correctPin = "2233"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        showLockScreen()
    }

    private fun background(colors: IntArray, radius: Float = 28f): GradientDrawable {
        return GradientDrawable(GradientDrawable.Orientation.TL_BR, colors).apply {
            cornerRadius = radius
        }
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) setTypeface(Typeface.DEFAULT, Typeface.BOLD)
        }
    }

    private fun showLockScreen() {
        lockScreen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(26, 24, 26, 24)
            background = background(intArrayOf(Color.rgb(4, 8, 31), Color.rgb(18, 35, 91), Color.rgb(3, 8, 25)), 0f)
        }

        val top = text("GOJO SATORU", 31f, Color.WHITE, true)
        lockScreen.addView(top, LinearLayout.LayoutParams(-1, 58))

        val art = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = background(intArrayOf(Color.rgb(25, 60, 140), Color.rgb(7, 13, 43)), 32f)
            setPadding(14, 24, 14, 24)
        }
        art.addView(text("✦", 35f, Color.rgb(104, 218, 255), true))
        art.addView(text("白", 76f, Color.WHITE, true))
        art.addView(text("INFINITE BLUE", 14f, Color.rgb(100, 211, 255), true))
        art.addView(text("THE STRONGEST", 12f, Color.LTGRAY))
        lockScreen.addView(art, LinearLayout.LayoutParams(-1, 220).apply {
            setMargins(0, 12, 0, 22)
        })

        lockScreen.addView(text("Masukkan kode untuk membuka", 16f, Color.WHITE))
        pinDisplay = text("○  ○  ○  ○", 26f, Color.WHITE, true)
        lockScreen.addView(pinDisplay, LinearLayout.LayoutParams(-1, 54))
        message = text("", 13f, Color.rgb(255, 130, 160))
        lockScreen.addView(message, LinearLayout.LayoutParams(-1, 28))

        keypad = GridLayout(this).apply {
            columnCount = 3
            rowCount = 4
            useDefaultMargins = true
        }
        val keys = listOf("1","2","3","4","5","6","7","8","9","⌫","0","OK")
        for (key in keys) {
            val button = Button(this).apply {
                text = key
                textSize = 19f
                setTextColor(Color.WHITE)
                background = background(intArrayOf(Color.rgb(33, 54, 108), Color.rgb(19, 34, 75)), 22f)
                setOnClickListener { handleKey(key) }
            }
            keypad.addView(button, GridLayout.LayoutParams().apply {
                width = 0
                height = dp(54)
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(dp(4), dp(4), dp(4), dp(4))
            })
        }
        lockScreen.addView(keypad, LinearLayout.LayoutParams(-1, dp(250)))
        lockScreen.addView(text("Prank visual • PIN: 2233", 11f, Color.rgb(145, 170, 220)))
        setContentView(lockScreen)
    }

    private fun handleKey(key: String) {
        message.text = ""
        when (key) {
            "⌫" -> if (pin.isNotEmpty()) pin.deleteCharAt(pin.length - 1)
            "OK" -> {
                if (pin.toString() == correctPin) {
                    pin.clear()
                    showUnlockedScreen()
                    return
                } else {
                    pin.clear()
                    message.text = "Kode salah, coba lagi"
                }
            }
            else -> if (pin.length < 4) pin.append(key)
        }
        pinDisplay.text = when (pin.length) {
            0 -> "○  ○  ○  ○"
            1 -> "●  ○  ○  ○"
            2 -> "●  ●  ○  ○"
            3 -> "●  ●  ●  ○"
            else -> "●  ●  ●  ●"
        }
    }

    private fun showUnlockedScreen() {
        unlockedScreen = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            background = background(intArrayOf(Color.rgb(4, 32, 28), Color.rgb(4, 12, 28)), 0f)
        }
        unlockedScreen.addView(text("✓", 64f, Color.rgb(72, 225, 151), true))
        unlockedScreen.addView(text("GOJO HILANG!", 30f, Color.WHITE, true))
        unlockedScreen.addView(text("Kode benar. Layar prank selesai 😂", 16f, Color.rgb(196, 220, 230)))
        val back = Button(this).apply {
            text = "TAMPILKAN GOJO LAGI"
            setTextColor(Color.WHITE)
            background = background(intArrayOf(Color.rgb(37, 111, 207), Color.rgb(31, 64, 145)), 22f)
            setOnClickListener { pin.clear(); showLockScreen() }
        }
        unlockedScreen.addView(back, LinearLayout.LayoutParams(-1, dp(58)).apply {
            setMargins(0, dp(26), 0, 0)
        })
        setContentView(unlockedScreen)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
