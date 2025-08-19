package com.example.iceav2

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.graphics.Shader
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RadialGradientShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iceav2.ui.theme.IceaV2Theme

class Congregacao : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val congregacaoName = intent.getStringExtra("CONGREGACAO_NAME")?.trim() ?: "Desconhecida"

        setContent {
            IceaV2Theme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CongregacaoDetails(congregacaoName)
                }
            }
        }
    }
}

@Composable
fun CongregacaoDetails(congregacaoName: String) {
    val context = LocalContext.current

    val congregacoesInfo = mapOf(
        "Sede" to CongregacaoInfo(
            R.drawable.icea_sede_fachada,
            "Hélio José de Almeida\nJosivan Nunes dos Santos\nAntonio Carlos Rodrigues dos Santos\nRonan da Rocha Gomes\nIsaac Pereira Reis",
            "Rua Pablo, Quadra 66-B, Lote 17 \nBairro JK Nova Capital \nAnápolis-Goiás",
            "https://www.google.com/maps/search/?api=1&query=-16.34168,-48.93188",
            "icea.sede.anapolis@gmail.com"
        ),
        "Assunção de Goiás" to CongregacaoInfo(
            R.drawable.icea_assuncao_fachada,
            "José Souza da Luz\nDenésio de Sousa Lima\nWesley Pereira de Souza Aguiar",
            "Rua Pirineus, Quadra 29 Lote 15 \nCentro \nAssunção de Goiás-Goiás",
            "https://www.google.com/maps/search/?api=1&query=-15.20714,-48.69869",
            "iceaassuncadegoias@gmail.com"
        ),
        "Boa Vista" to CongregacaoInfo(
            R.drawable.icea_boavista_fachada,
            "Joaquim Vaz da Silva \n Olaim Ferreira de Sena \n Remer Pereira de Oliveira \n Washington Braz Ferreira" ,
            "Rua 14, Quadra 21 Lote 8 \nBairro Boa Vista \nAnápolis-Goiás",
            "https://www.google.com/maps/search/?api=1&query=-16.30841,-48.93352",
            "36986057000159"
        ),
        "Calixto Abrão" to CongregacaoInfo(
            R.drawable.icea_calistoabrao_fachada,
            "Raimundo Carlos Rosa de Jesus \n Antonio Gomes da Silva \n Manoel Monteiro",
            "Rua João Constante, Quadra 12 Lote 27 \nBairro Calisto Abrão \nAnápolis-Goiás",
            "https://www.google.com/maps/search/?api=1&query=-16.32775,-48.97497",
            ""
        ),
        "Jardim das Américas" to CongregacaoInfo(
            R.drawable.icea_jardimamericas_fachada,
            "Samuel Vieira Martins \n José Carlos Morais",
            "Rua Coronel Waltervan, Quadra 11 Lote 17 \nJardim das Américas 3ª Etapa \nAnápolis-Goiás",
            "https://www.google.com/maps/search/?api=1&query=-16.28392,-48.94133",
            "iceajaoficial@gmail.com"
        )
    )

    val info = congregacoesInfo[congregacaoName] ?: CongregacaoInfo(
        R.drawable.icea_sede1,
        "Pastor não encontrado",
        "Endereço não disponível",
        "geo:0,0",
        "Chave inválida"
    )

    val gradientBackground = object : ShaderBrush() {
        override fun createShader(size: Size): Shader {
            val biggerDimension = maxOf(size.height, size.width)
            return RadialGradientShader(
                colors = listOf(Color(0xFF71C3F7), Color(0xFF2C6CBC)),
                center = size.center,
                radius = 230f,
                colorStops = listOf(0f, 0.8f)
            )
        }
    }

    var showSnackbar by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2C6CBC))
    ) {
        // Imagem com bordas arredondadas e sombra
        Image(
            painter = painterResource(id = info.imageResource),
            contentDescription = "Fachada da $congregacaoName",
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Igreja $congregacaoName",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center,
            style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f)),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier.padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "PASTORES\n",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f))
                )
                Text(
                    text = info.pastor,
                    fontSize = 19.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f))
                )
            }

        Spacer(modifier = Modifier.height(10.dp))

            Column(
                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ENDEREÇO \n",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f))
                )
                Text(
                    text = info.endereco,
                    fontSize = 19.sp,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f))
                )
            }

        Spacer(modifier = Modifier.height(70.dp))

        Button(
            onClick = {
                if (info.localizacaoUri != "geo:0,0") {
                    abrirMapa(context, info.localizacaoUri)
                } else {
                    showSnackbar = true
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(Color.White.copy(alpha = 0.1f)),
            border = BorderStroke(0.5.dp, Color(0xFF33B5E5)),
            modifier = Modifier
                .height(50.dp)
                .fillMaxWidth()
                .padding(horizontal = 40.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Text(text = "Abrir localização no Google Maps", color = Color.White, fontSize = 16.sp,
                style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f)))
        }
        Spacer(modifier = Modifier.height(16.dp))

        if(!info.chavePix.isNullOrBlank()) {
            //Botão Copiar Chave PIX
            Button(
                onClick = {
                    val clipboard =
                        context.getSystemService(ClipboardManager::class.java) as ClipboardManager?
                    val clip = ClipData.newPlainText("PixKey", info.chavePix)
                    clipboard?.setPrimaryClip(clip)
                    Toast.makeText(context, "Chave Pix copiada!", Toast.LENGTH_SHORT).show()
                },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(Color.White.copy(alpha = 0.1f)),
                border = BorderStroke(0.5.dp, Color(0xFF33B5E5)),
                modifier = Modifier
                    .height(50.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
            ) {
                Text(
                    text = "Chave PIX para dízimos e ofertas",
                    color = Color.White,
                    fontSize = 15.sp,
                    style = TextStyle(shadow = Shadow(Color.Black, blurRadius = 10f))
                )
            }
        }

        if (showSnackbar) {
            Snackbar(
                action = {
                    TextButton(onClick = { showSnackbar = false }) {
                        Text("Fechar", color = Color.Yellow)
                    }
                },
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Localização indisponível!")
            }
        }
    }
    val activity = (LocalContext.current as? Activity)

    BackHandler {
        activity?.finish()
        activity?.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left) // Aplica animação ao voltar
    }
}

// Classe para armazenar as informações de cada congregação
data class CongregacaoInfo(
    val imageResource: Int,
    val pastor: String,
    val endereco: String,
    val localizacaoUri: String,
    val chavePix: String
)

// Função para abrir o Google Maps com a localização da igreja
fun abrirMapa(context: android.content.Context, uri: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    context.startActivity(intent)
}
