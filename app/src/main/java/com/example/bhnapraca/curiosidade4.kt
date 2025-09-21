package com.example.bhnapraca

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Curiosidade4Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_curiosidade4)

        val txtCuriosidade = findViewById<TextView>(R.id.txtCuriosidade)
        txtCuriosidade.text = "🎄 ILUMINAÇÃO DE NATAL\n" +
                "\n" +
                "Tradição natalina: A Praça da Liberdade é famosa por sua iluminação de Natal, que atrai milhares de visitantes todos os anos. " +
                "\n" +
                "Espetáculo de luzes: As árvores, fontes e palmeiras recebem iluminação especial com temas natalinos, criando um cenário mágico e fotogênico. " +
                "\n" +
                "Eventos e apresentações: Além da decoração, o espaço costuma receber corais, bandas e espetáculos infantis durante o mês de dezembro. " +
                "\n" +
                "Atração turística: A iluminação natalina já foi eleita uma das mais bonitas do Brasil e movimenta o turismo local no fim do ano."

        val btnLigar = findViewById<Button>(R.id.btnLigar)
        btnLigar.setOnClickListener {
            val telefone = Uri.parse("tel:(31)34298750")
            val intent = Intent(Intent.ACTION_DIAL, telefone)
            startActivity(intent)
        }

        val btnSite = findViewById<Button>(R.id.btnSite)
        btnSite.setOnClickListener {
            val site = Uri.parse("https://www.google.com/maps/place/Prefeitura+de+Belo+Horizonte/@-19.9232611,-43.9389886,17z/data=!3m1!4b1!4m6!3m5!1s0xa699e5a552c74f:0xb68c7742ea4344dd!8m2!3d-19.9232611!4d-43.9364137!16s%2Fg%2F1tg5dbdj?entry=ttu&g_ep=EgoyMDI1MDkxNC4wIKXMDSoASAFQAw%3D%3D")
            val intent = Intent(Intent.ACTION_VIEW, site)
            startActivity(intent)
        }
    }
}