package com.example.bhnapraca

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Curiosidade2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_curiosidade2)

        val txtCuriosidade = findViewById<TextView>(R.id.txtCuriosidade)
        txtCuriosidade.text = "\uD83C\uDF3A JARDINS DA PRAÇA\n" +
                "\n" +
                "Estilo francês: Os jardins da praça seguem o estilo dos jardins clássicos franceses, com canteiros geométricos, fontes e palmeiras imperiais.\n" +
                "\n" +
                "Espécies variadas: O paisagismo mistura espécies nativas e exóticas, como ipês, magnólias e palmeiras, que deixam a praça colorida em diferentes épocas do ano."


        val btnLigar = findViewById<Button>(R.id.btnLigar)
        btnLigar.setOnClickListener {
            val telefone = Uri.parse("tel:(31)34298750")
            val intent = Intent(Intent.ACTION_DIAL, telefone)
            startActivity(intent)
        }

        val btnSite = findViewById<Button>(R.id.btnSite)
        btnSite.setOnClickListener {
            val site = Uri.parse("https://www.google.com/maps/place/Prefeitura+de+Belo+Horizonte/@-19.9232611,-43.9389886,17z/data=!3m1!4b1!4m6!3m5!1s0xa699e5a552c74f:0xb68c7742ea4344dd!8m2!3d-19.9232611!4d-43.9364137!16s%2Fg%2F1tg5dbdj?entry=ttu&g_ep=EgoyMDI1MDkxNC4wIKXMDSoASAFQAw%3D%3D") // Praça da Liberdade no Maps
            val intent = Intent(Intent.ACTION_VIEW, site)
            startActivity(intent)
        }
    }
}