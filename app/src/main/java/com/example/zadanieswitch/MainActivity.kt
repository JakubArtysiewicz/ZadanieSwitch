package com.example.zadanieswitch

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        var dzialania = "Włączone: "

        val swiatlo = findViewById<Switch>(R.id.switch1)
        val ogrzewanie = findViewById<Switch>(R.id.switch2)
        val nocny = findViewById<Switch>(R.id.switch3)

        if (swiatlo.isChecked) {
            dzialania += "Światła "
        }

        if (ogrzewanie.isChecked) {
            dzialania += "Ogrzewanie "
        }

        if (nocny.isChecked) {
            dzialania += "Tryb Nocny "
        }

        if (dzialania == "Włączone: ") {
            dzialania = "Wszystko wyłączone"
        }

        findViewById<Button>(R.id.button).setOnClickListener {
            nocny.setChecked(false)
            swiatlo.setChecked(false)
            ogrzewanie.setChecked(false)
        }

        val tlo = findViewById<View>(R.id.main)
        val tytul = findViewById<TextView>(R.id.textView)
        val status = findViewById<TextView>(R.id.textView4)

        val napisy = listOf(
            tytul,
            status,
            findViewById<Switch>(R.id.switch1),
            findViewById<Switch>(R.id.switch2),
            nocny
        )

        nocny.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                tlo.setBackgroundColor(Color.parseColor("#FF263238"))

                napisy.forEach {
                    it.setTextColor(Color.WHITE)
                }

            } else {
                tlo.setBackgroundColor(Color.parseColor("#FFFFF8E1"))

                napisy.forEach {
                    it.setTextColor(Color.BLACK)
                }
            }
        }

        findViewById<TextView>(R.id.textView4).text = dzialania
    }
}