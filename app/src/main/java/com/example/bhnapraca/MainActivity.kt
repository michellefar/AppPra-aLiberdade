package com.example.bhnapraca

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn1 = findViewById<Button>(R.id.btnCuriosidade1)
        btn1.setOnClickListener {
            val intent = Intent(this, Curiosidade1Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnCuriosidade2).setOnClickListener {
            val intent = Intent(this, Curiosidade2Activity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnCuriosidade3).setOnClickListener {
            val intent = Intent(this, Curiosidade3Activity::class.java)
            startActivity(intent)
        }


        findViewById<Button>(R.id.btnCuriosidade4).setOnClickListener {
            val intent = Intent(this, Curiosidade4Activity::class.java)
            startActivity(intent)
        }
    }
}