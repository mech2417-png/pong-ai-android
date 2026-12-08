
package com.pongai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var running = false
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(255, 245, 160))
        }

        status = TextView(this).apply {
            text = "Pong AI Ready"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val start = Button(this).apply {
            text = "START"
            setOnClickListener {
                running = true
                status.text = "Practice mode running"
            }
        }

        val pause = Button(this).apply {
            text = "PAUSE"
            setOnClickListener {
                running = false
                status.text = "Paused"
            }
        }

        val resume = Button(this).apply {
            text = "RESUME"
            setOnClickListener {
                running = true
                status.text = "Practice mode running"
            }
        }

        layout.addView(status)
        layout.addView(start)
        layout.addView(pause)
        layout.addView(resume)

        setContentView(layout)
    }
}
