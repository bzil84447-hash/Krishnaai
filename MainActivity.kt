package com.krishnaai.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private lateinit var messages: LinearLayout
    private lateinit var input: EditText
    private val bg = Color.rgb(13, 16, 30)
    private val panel = Color.rgb(25, 30, 52)
    private val accent = Color.rgb(139, 110, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(18, 18, 18, 12)
        }
        val header = TextView(this).apply {
            text = "✦  KRISHNA AI\n      Your personal AI assistant"
            setTextColor(Color.WHITE)
            textSize = 21f
            typeface = Typeface.DEFAULT_BOLD
            setPadding(4, 8, 4, 18)
        }
        page.addView(header)

        val scroll = ScrollView(this)
        messages = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, 8, 0, 8)
        }
        scroll.addView(messages)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val welcome = TextView(this).apply {
            text = "नमस्ते! मैं Krishna AI हूँ।\nमुझसे कुछ भी पूछें।"
            setTextColor(Color.WHITE)
            textSize = 17f
            setBackgroundColor(panel)
            setPadding(16, 14, 16, 14)
        }
        messages.addView(welcome)

        val composer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 12, 0, 4)
        }
        input = EditText(this).apply {
            hint = "अपना सवाल लिखें..."
            setHintTextColor(Color.LTGRAY)
            setTextColor(Color.WHITE)
            textSize = 16f
            setSingleLine(true)
            setPadding(14, 8, 14, 8)
            setBackgroundColor(panel)
        }
        composer.addView(input, LinearLayout.LayoutParams(0, 54, 1f))
        val send = Button(this).apply {
            text = "Send"
            setTextColor(Color.WHITE)
            setBackgroundTintList(android.content.res.ColorStateList.valueOf(accent))
            setOnClickListener { sendMessage() }
        }
        composer.addView(send)
        page.addView(composer)
        setContentView(page)
    }

    private fun sendMessage() {
        val question = input.text.toString().trim()
        if (question.isEmpty()) return
        addBubble("आप: $question", true)
        input.setText("")
        addBubble(
            "Krishna AI: आपका मैसेज मिल गया! अभी AI सर्वर कनेक्ट नहीं है। असली AI जवाब चालू करने के लिए सुरक्षित backend/API जोड़ना बाकी है।",
            false
        )
    }

    private fun addBubble(text: String, mine: Boolean) {
        val bubble = TextView(this).apply {
            this.text = text
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(14, 12, 14, 12)
            setBackgroundColor(if (mine) Color.rgb(67, 57, 120) else panel)
        }
        val params = LinearLayout.LayoutParams(
            if (mine) (resources.displayMetrics.widthPixels * 0.82f).toInt() else -1,
            -2
        )
        params.gravity = if (mine) Gravity.END else Gravity.START
        params.setMargins(0, 8, 0, 8)
        messages.addView(bubble, params)
    }
}
