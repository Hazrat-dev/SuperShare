package com.supershare.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val navy = Color.rgb(10, 22, 48)
    private val cyan = Color.rgb(0, 190, 220)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = navy
        window.navigationBarColor = navy
        window.decorView.systemUiVisibility = 0

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 36, 28, 24)
            setBackgroundColor(navy)
        }

        val brand = TextView(this).apply {
            text = "SUPER SHARE"
            textSize = 28f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            letterSpacing = 0.12f
        }
        root.addView(brand, matchWrap())

        val tagline = TextView(this).apply {
            text = "Fast • Secure • Offline"
            textSize = 14f
            setTextColor(cyan)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 36)
        }
        root.addView(tagline, matchWrap())

        val status = TextView(this).apply {
            text = "آماده اتصال به دستگاه دیگر"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(12, 22, 12, 22)
            setBackgroundColor(Color.rgb(21, 42, 76))
        }
        root.addView(status, matchWrap())

        val send = actionButton("ارسال فایل", cyan)
        root.addView(send, buttonParams())
        send.setOnClickListener {
            Toast.makeText(this, "بخش انتخاب و ارسال فایل در مرحله بعد اضافه می‌شود.", Toast.LENGTH_LONG).show()
        }

        val receive = actionButton("دریافت فایل", Color.rgb(36, 62, 100))
        root.addView(receive, buttonParams())
        receive.setOnClickListener {
            Toast.makeText(this, "بخش دریافت فایل در مرحله بعد اضافه می‌شود.", Toast.LENGTH_LONG).show()
        }

        val note = TextView(this).apply {
            text = "انتقال مستقیم بین گوشی‌ها، بدون نیاز به اینترنت"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 30, 8, 0)
        }
        root.addView(note, matchWrap())

        setContentView(root)
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun buttonParams() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        58
    ).apply { topMargin = 18 }

    private fun actionButton(label: String, color: Int) = Button(this).apply {
        text = label
        textSize = 17f
        setTextColor(Color.WHITE)
        setBackgroundColor(color)
        isAllCaps = false
    }
}
