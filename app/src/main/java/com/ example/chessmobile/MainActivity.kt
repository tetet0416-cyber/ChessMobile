package com.example.chessmobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.Button
import android.widget.LinearLayout
import android.graphics.Color
import android.view.Gravity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            setPadding(50, 50, 50, 50)
        }

        val textView = TextView(this).apply {
            text = "Chess Engine Ready\n(Models loaded)"
            setTextColor(Color.GREEN)
            textSize = 24f
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "Start Capture"
            setOnClickListener {
                text = "Capture Started..."
            }
        }

        layout.addView(textView)
        layout.addView(button)
        setContentView(layout)
    }
}
