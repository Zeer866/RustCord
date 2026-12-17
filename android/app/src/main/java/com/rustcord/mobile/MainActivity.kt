package com.rustcord.mobile

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private external fun nativeAppName(): String

    companion object {
        init {
            System.loadLibrary("rustcord_mobile")
        }
    }

    private lateinit var pageTitle: TextView
    private lateinit var pageDescription: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(24, 25, 34)
        window.navigationBarColor = Color.rgb(24, 25, 34)
        window.decorView.systemUiVisibility = 0

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(28), dp(24), dp(20))
            setBackgroundColor(Color.rgb(31, 32, 43))
        }

        val brand = TextView(this).apply {
            text = nativeAppName()
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
        }
        root.addView(brand, matchWidth(dp(52)))

        val subtitle = TextView(this).apply {
            text = "Android · Lite · ARM64"
            textSize = 14f
            setTextColor(Color.rgb(173, 177, 195))
        }
        root.addView(subtitle, matchWidth(dp(32)))

        val divider = View(this).apply {
            setBackgroundColor(Color.rgb(65, 67, 84))
        }
        val dividerParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(1)
        ).apply { topMargin = dp(18); bottomMargin = dp(22) }
        root.addView(divider, dividerParams)

        pageTitle = TextView(this).apply {
            textSize = 23f
            setTextColor(Color.WHITE)
        }
        root.addView(pageTitle, matchWidth(dp(42)))

        pageDescription = TextView(this).apply {
            textSize = 15f
            setTextColor(Color.rgb(195, 198, 211))
            setPadding(0, dp(8), 0, 0)
        }
        root.addView(pageDescription, matchWidth(dp(100)))

        val spacer = View(this)
        root.addView(spacer, LinearLayout.LayoutParams(1, 0, 1f))

        val navigation = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }
        listOf("Servers", "Messages", "Profile").forEach { tab ->
            val button = Button(this).apply {
                text = tab
                isAllCaps = false
                setOnClickListener { showTab(tab) }
            }
            navigation.addView(
                button,
                LinearLayout.LayoutParams(0, dp(52), 1f)
            )
        }
        root.addView(navigation, matchWidth(dp(56)))

        setContentView(root)
        showTab("Servers")
    }

    private fun showTab(tab: String) {
        when (tab) {
            "Servers" -> {
                pageTitle.text = "Your servers"
                pageDescription.text =
                    "The Android app shell is running. Server sign-in and sync are the next integration milestone."
            }
            "Messages" -> {
                pageTitle.text = "Messages"
                pageDescription.text =
                    "The lightweight messages area is ready for the RustCord session and chat API connection."
            }
            else -> {
                pageTitle.text = "Profile"
                pageDescription.text =
                    "Your account details and secure session settings will appear here after authentication is connected."
            }
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()

    private fun matchWidth(height: Int) = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, height
    )
}
