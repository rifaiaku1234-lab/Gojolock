package id.rifai.gojolock

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val pinCode = "2233"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLockScreen()
    }

    private fun showLockScreen() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(12, 15, 40))
        }

        val title = TextView(this).apply {
            text = "五条悟\nGOJO LOCK"
            textSize = 30f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val subtitle = TextView(this).apply {
            text = "Masukkan PIN untuk membuka layar"
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
            setPadding(0, 24, 0, 24)
        }

        val pin = EditText(this).apply {
            hint = "PIN"
            setSingleLine(true)
            inputType = 2
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
        }

        val button = Button(this).apply {
            text = "BUKA"
            setOnClickListener {
                if (pin.text.toString() == pinCode) {
                    showUnlockedScreen()
                } else {
                    pin.text.clear()
                    Toast.makeText(
                        this@MainActivity,
                        "PIN salah!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(pin, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ))
        layout.addView(button)
        setContentView(layout)
    }

    private fun showUnlockedScreen() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(20, 25, 65))
        }

        val message = TextView(this).apply {
            text = "GOJO SATORU\n\nDomain Expansion!"
            textSize = 28f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val button = Button(this).apply {
            text = "KEMBALI"
            setOnClickListener { showLockScreen() }
        }

        layout.addView(message)
        layout.addView(button)
        setContentView(layout)
    }
}
