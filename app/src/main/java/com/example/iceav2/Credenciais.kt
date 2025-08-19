package com.example.iceav2

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.core.content.res.ResourcesCompat

class Credenciais : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_credencial)

        val imageViewCredencial = findViewById<ImageView>(R.id.imageViewCredencial)

        // Recuperar o código e a imagem da credencial passados pela Intent
        val credencialResId = intent.getIntExtra("credencialResId", -1)

        if (credencialResId != -1) {
            // Definir a imagem da credencial com orientação vertical
            imageViewCredencial.setImageDrawable(ResourcesCompat.getDrawable(resources, credencialResId, null))
        } else {
            // Caso a imagem não tenha sido passada corretamente
            imageViewCredencial.setImageResource(R.drawable.credencial_placeholder)
        }

        // Captura o botão de voltar do sistema e aplica a animação ao sair
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
                overridePendingTransition(R.anim.fade_enter, R.anim.fade_exit) // Aplica animação ao voltar
            }
        })
    }
}
