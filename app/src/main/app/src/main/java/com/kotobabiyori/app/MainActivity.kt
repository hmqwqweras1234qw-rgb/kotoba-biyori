package com.kotobabiyori.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val members = listOf(
        "시온", "리쿠", "유우시",
        "재희", "료", "사쿠야"
    )

    private val descriptions = listOf(
        "초중급 일본어",
        "중고급 일본어",
        "중고급 일본어",
        "초중급 일본어",
        "중고급 일본어",
        "중고급 일본어"
    )

    private val cream = Color.rgb(250, 247, 239)
    private val green = Color.rgb(166, 195, 174)
    private val dark = Color.rgb(65, 78, 68)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(cream)
            setPadding(24, 32, 24, 16)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val title = TextView(this).apply {
            text = "ことば日和"
            textSize = 30f
            setTextColor(dark)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "일본어로 함께하는 하루"
            textSize = 14f
            setTextColor(Color.GRAY)
            setPadding(0, 8, 0, 28)
        }
        content.addView(subtitle)

        val pattern = TextView(this).apply {
            text = "TODAY'S PATTERN\n\n〜したい\n\n~하고 싶어\n\n日本に行きたい。\n일본에 가고 싶어."
            textSize = 19f
            setTextColor(dark)
            setPadding(22, 22, 22, 22)
            setBackgroundColor(Color.rgb(229, 239, 229))
        }
        content.addView(pattern)

        addSection(content, "1:1 채팅")

        members.forEachIndexed { index, member ->
            val item = TextView(this).apply {
                text = "●  $member       ${descriptions[index]}       ›"
                textSize = 17f
                setTextColor(dark)
                setPadding(16, 20, 12, 20)
                setBackgroundColor(Color.WHITE)
                setOnClickListener {
                    openChat(member, descriptions[index])
                }
            }

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 5, 0, 5)
            content.addView(item, params)
        }

        addSection(content, "함께하기")

        val group = TextView(this).apply {
            text = "👥  우리들의 단톡방       ›"
            textSize = 17f
            setTextColor(dark)
            setPadding(18, 22, 18, 22)
            setBackgroundColor(Color.rgb(239, 231, 223))
            setOnClickListener {
                openChat("우리들의 단톡방", "여섯 멤버와 함께하는 대화")
            }
        }
        content.addView(group)

        scroll.addView(content)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        val bottom = TextView(this).apply {
            text = "⌂ 홈          💬 채팅          📖 표현          ↻ 복습"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(dark)
            setPadding(0, 20, 0, 12)
        }
        root.addView(bottom)

        setContentView(root)
    }

    private fun addSection(parent: LinearLayout, text: String) {
        val heading = TextView(this).apply {
            this.text = text
            textSize = 21f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(dark)
            setPadding(0, 28, 0, 12)
        }
        parent.addView(heading)
    }

    private fun openChat(member: String, level: String) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(cream)
            setPadding(22, 28, 22, 20)
        }

        val header = TextView(this).apply {
            text = "‹  $member\n$level"
            textSize = 22f
            setTextColor(dark)
            setPadding(0, 0, 0, 24)
        }
        layout.addView(header)

        val message = TextView(this).apply {
            text = "$member\nこんにちは！今日は何してた？ 😊"
            textSize = 17f
            setTextColor(dark)
            setPadding(16, 18, 16, 18)
            setBackgroundColor(Color.WHITE)
        }
        layout.addView(message)

        val input = EditText(this).apply {
            hint = "일본어로 메시지 입력하기"
            textSize = 16f
        }

        layout.addView(
            input,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        )

        val send = Button(this).apply {
            text = "보내기"
            setOnClickListener {
                val text = input.text.toString()
                if (text.isNotBlank()) {
                    message.text = "$member\nこんにちは！今日は何してた？ 😊\n\n나\n$text"
                    input.text.clear()
                }
            }
        }
        layout.addView(send)

        val back = Button(this).apply {
            text = "홈으로 돌아가기"
            setOnClickListener { showHome() }
        }
        layout.addView(back)

        setContentView(layout)
    }
}
