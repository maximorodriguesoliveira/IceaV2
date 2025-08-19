package com.example.iceav2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iceav2.ui.theme.IceaV2Theme

class LetraHino : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val hino = DataHino (
            codigo = intent.getStringExtra("HINO_CODIGO") ?: "Desconhecido",
            nome = intent.getStringExtra("HINO_NOME") ?: "Sem nome",
            estrofe1 = intent.getStringExtra("HINO_ESTROFE1") ?: "",
            refrao = intent.getStringExtra("HINO_REFRAO") ?: "",
            estrofes = intent.getStringExtra("HINO_ESTROFES") ?: "",
            tipo = intent.getStringExtra("HINO_TIPO") ?: "",
            cifra = intent.getStringExtra("HINO_CIFRA") ?: ""
        )

        setContent {
            IceaV2Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    HinoDetailScreen(hino)
                }
            }
        }
    }

    @Composable
    fun HinoDetailScreen(
        hino: DataHino
    ) {
        val context = LocalContext.current
        var fontSize by remember { mutableStateOf(18.sp) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${hino.codigo} - ${hino.nome}",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF33B5E5)
                ),
                fontSize = 20.sp,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                item { ExibirLetra(hino.estrofe1, fontSize) }
                item { ExibirLetra(hino.refrao, fontSize, bold = true) }
                item { ExibirLetra(hino.estrofes, fontSize) }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            )
            {
                Button(
                    onClick = { if (fontSize.value < 32)
                        fontSize = (fontSize.value + 2).sp },
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.height(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color(0xFF33B5E5)
                    ),
                    border = BorderStroke(0.5.dp, Color(0xFF33B5E5))
                ) {
                    Text(text = "A +")
                }
                Button(
                    onClick = {
                        val intent = Intent(context, Cifra::class.java)
                        intent.putExtra("HINO_CODIGO", hino.codigo)
                        intent.putExtra("HINO_CIFRA", hino.cifra)
                        context.startActivity(intent)
                        overridePendingTransition(R.anim.fade_enter, R.anim.fade_exit)
                    },
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.height(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color(0xFF33B5E5)
                    ),
                    border = BorderStroke(0.5.dp, Color(0xFF33B5E5))
                ){
                    Text(text = "Cifra")
                }
                Button(
                    onClick = { if (fontSize.value > 12)
                        fontSize = (fontSize.value - 2).sp },
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.height(36.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color(0xFF33B5E5)
                    ),
                    border = BorderStroke(0.5.dp, Color(0xFF33B5E5))
                ) {
                    Text(text = "A -")
                }
            }
        }
        val activity = (LocalContext.current as? Activity)

        BackHandler {
            activity?.finish()
            activity?.overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left) // Aplica animação ao voltar
        }
    }
    @Composable
    fun ExibirLetra(texto: String?, fontSize: TextUnit, bold: Boolean = false) {
        texto?.split("\n")?.forEach { line ->
            Text(
                text = line,
                style = if (bold) MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold)
                else MaterialTheme.typography.bodyLarge,
                fontSize = fontSize,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentWidth(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp)
            )
        }
    }
}