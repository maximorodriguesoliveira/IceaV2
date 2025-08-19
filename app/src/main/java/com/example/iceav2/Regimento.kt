package com.example.iceav2

import android.app.Activity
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iceav2.ui.theme.IceaV2Theme


class Regimento : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val capitulo = intent.getStringExtra("REGIMENTO_CAPITULO")
        val descricao = intent.getStringExtra("REGIMENTO_DESCRICAO")
        val texto = intent.getStringExtra("REGIMENTO_TEXTO")

        setContent {
            IceaV2Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    RegimentoDetailScreen(capitulo, descricao, texto)
                }
            }
        }
    }
}

@Composable
fun RegimentoDetailScreen(capitulo: String?, descricao: String?, texto: String?) {
    var fontSize by remember { mutableStateOf(15.sp) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "$capitulo \n $descricao",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            texto?.split("\n")?.forEach { line ->
                item {
                    Text(
                        text = line,
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = fontSize,
                        textAlign = TextAlign.Left,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                    )
                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Button(onClick = { if (fontSize.value < 26) fontSize = (fontSize.value + 2).sp },
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0xFF33B5E5)
                ),
                border = BorderStroke(0.5.dp, Color(0xFF33B5E5))
            ) {
                Text(text = "A +")
            }
            Button(onClick = { if (fontSize.value > 12) fontSize = (fontSize.value - 2).sp },
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .height(36.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0xFF33B5E5)
                ),
                border = BorderStroke(0.5.dp, Color(0xFF33B5E5))) {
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