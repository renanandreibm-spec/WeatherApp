package com.example.weatherappapo

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class SplashStarterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Esta linha instala a splash screen automática e deve vir ANTES de super.onCreate()
        installSplashScreen()

        super.onCreate(savedInstanceState)

        // Depois da splash screen, o app vai direto para a tela principal
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)

        // Finaliza esta atividade para que o usuário não possa voltar para ela
        finish()
    }
}
