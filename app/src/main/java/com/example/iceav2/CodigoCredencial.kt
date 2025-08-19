/*package com.example.iceav2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class CodigoCredencial : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_codigo)

        val editTextCodigo = findViewById<EditText>(R.id.editTextCodigo)
        val buttonConfirmar = findViewById<Button>(R.id.buttonConfirmar)
        val textViewInstrucao = findViewById<TextView>(R.id.textViewInstrucao)

        textViewInstrucao.text = "O código de acesso é formado pelas iniciais do nome + os 6 primeiros dígitos do CPF. \n\n" +
                "Exemplo: \nJosé Carlos de Lima Pires da Mota, \nCPF 254879325-02. \n\nO código de acesso seria\n JCLPM254879"

        editTextCodigo.filters = arrayOf(InputFilter.AllCaps())
        editTextCodigo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val texto = s.toString().uppercase()
                if (s.toString() != texto) {
                    editTextCodigo.setText(texto)
                    editTextCodigo.setSelection(texto.length) // Mantém o cursor no final
                }
            }
        })

        buttonConfirmar.setOnClickListener {
            val codigo = editTextCodigo.text.toString()
            val credencialResId = obterCredencialDrawable(codigo)

            if (credencialResId != null) {
                // Passar a imagem da credencial e o código para a próxima tela
                val intent = Intent(this, Credenciais::class.java)
                intent.putExtra("codigo", codigo)
                intent.putExtra("credencialResId", credencialResId)
                startActivity(intent)
                overridePendingTransition(R.anim.fade_enter, R.anim.fade_exit)
            } else {
                Toast.makeText(this, "Código inválido!", Toast.LENGTH_SHORT).show()
            }
        }
        val buttonSolicitarCredencial = findViewById<Button>(R.id.buttonSolicitarCredencial)

        buttonSolicitarCredencial.setOnClickListener {
            val numeroWhatsApp = "5562991072423" // Substitua pelo número do responsável
            val mensagem = "Olá, gostaria de solicitar a minha credencial."

            val uri = "https://api.whatsapp.com/send?phone=$numeroWhatsApp&text=${Uri.encode(mensagem)}"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))

            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Não foi possível abrir o WhatsApp.", Toast.LENGTH_SHORT).show()
            }
        }

    }

    private fun obterCredencialDrawable(codigo: String): Int? {
        val credenciais = mapOf(
            "AARL002325" to R.drawable.diaconisa_adriana_aparecida,
            "ARFJ981631" to R.drawable.diaconisa_aldaelena_ribeiro,
            "ASO017693" to R.drawable.diaconisa_alessandra_silva,
            "ALF066060" to R.drawable.diaconisa_aline_leite,
            "JALS792370" to R.drawable.diaconisa_aparecida_lourenco,
            "ANM234113" to R.drawable.diaconisa_aparecida_nunes,
            "CBTO706446" to R.drawable.diaconisa_claudionice_bicudo,
            "CASC798161" to R.drawable.diaconisa_cleusa_arcolana,
            "CSR759846" to R.drawable.diaconisa_conseicao_silva,
            "DPP956612" to R.drawable.diaconisa_dorvali_pereira,
            "EMLT642252" to R.drawable.diaconisa_elaine_maria,
            "EACM849429" to R.drawable.diaconisa_eliana_aparecida,
            "ECO658725" to R.drawable.diaconisa_elisangela_costa,
            "EAOS859798" to R.drawable.diaconisa_elza_aparecida,
            "EPRS767076" to R.drawable.diaconisa_ester_pio,
            "HCL450823" to R.drawable.diaconisa_helena_costa,
            "IMFA708391" to R.drawable.diaconisa_iolanda_maria,
            "IFS219251" to R.drawable.diaconisa_ivani_fernandes,
            "LLF267164" to R.drawable.diaconisa_lauricena_lourenco,
            "LAL024044" to R.drawable.diaconisa_lucilene_abreu,
            "MBJJ828372" to R.drawable.diaconisa_maria_barbara,
            "MDRH360904" to R.drawable.diaconisa_maria_dasdores,
            "MHSA197782" to R.drawable.diaconisa_maria_helena_alves,
            "MJJ865364" to R.drawable.diaconisa_maria_jesuina,
            "MPGGP861087" to R.drawable.diaconisa_maria_paula,
            "MRCSN744480" to R.drawable.diaconisa_maria_rosa,
            "MASA011519" to R.drawable.diaconisa_marta_almeida,
            "NASC943476" to R.drawable.diaconisa_natalina_araujo,
            "NPOS015372" to R.drawable.diaconisa_nouresvalda_pinto,
            "SVJG341526" to R.drawable.diaconisa_sebastiana_vaz,
            "SPSM820492" to R.drawable.diaconisa_selma_patricia,
            "VLPCP921812" to R.drawable.diaconisa_vera_lucia_pereira,
            "VGS627059" to R.drawable.diaconisa_vilma_gomes,
            "VPBSF018614" to R.drawable.diaconisa_viviane_patricia,
            "ARL479225" to R.drawable.diacono_amarildo_ricardo,
            "DS596785" to R.drawable.diacono_darci_silva,
            "DPS001066" to R.drawable.diacono_davi_pereira,
            "DVS862328" to R.drawable.diacono_divino_vaz,
            "JAO642945" to R.drawable.diacono_joaquim_alves,
            "JGP158363" to R.drawable.diacono_jose_goncalves,
            "KPS799980" to R.drawable.diacono_kleydson_pereira,
            "LBT228742" to R.drawable.diacono_laercio_bicudo,
            "LGM803724" to R.drawable.diacono_ledimilton_gomes,
            "MBC921463" to R.drawable.diacono_marcio_borges,
            "MRO642061" to R.drawable.diacono_maximo_rodrigues,
            "PHL401737" to R.drawable.diacono_paulo_henrique,
            "PHFS014833" to R.drawable.diacono_pedro_henrique,
            "RSSL880579" to R.drawable.diacono_renato_sergio,
            "SAS787221" to R.drawable.diacono_silas_alves,
            "VJP796503" to R.drawable.diacono_valdeir_jose,
            "VA842217" to R.drawable.diacono_valneir_anselmo,
            "VRM422550" to R.drawable.diacono_vandeli_rodrigues,
            "VLD196275" to R.drawable.diacono_vilmonde_lourenco,
            "VRS712455" to R.drawable.diacono_vinicius_rodrigues,
            "ACS045785" to R.drawable.missionaria_adriana_caldas,
            "BAA930360" to R.drawable.missionaria_cassia_alves,
            "CPRR920269" to R.drawable.missionaria_cristiane_pereira,
            "DROMJ944062" to R.drawable.missionaria_denia_raquel,
            "IDAM758628" to R.drawable.missionaria_ivone_dias,
            "ISB914538" to R.drawable.missionaria_ivonete_souza,
            "JDRP576905" to R.drawable.missionaria_joana_darc_rosario,
            "LCPCM074167" to R.drawable.missionaria_luayne_caroline,
            "MMAS006796" to R.drawable.missionaria_maria_madalena,
            "MMA858292" to R.drawable.missionaria_maria_margarida,
            "MMSF283209" to R.drawable.missionaria_maria_monteiro,
            "MPGM323657" to R.drawable.missionaria_maria_piedade,
            "MAMS027702" to R.drawable.missionaria_mariane_aguiar,
            "MMSM548629" to R.drawable.missionaria_marlene_marcal,
            "MDA470207" to R.drawable.missionaria_marli_dias,
            "NMBS302438" to R.drawable.missionaria_nilfa_maria,
            "SFCA812564" to R.drawable.missionaria_silvia_fatima,
            "SASR874886" to R.drawable.missionaria_sueli_aparecida,
            "VMCR023502" to R.drawable.missionaria_valeria_maria,
            "VNRCS934571" to R.drawable.missionaria_valeria_nair,
            "VPML812592" to R.drawable.missionaria_vanderli_pereira,
            "ACRS711139" to R.drawable.pastor_antonio_carlos,
            "AGS255983" to R.drawable.pastor_antonio_gomes,
            "DSL319249" to R.drawable.pastor_denesio_souza,
            "HJA211674" to R.drawable.pastor_helio_jose,
            "IPR553225" to R.drawable.pastor_isaac_pereira,
            "JVS217421" to R.drawable.pastor_joaquim_vaz,
            "JCM401737" to R.drawable.pastor_jose_carlos,
            "JSL431474" to R.drawable.pastor_jose_souza_luz,
            "JNS794182" to R.drawable.pastor_josivam_nunes,
            "OFS505763" to R.drawable.pastor_olaim_ferreira,
            "RCRJ523722" to R.drawable.pastor_raimundo_carlos,
            "RPO414238" to R.drawable.pastor_remer_pereira,
            "RRG906027" to R.drawable.pastor_ronan_rocha,
            "SVM034983" to R.drawable.pastor_samuel_vieira,
            "WBF394075" to R.drawable.pastor_washington_braz,
            "WPSA018942" to R.drawable.pastor_wesley_pereira,
            "AAJ509918" to R.drawable.presbitero_adair,
            "AAN493727" to R.drawable.presbitero_adao_albano,
            "DBJ098579" to R.drawable.presbitero_djalma_blackman,
            "JGR002329" to R.drawable.presbitero_joao_goulart,
            "JAP688487" to R.drawable.presbitero_joel_alves,
            "JAL021417" to R.drawable.presbitero_jovino_abreu,
            "OS479293" to R.drawable.presbitero_omar_sousa,
            "RS023755" to R.drawable.presbitero_ronan_santos,
            "WCS351481" to R.drawable.presbitero_wagner_crispim,
            "WBA032864" to R.drawable.presbitero_wesley_botelho,
        )
        return credenciais[codigo]
    }
}*/
package com.example.iceav2

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class CodigoCredencial : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CodigoCredencialScreen()
        }
    }
}

@Composable
fun CodigoCredencialScreen() {
    val context = LocalContext.current
    var codigo by remember { mutableStateOf(TextFieldValue()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient( // Gradiente azul restaurado
                    colors = listOf(Color(0xFF71C3F7), Color(0xFF2C6CBC))
                )
            )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("O código de acesso é formado pelas iniciais do nome + os 6 primeiros dígitos do CPF. \n\n" +
                "Exemplo: \nJosé Carlos de Lima Pires da Mota, \nCPF 254879325-02. \n\nO código de acesso seria\n JCLPM254879",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(26.dp))
        OutlinedTextField(
            value = codigo,
            onValueChange = {
                codigo = it.copy(text = it.text.uppercase())
            },
            label = { Text("Digite o código",
                color = Color.White,
                textAlign = TextAlign.Center)},
                keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Characters,
                imeAction = ImeAction.Done
            ),
            textStyle = TextStyle(
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 25.sp
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color.White,
                unfocusedBorderColor = Color.White,
                cursorColor = Color.White,
                focusedContainerColor = Color(0x8033B5E5)
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(40.dp))
        OutlinedButton(
            onClick = {
                val credencialResId = obterCredencialDrawable(codigo.text)
                if (credencialResId != null) {
                    val intent = Intent(context, Credenciais::class.java).apply {
                        putExtra("codigo", codigo.text)
                        putExtra("credencialResId", credencialResId)
                    }
                    context.startActivity(intent)
                } else {
                    Toast.makeText(context, "Código inválido!", Toast.LENGTH_SHORT).show()
                }
            },
            border = BorderStroke(2.dp, Color(0xFF33B5E5)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Confirmar",
                color = Color.White,
                fontSize = 20.sp)
        }
        Spacer(modifier = Modifier.height(18.dp))
        OutlinedButton (
            onClick = { abrirWhatsApp(context) },
            border = BorderStroke(2.dp, Color(0xFF33B5E5)),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Text("Solicitar Credencial",
            color = Color.White,
                fontSize = 20.sp)
        }
    }
}

fun abrirWhatsApp(context: Context) {
    val numeroWhatsApp = "5562991072423"
    val mensagem = "Olá, gostaria de solicitar a minha credencial."
    val uri = "https://api.whatsapp.com/send?phone=$numeroWhatsApp&text=${Uri.encode(mensagem)}"
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri))
    try {
        context.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(context, "Não foi possível abrir o WhatsApp.", Toast.LENGTH_SHORT).show()
    }
}

fun obterCredencialDrawable(codigo: String): Int? {
    val credenciais = mapOf(
        "AARL002325" to R.drawable.diaconisa_adriana_aparecida,
        "ARFJ981631" to R.drawable.diaconisa_aldaelena_ribeiro,
        "ASO017693" to R.drawable.diaconisa_alessandra_silva,
        "ALF066060" to R.drawable.diaconisa_aline_leite,
        "JALS792370" to R.drawable.diaconisa_aparecida_lourenco,
        "ANM234113" to R.drawable.diaconisa_aparecida_nunes,
        "CBTO706446" to R.drawable.diaconisa_claudionice_bicudo,
        "CASC798161" to R.drawable.diaconisa_cleusa_arcolana,
        "CSR759846" to R.drawable.diaconisa_conseicao_silva,
        "DPP956612" to R.drawable.diaconisa_dorvali_pereira,
        "EMLT642252" to R.drawable.diaconisa_elaine_maria,
        "EACM849429" to R.drawable.diaconisa_eliana_aparecida,
        "ECO658725" to R.drawable.diaconisa_elisangela_costa,
        "EAOS859798" to R.drawable.diaconisa_elza_aparecida,
        "EPRS767076" to R.drawable.diaconisa_ester_pio,
        "HCL450823" to R.drawable.diaconisa_helena_costa,
        "IMFA708391" to R.drawable.diaconisa_iolanda_maria,
        "IFS219251" to R.drawable.diaconisa_ivani_fernandes,
        "LLF267164" to R.drawable.diaconisa_lauricena_lourenco,
        "LAL024044" to R.drawable.diaconisa_lucilene_abreu,
        "MBJJ828372" to R.drawable.diaconisa_maria_barbara,
        "MDRH360904" to R.drawable.diaconisa_maria_dasdores,
        "MHSA197782" to R.drawable.diaconisa_maria_helena_alves,
        "MJJ865364" to R.drawable.diaconisa_maria_jesuina,
        "MPGGP861087" to R.drawable.diaconisa_maria_paula,
        "MRCSN744480" to R.drawable.diaconisa_maria_rosa,
        "MASA011519" to R.drawable.diaconisa_marta_almeida,
        "NASC943476" to R.drawable.diaconisa_natalina_araujo,
        "NPOS015372" to R.drawable.diaconisa_nouresvalda_pinto,
        "SVJG341526" to R.drawable.diaconisa_sebastiana_vaz,
        "SPSM820492" to R.drawable.diaconisa_selma_patricia,
        "VLPCP921812" to R.drawable.diaconisa_vera_lucia_pereira,
        "VGS627059" to R.drawable.diaconisa_vilma_gomes,
        "VPBSF018614" to R.drawable.diaconisa_viviane_patricia,
        "ARL479225" to R.drawable.diacono_amarildo_ricardo,
        "DS596785" to R.drawable.diacono_darci_silva,
        "DPS001066" to R.drawable.diacono_davi_pereira,
        "DVS862328" to R.drawable.diacono_divino_vaz,
        "JAO642945" to R.drawable.diacono_joaquim_alves,
        "JGP158363" to R.drawable.diacono_jose_goncalves,
        "KPS799980" to R.drawable.diacono_kleydson_pereira,
        "LBT228742" to R.drawable.diacono_laercio_bicudo,
        "LGM803724" to R.drawable.diacono_ledimilton_gomes,
        "MBC921463" to R.drawable.diacono_marcio_borges,
        "MRO642061" to R.drawable.diacono_maximo_rodrigues,
        "PHL401737" to R.drawable.diacono_paulo_henrique,
        "PHFS014833" to R.drawable.diacono_pedro_henrique,
        "RSSL880579" to R.drawable.diacono_renato_sergio,
        "SAS787221" to R.drawable.diacono_silas_alves,
        "VJP796503" to R.drawable.diacono_valdeir_jose,
        "VA842217" to R.drawable.diacono_valneir_anselmo,
        "VRM422550" to R.drawable.diacono_vandeli_rodrigues,
        "VLD196275" to R.drawable.diacono_vilmonde_lourenco,
        "VRS712455" to R.drawable.diacono_vinicius_rodrigues,
        "ACS045785" to R.drawable.missionaria_adriana_caldas,
        "BAA930360" to R.drawable.missionaria_cassia_alves,
        "CPRR920269" to R.drawable.missionaria_cristiane_pereira,
        "DROMJ944062" to R.drawable.missionaria_denia_raquel,
        "IDAM758628" to R.drawable.missionaria_ivone_dias,
        "ISB914538" to R.drawable.missionaria_ivonete_souza,
        "JDRP576905" to R.drawable.missionaria_joana_darc_rosario,
        "LCPCM074167" to R.drawable.missionaria_luayne_caroline,
        "MMAS006796" to R.drawable.missionaria_maria_madalena,
        "MMA858292" to R.drawable.missionaria_maria_margarida,
        "MMSF283209" to R.drawable.missionaria_maria_monteiro,
        "MPGM323657" to R.drawable.missionaria_maria_piedade,
        "MAMS027702" to R.drawable.missionaria_mariane_aguiar,
        "MMSM548629" to R.drawable.missionaria_marlene_marcal,
        "MDA470207" to R.drawable.missionaria_marli_dias,
        "NMBS302438" to R.drawable.missionaria_nilfa_maria,
        "SFCA812564" to R.drawable.missionaria_silvia_fatima,
        "SASR874886" to R.drawable.missionaria_sueli_aparecida,
        "VMCR023502" to R.drawable.missionaria_valeria_maria,
        "VNRCS934571" to R.drawable.missionaria_valeria_nair,
        "VPML812592" to R.drawable.missionaria_vanderli_pereira,
        "ACRS711139" to R.drawable.pastor_antonio_carlos,
        "AGS255983" to R.drawable.pastor_antonio_gomes,
        "DSL319249" to R.drawable.pastor_denesio_souza,
        "HJA211674" to R.drawable.pastor_helio_jose,
        "IPR553225" to R.drawable.pastor_isaac_pereira,
        "JVS217421" to R.drawable.pastor_joaquim_vaz,
        "JCM401737" to R.drawable.pastor_jose_carlos,
        "JSL431474" to R.drawable.pastor_jose_souza_luz,
        "JNS794182" to R.drawable.pastor_josivam_nunes,
        "OFS505763" to R.drawable.pastor_olaim_ferreira,
        "RCRJ523722" to R.drawable.pastor_raimundo_carlos,
        "RPO414238" to R.drawable.pastor_remer_pereira,
        "RRG906027" to R.drawable.pastor_ronan_rocha,
        "SVM034983" to R.drawable.pastor_samuel_vieira,
        "WBF394075" to R.drawable.pastor_washington_braz,
        "WPSA018942" to R.drawable.pastor_wesley_pereira,
        "AAJ509918" to R.drawable.presbitero_adair,
        "AAN493727" to R.drawable.presbitero_adao_albano,
        "DBJ098579" to R.drawable.presbitero_djalma_blackman,
        "JGR002329" to R.drawable.presbitero_joao_goulart,
        "JAP688487" to R.drawable.presbitero_joel_alves,
        "JAL021417" to R.drawable.presbitero_jovino_abreu,
        "OS479293" to R.drawable.presbitero_omar_sousa,
        "RS023755" to R.drawable.presbitero_ronan_santos,
        "WCS351481" to R.drawable.presbitero_wagner_crispim,
        "WBA032864" to R.drawable.presbitero_wesley_botelho
    )
    return credenciais[codigo]
}

@Preview(showBackground = true)
@Composable
fun PreviewCodigoCredencialScreen() {
    CodigoCredencialScreen()
}