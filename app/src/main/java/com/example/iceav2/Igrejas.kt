package com.example.iceav2

import android.content.Intent
import android.graphics.Shader
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.iceav2.ui.theme.IceaV2Theme

class Igrejas : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IceaV2Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    IgrejaMenu()
                }
            }
        }
    }

    @Composable
    fun IgrejaMenu() {
        // Listando as congregações com seus respectivos recursos de imagem no drawable
        val congregacoes = listOf(
            Pair("Sede", R.drawable.icea_sede),
            Pair("Assunção de Goiás", R.drawable.icea_assuncao),
            Pair("Boa Vista", R.drawable.icea_boavista),
            Pair("Calixto Abrão", R.drawable.icea_calistoabrao),
            Pair("Jardim das Américas", R.drawable.icea_jardimamericas)
        )

        val context = LocalContext.current // Obter o contexto

        val largeRadialGradient = object : ShaderBrush() {
            override fun createShader(size: Size): Shader {
                val biggerDimension = maxOf(size.height, size.width)
                return RadialGradientShader(
                    colors = listOf(Color(0xFFF6F6F6), Color(0xFF71C3F7), Color(0xFF2C6CBC)),
                    center = size.center,
                    radius = biggerDimension / 2f,
                    colorStops = listOf(0f, 0.3f, 0.8f)
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF2C6CBC))
        ) {

            Spacer(modifier = Modifier.height(16.dp))
            // Imagens das outras congregações nos cantos da tela
            congregacoes.forEachIndexed { index, (nome, idImagem) ->
                val alignment = when (index) {
                    0 -> Alignment.TopStart // Canto superior esquerdo
                    1 -> Alignment.TopEnd // Canto superior direito
                    2 -> Alignment.BottomStart // Canto inferior esquerdo
                    3 -> Alignment.BottomEnd // Canto inferior direito
                    else -> Alignment.TopStart // Padrão
                }
                Button(
                    onClick = { navigateToCongregacao(context as ComponentActivity, nome) },
                    modifier = Modifier
                        .size(200.dp) // Aumentar o tamanho das imagens
                        .align(alignment) // Posiciona a imagem
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(Color.Transparent) // Remove a cor de fundo
                ) {
                    Image(
                        painter = painterResource(id = idImagem), // Imagem da congregação
                        contentDescription = nome,
                        modifier = Modifier
                            .size(200.dp) // Aumentar o tamanho das imagens
                    )
                }
            }

            // Imagem da Igreja Sede no Centro
            Button(
                onClick = {
                    navigateToCongregacao(context as ComponentActivity, "Sede")
                },
                modifier = Modifier
                    .size(500.dp) // Aumentar a imagem central (30% maior que as outras)
                    .align(Alignment.Center), // Centraliza a imagem da sede
                colors = ButtonDefaults.buttonColors(Color.Transparent) // Remove a cor de fundo
            ) {
                Image(
                    painter = painterResource(id = R.drawable.icea_sede), // Imagem da sede
                    contentDescription = "Igreja Sede",
                    modifier = Modifier
                        .size(500.dp) // Aumentar a imagem central (30% maior que as outras)
                )
            }
        }
    }

    // Função de navegação (não é Composable)
    fun navigateToCongregacao(activity: ComponentActivity, nome: String) {
        val intent = Intent(activity, Congregacao::class.java).apply {
            putExtra("CONGREGACAO_NAME", nome)
        }
        activity.startActivity(intent)
        activity.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
    }
}