package com.example.iceav2

import android.content.Intent
import android.graphics.Shader
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.iceav2.ui.theme.IceaV2Theme

class Melodia : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IceaV2Theme {
                SplashScreen()
            }
        }

        // Delay de 5 segundos antes de abrir a próxima activity
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, HinosMenu::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.fade_enter, R.anim.fade_exit)
            finish()
        }, 500)
    }
}

@Composable
fun SplashScreen() {
    Image(
        painter = painterResource(id = R.drawable.capa), // Substitua pelo ID da sua imagem de capa
        contentDescription = null,
        modifier = Modifier
            .fillMaxSize(),
        contentScale = ContentScale.Crop
    )
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    IceaV2Theme {
        SplashScreen()
    }
}
