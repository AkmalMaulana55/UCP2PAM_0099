package com.example.ucp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ucp2.navigation.HostNavigasi
import com.example.ucp2.navigation.Rute
import com.example.ucp2.repositori.AplikasiTernak
import com.example.ucp2.ui.theme.Ucp2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as AplikasiTernak
        // Auto-login: jika token sudah ada, langsung ke Home
        val start = if (app.container.tokenManager.getToken() == null) Rute.LOGIN else Rute.HOME

        setContent {
            Ucp2Theme {
                HostNavigasi(startDestination = start)
            }
        }
    }
}