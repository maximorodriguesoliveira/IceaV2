package com.example.iceav2

import android.content.Intent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CircularMenu() {
    val items = listOf(
        R.drawable.icons8_igreja_100 to "Igrejas",
        R.drawable.icons8_estatuto_100 to "Estatuto",
        R.drawable.icons8_pergaminho_100 to "Regimento",
        R.drawable.icons8_certificado_100 to "Código de Ética",
        R.drawable.icons8_credenciais_100 to "Credenciais",
        R.drawable.icons8_hinario to "Hinário",
        R.drawable.icons8_agenda_100 to "Agenda"
    )
    val radius = 170.dp
    val angleStep = 360f / items.size
    val iconSize = 80.dp
    var iconsVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current

    val infiniteTransition = rememberInfiniteTransition()
    val rotationAnimation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing) // Ajuste no tempo de rotação
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient( // Gradiente azul restaurado
                    colors = listOf(Color(0xFFF6F6F6), Color(0xFF71C3F7), Color(0xFF2C6CBC)),
                    center = Offset.Unspecified,
                    radius = 230f
                )
            )
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            if (iconsVisible) {
                items.forEachIndexed { index, item ->
                    val angle = Math.toRadians((angleStep * index).toDouble())
                    val xOffset = (radius.value * cos(angle)).dp
                    val yOffset = (radius.value * sin(angle)).dp
                    CircularMenuItem(
                        icon = item.first,
                        label = item.second,
                        modifier = Modifier
                            .size(iconSize)
                            .offset(x = xOffset, y = yOffset),
                        onClick = {
                            val intent = when (item.second) {
                                "Hinário" -> Intent(context, Melodia::class.java)
                                "Igrejas" -> Intent(context, Igrejas::class.java)
                                "Estatuto" -> Intent(context, EstatutoMenu::class.java)
                                "Regimento" -> Intent(context, RegimentoMenu::class.java)
                                "Credenciais" -> Intent(context, CodigoCredencial::class.java)
                                "Código de Ética" -> Intent(context, EticaMenu::class.java)
                                "Agenda" -> Intent(context, Agenda::class.java)
                                else -> null
                            }
                            intent?.let { context.startActivity(it)}
                        }
                    )
                }
            }

            /*Box(contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(165.dp)) {
                    rotate(rotationAnimation) {
                        drawCircle(
                            brush = Brush.sweepGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.2f),
                                    Color.White.copy(alpha = 0.9f),
                                    Color.Blue.copy(alpha = 0.03f),
                                    Color.Blue.copy(alpha = 0.04f),
                                    Color.Blue.copy(alpha = 0.05f)
                                )
                            ),
                            style = Stroke(width = 4.dp.toPx()),
                            radius = size.minDimension / 2.2f
                        )
                    }
                }*/
                Image(
                    painter = painterResource(R.drawable.logotipo_sem_fundo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                        .clickable { iconsVisible = !iconsVisible },
                    contentScale = ContentScale.Crop
                )
            }

    }
}
@Composable
fun CircularMenuItem(icon: Int, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.clickable(onClick = onClick)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            modifier = Modifier
                .padding(bottom = 2.dp)
                .wrapContentWidth()
                .align(Alignment.CenterHorizontally)
        )
        Image(
            painter = painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier
                .size(80.dp)
                .padding(top = 2.dp),
            colorFilter = androidx.compose.ui.graphics.ColorFilter.tint(Color.White)
        )
    }
}
