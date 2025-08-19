package com.example.iceav2

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iceav2.ui.theme.IceaV2Theme
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream

class Cifra : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val hinoCodigo = intent.getStringExtra("HINO_CODIGO") ?: "hino_desconhecido"
        val nomeArquivo = "hino_${hinoCodigo}.pdf"  // Deixe fixo para testar
        val linkCifra = intent.getStringExtra("HINO_CIFRA") ?: "cifra_desconhecida"


        setContent {
            IceaV2Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    CifraScreen(nomeArquivo, linkCifra)
                }
            }
        }
    }

    @Composable
    fun CifraScreen(nomeArquivo: String, linkCifra: String) {
        val bitmap = remember { mutableStateOf<android.graphics.Bitmap?>(null) }
        var isLoading by remember { mutableStateOf(true) }

        LaunchedEffect(nomeArquivo) {
            bitmap.value = carregarPDF(nomeArquivo)
            isLoading = false
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(5.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Cifra do Hino",
                fontSize = 22.sp,
                modifier = Modifier.padding(bottom = 5.dp)
            )
            Button(onClick = {abrirLink(linkCifra)},
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.padding(top = 1.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color(0xFF33B5C5)
                ),
                border = BorderStroke(0.5.dp, Color(0xFF33B5E5))
            ) {
                Text(text = "Acessar site cifra")
            }
            when
            {
                isLoading -> {
                    Text ("Carregando a cifra...")
                }
                bitmap.value == null -> {
                    Text("Cifra não encontrada.")
                }
                else -> {
                    ZoomableImage(bitmap=bitmap.value!!)
                }
            }
        }
        val activity = (LocalContext.current as? Activity)

        BackHandler {
            activity?.finish()
            activity?.overridePendingTransition(R.anim.fade_enter, R.anim.fade_exit) // Aplica animação ao voltar
        }
    }

    @Composable
    fun ZoomableImage(bitmap: android.graphics.Bitmap) {
        val screenWidth = LocalContext.current.resources.displayMetrics.widthPixels.toFloat()
        val screenHeight = LocalContext.current.resources.displayMetrics.heightPixels.toFloat()

        var scale by remember { mutableStateOf(1f) }
        var offsetX by remember { mutableStateOf(0f) }
        var offsetY by remember { mutableStateOf(0f) }

        val animatedScale by animateFloatAsState(scale, label = "scale")
        val animatedOffsetX by animateFloatAsState(offsetX, label = "offsetX")
        val animatedOffsetY by animateFloatAsState(offsetY, label = "offsetY")

        val imageWidth = bitmap.width.toFloat()
        val imageHeight = bitmap.height.toFloat()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        // Atualiza o zoom com limite
                        val newScale = (scale * zoom).coerceIn(1f, 5f)

                        // Calcula os limites de pan com base no zoom
                        val scaledWidth = imageWidth * newScale
                        val scaledHeight = imageHeight * newScale

                        val maxOffsetX = ((scaledWidth - screenWidth) / 2f).coerceAtLeast(0f)
                        val maxOffsetY = ((scaledHeight - screenHeight) / 2f).coerceAtLeast(0f)

                        // Aplica pan com limites
                        offsetX = (offsetX + pan.x).coerceIn(-maxOffsetX, maxOffsetX)
                        offsetY = (offsetY + pan.y).coerceIn(-maxOffsetY, maxOffsetY)

                        scale = newScale
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.foundation.Image(
                bitmap = bitmap.asImageBitmap(),
                contentDescription = "Cifra do hino",
                modifier = Modifier
                    .graphicsLayer(
                        scaleX = animatedScale,
                        scaleY = animatedScale,
                        translationX = animatedOffsetX,
                        translationY = animatedOffsetY
                    )
            )
        }
    }


    private fun carregarPDF(nomeArquivo: String): android.graphics.Bitmap? {
        return try {
            val inputStream: InputStream = assets.open("pdfs/$nomeArquivo")
            val file = File(cacheDir, nomeArquivo)

            val outputStream = FileOutputStream(file)
            inputStream.copyTo(outputStream)
            outputStream.close()
            inputStream.close()

            val fileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val pdfRenderer = PdfRenderer(fileDescriptor)
            val page = pdfRenderer.openPage(0)

            val scaleFactor = 5  // pode testar 2, 3, ou até mais conforme necessidade
            val width = page.width * scaleFactor
            val height = page.height * scaleFactor

            val bitmap = android.graphics.Bitmap.createBitmap(width, height, android.graphics.Bitmap.Config.ARGB_8888)
            val renderRect = android.graphics.Rect(0, 0, width, height)

            page.render(bitmap, renderRect, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

            page.close()
            pdfRenderer.close()
            bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun abrirLink(link: String) {
        if (link.startsWith("http://") || link.startsWith("https://")) {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link))
            try {
                startActivity(intent)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, "Nenhuma aplicação encontrada para abrir o link.", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Cifra não encontrada $link", Toast.LENGTH_SHORT).show()
        }
    }


}