package com.example.aula2102

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        var fraseRepository = fraseRepository()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        var nome = findViewById<TextView>(R.id.text_view_frase)
        var nomeRecuperacao = this.getSharedPreferences("motivacao", MODE_PRIVATE).getString("nome","olá kotlin")
        nome.text = nomeRecuperacao

        var novaFrase = findViewById<TextView>(R.id.text_view_frase)
        var botaofrase = findViewById<Button>(R.id.button_view_novaFrase)
        var imageAll = findViewById<ImageView>(R.id.image_all)
        var imageHappy = findViewById<ImageView>(R.id.image_happy)
        var imageSun = findViewById<ImageView>(R.id.image_sun)

    imageAll.setOnClickListener {
        imageAll.setColorFilter(ContextCompat.getColor(this, R.color.white))
        imageSun.setColorFilter(ContextCompat.getColor(this, R.color.black))
        imageHappy.setColorFilter(ContextCompat.getColor(this, R.color.black))
        var fraseSorteada = fraseRepository.getFrase(0)
        novaFrase.text = fraseSorteada
    }

        imageHappy.setOnClickListener {
            imageHappy.setColorFilter(ContextCompat.getColor(this, R.color.white))
            imageSun.setColorFilter(ContextCompat.getColor(this, R.color.black))
            imageAll.setColorFilter(ContextCompat.getColor(this, R.color.black))
            var fraseSorteada = fraseRepository.getFrase(1)
            novaFrase.text = fraseSorteada
        }

        imageSun.setOnClickListener {
            imageSun.setColorFilter(ContextCompat.getColor(this, R.color.white))
            imageHappy.setColorFilter(ContextCompat.getColor(this, R.color.black))
            imageAll.setColorFilter(ContextCompat.getColor(this, R.color.black))
            var fraseSorteada = fraseRepository.getFrase(2)
            novaFrase.text = fraseSorteada
        }

        botaofrase.setOnClickListener{
            var fraseSorteada = fraseRepository.getFrase(0)
            novaFrase.text = fraseSorteada
        }
    }
}