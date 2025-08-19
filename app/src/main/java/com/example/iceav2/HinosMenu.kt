package com.example.iceav2

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class HinosMenu : ComponentActivity() {
    private lateinit var adapter: HinosAdapter
    private lateinit var hinos: List<DataHino> // Lista completa de hinos
    private lateinit var hinosFiltrados: MutableList<DataHino>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.hinos_menu)

        val searchView: androidx.appcompat.widget.SearchView = findViewById(R.id.search_view)
        searchView.queryHint = "Pesquise pelo código, nome ou trecho"
        searchView.setIconifiedByDefault(false) // Expande o SearchView ao iniciar
        searchView.isFocusable = false // Evita abrir o teclado imediatamente
        searchView.clearFocus() // Remove o foco inicial do SearchView
        // Alterar a cor do texto digitado para branco
        val searchText = searchView.findViewById<EditText>(androidx.appcompat.R.id.search_src_text)
        searchText.setTextColor(Color.BLACK)
        searchText.setHintTextColor(Color.LTGRAY)

        val recyclerView: RecyclerView = findViewById(R.id.recycler_view)
        val spinner: Spinner = findViewById(R.id.spinner_tipo)
        val tipos = resources.getStringArray(R.array.Tipos)

        val spinnerAdapter = android.widget.ArrayAdapter(
            this, android.R.layout.simple_spinner_item, tipos
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = spinnerAdapter

        // Inicializa a lista de hinos
        hinos = HinosMenuScreen(this)
        hinosFiltrados = hinos.toMutableList()

        // Configura o Adapter
        adapter = HinosAdapter(hinosFiltrados) { hinoSelecionado ->

            val intent = Intent(this, LetraHino::class.java).apply {
                putExtra("HINO_CODIGO", hinoSelecionado.codigo)
                putExtra("HINO_NOME", hinoSelecionado.nome)
                putExtra("HINO_ESTROFE1", hinoSelecionado.estrofe1)
                putExtra("HINO_REFRAO", hinoSelecionado.refrao)
                putExtra("HINO_ESTROFES", hinoSelecionado.estrofes)
                putExtra("HINO_TIPO", hinoSelecionado.tipo)
                putExtra("HINO_CIFRA", hinoSelecionado.cifra)
            }
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        spinner.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val categoriaSelecionada = tipos[position]
                filtrarHinosPorCategoria(categoriaSelecionada)
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }
        // Adiciona a lógica de busca
        searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filtrarHinos(newText)
                return true
            }
        })
    }
    private fun filtrarHinosPorCategoria(categoria: String) {
        hinosFiltrados.clear()

        if (categoria == "Filtro por tipo") {
            hinosFiltrados.addAll(hinos)
        } else {
            hinosFiltrados.addAll(hinos.filter { it.tipo == categoria })
        }

        adapter.notifyDataSetChanged()
    }

    // Método que filtra os hinos
    private fun filtrarHinos(query: String?) {
        hinosFiltrados.clear()
        if (query.isNullOrBlank()) {
            hinosFiltrados.addAll(hinos)
        } else {
            val textoBusca = query.lowercase()

            hinos.forEach { hino ->
                if (hino.codigo.contains(textoBusca) ||
                    hino.nome.lowercase().contains(textoBusca) ||
                    hino.refrao.lowercase().contains(textoBusca)
                ) {
                    hinosFiltrados.add(hino)
                }
            }
        }
        adapter.notifyDataSetChanged() // Atualiza a lista exibida
    }

    // Método que retorna a lista de hinos
    private fun HinosMenuScreen(context: Context): List<DataHino> {
        return listOf(
            DataHino("1", "A VITÓRIA DESTA IGREJA", context.getString(R.string.Hino1_Estrofe1), context.getString(R.string.Hino1_Refrão), context.getString(R.string.Hino1_Estrofes),"Oração",context.getString(R.string.cifra_1)),
            DataHino("2", "A TEUS PÉS", context.getString(R.string.Hino2_Estrofe1), context.getString(R.string.Hino2_Refrão), context.getString(R.string.Hino2_Estrofes),"Oração",context.getString(R.string.cifra_2)),
            DataHino("3", "BUSCANDO A FACE DO SENHOR", context.getString(R.string.Hino3_Estrofe1), context.getString(R.string.Hino3_Refrão), context.getString(R.string.Hino3_Estrofes),"Oração",context.getString(R.string.cifra_3)),
            DataHino("4", "CENTO E VINTE HOMENS", context.getString(R.string.Hino4_Estrofe1), context.getString(R.string.Hino4_Refrão), context.getString(R.string.Hino4_Estrofes),"Oração",context.getString(R.string.cifra_4)),
            DataHino("5", "DE JOELHO É MELHOR", context.getString(R.string.Hino5_Estrofe1), context.getString(R.string.Hino5_Refrão), context.getString(R.string.Hino5_Estrofes),"Oração",context.getString(R.string.cifra_5)),
            DataHino("6", "DERRAMA TEU ESPÍRITO", context.getString(R.string.Hino6_Estrofe1), context.getString(R.string.Hino6_Refrão), context.getString(R.string.Hino6_Estrofes),"Oração",context.getString(R.string.cifra_6)),
            DataHino("7", "O DESCANSO EM JESUS", context.getString(R.string.Hino7_Estrofe1), context.getString(R.string.Hino7_Refrão), context.getString(R.string.Hino7_Estrofes),"Oração",context.getString(R.string.cifra_7)),
            DataHino("8", "EM FERVENTE ORAÇÃO", context.getString(R.string.Hino8_Estrofe1), context.getString(R.string.Hino8_Refrão), context.getString(R.string.Hino8_Estrofes),"Oração",context.getString(R.string.cifra_8)),
            DataHino("9", "HORA BENDITA", context.getString(R.string.Hino9_Estrofe1), context.getString(R.string.Hino9_Refrão), context.getString(R.string.Hino9_Estrofes),"Oração",context.getString(R.string.cifra_9)),
            DataHino("10", "IMPLORAMOS TEU PODER", context.getString(R.string.Hino10_Estrofe1), context.getString(R.string.Hino10_Refrão), context.getString(R.string.Hino10_Estrofes),"Oração",context.getString(R.string.cifra_10)),
            DataHino("11", "LEVANTA CEDO", context.getString(R.string.Hino11_Estrofe1), context.getString(R.string.Hino11_Refrão), context.getString(R.string.Hino11_Estrofes),"Oração",context.getString(R.string.cifra_11)),
            DataHino("12", "NO JARDIM", context.getString(R.string.Hino12_Estrofe1), context.getString(R.string.Hino12_Refrão), context.getString(R.string.Hino12_Estrofes),"Oração",context.getString(R.string.cifra_12)),
            DataHino("13", "SENHOR, MANDA TEU PODER", context.getString(R.string.Hino13_Estrofe1), context.getString(R.string.Hino13_Refrão), context.getString(R.string.Hino13_Estrofes),"Oração",context.getString(R.string.cifra_13)),
            DataHino("14", "SONDA-ME Ó DEUS", context.getString(R.string.Hino14_Estrofe1), context.getString(R.string.Hino14_Refrão), context.getString(R.string.Hino14_Estrofes),"Oração",context.getString(R.string.cifra_14)),
            DataHino("15", "TEU ESPÍRITO VEM DERRAMAR", context.getString(R.string.Hino15_Estrofe1), context.getString(R.string.Hino15_Refrão), context.getString(R.string.Hino15_Estrofes),"Oração",context.getString(R.string.cifra_15)),
            DataHino("16", "VAI ORANDO", context.getString(R.string.Hino16_Estrofe1), context.getString(R.string.Hino16_Refrão), context.getString(R.string.Hino16_Estrofes),"Oração",context.getString(R.string.cifra_16)),
            DataHino("17", "VOU COM ELE ORAR", context.getString(R.string.Hino17_Estrofe1), context.getString(R.string.Hino17_Refrão), context.getString(R.string.Hino17_Estrofes),"Oração",context.getString(R.string.cifra_17)),
            DataHino("18", "VIEMOS ORAR", context.getString(R.string.Hino18_Estrofe1), context.getString(R.string.Hino18_Refrão), context.getString(R.string.Hino18_Estrofes),"Oração",context.getString(R.string.cifra_18)),
            DataHino("19", "VEM, VISITA TUA IGREJA", context.getString(R.string.Hino19_Estrofe1), context.getString(R.string.Hino19_Refrão), context.getString(R.string.Hino19_Estrofes),"Oração",context.getString(R.string.cifra_19)),
            DataHino("20", "VIVIFICA-NOS, SENHOR", context.getString(R.string.Hino20_Estrofe1), context.getString(R.string.Hino20_Refrão), context.getString(R.string.Hino20_Estrofes),"Oração",context.getString(R.string.cifra_20)),
            DataHino("21", "EU CREIO NUM SER", context.getString(R.string.Hino21_Estrofe1), context.getString(R.string.Hino21_Refrão), context.getString(R.string.Hino21_Estrofes),"Deus Pai",context.getString(R.string.cifra_21)),
            DataHino("22", "AO ABRIR O CULTO", context.getString(R.string.Hino22_Estrofe1), context.getString(R.string.Hino22_Refrão), context.getString(R.string.Hino22_Estrofes),"Culto-Abertura",context.getString(R.string.cifra_22)),
            DataHino("23", "COMUNHÃO", context.getString(R.string.Hino23_Estrofe1), context.getString(R.string.Hino23_Refrão), context.getString(R.string.Hino23_Estrofes),"Oração",context.getString(R.string.cifra_23)),
            DataHino("24", "INVOCAÇÃO E LOUVOR", context.getString(R.string.Hino24_Estrofe1), context.getString(R.string.Hino24_Refrão), context.getString(R.string.Hino24_Estrofes),"Culto-Abertura",context.getString(R.string.cifra_24)),
            DataHino("25", "PASTOR DIVINO", context.getString(R.string.Hino25_Estrofe1), context.getString(R.string.Hino25_Refrão), context.getString(R.string.Hino25_Estrofes),"Culto-Abertura",context.getString(R.string.cifra_25)),
            DataHino("26", "VEM, Ó TODO PODEROSO", context.getString(R.string.Hino26_Estrofe1), context.getString(R.string.Hino26_Refrão), context.getString(R.string.Hino26_Estrofes),"Culto-Abertura",context.getString(R.string.cifra_26)),
            DataHino("27", "SUAS PROMESSAS", context.getString(R.string.Hino27_Estrofe1), context.getString(R.string.Hino27_Refrão), context.getString(R.string.Hino27_Estrofes),"Deus Pai",context.getString(R.string.cifra_27)),
            DataHino("28", "DEUS NOS GUARDE NO SEU AMOR", context.getString(R.string.Hino28_Estrofe1), context.getString(R.string.Hino28_Refrão), context.getString(R.string.Hino28_Estrofes),"Culto-Encerramento",context.getString(R.string.cifra_28)),
            DataHino("29", "DIVINO COMPANHEIRO", context.getString(R.string.Hino29_Estrofe1), context.getString(R.string.Hino29_Refrão), context.getString(R.string.Hino29_Estrofes),"Culto-Encerramento",context.getString(R.string.cifra_29)),
            DataHino("30", "DESPEDE-NOS, Ó BOM JESUS", context.getString(R.string.Hino30_Estrofe1), context.getString(R.string.Hino30_Refrão), context.getString(R.string.Hino30_Estrofes),"Culto-Encerramento",context.getString(R.string.cifra_30)),
            DataHino("31", "AO RAIAR DO ANO NOVO", context.getString(R.string.Hino31_Estrofe1), context.getString(R.string.Hino31_Refrão), context.getString(R.string.Hino31_Estrofes),"Ano Novo",context.getString(R.string.cifra_31)),
            DataHino("32", "ANO NOVO", context.getString(R.string.Hino32_Estrofe1), context.getString(R.string.Hino32_Refrão), context.getString(R.string.Hino32_Estrofes),"Ano Novo",context.getString(R.string.cifra_32)),
            DataHino("33", "PARA OS MONTES OLHAREI", context.getString(R.string.Hino33_Estrofe1), context.getString(R.string.Hino33_Refrão), context.getString(R.string.Hino33_Estrofes),"Ano Novo",context.getString(R.string.cifra_33)),
            DataHino("34", "ALMAS GÊMEAS", context.getString(R.string.Hino34_Estrofe1), context.getString(R.string.Hino34_Refrão), context.getString(R.string.Hino34_Estrofes),"Casamento",context.getString(R.string.cifra_34)),
            DataHino("35", "BENIGNO SALVADOR", context.getString(R.string.Hino35_Estrofe1), context.getString(R.string.Hino35_Refrão), context.getString(R.string.Hino35_Estrofes),"Casamento",context.getString(R.string.cifra_35)),
            DataHino("36", "COM TUA MÃO SEGURA", context.getString(R.string.Hino36_Estrofe1), context.getString(R.string.Hino36_Refrão), context.getString(R.string.Hino36_Estrofes),"Casamento",context.getString(R.string.cifra_36)),
            DataHino("37", "DIA FESTIVO", context.getString(R.string.Hino37_Estrofe1), context.getString(R.string.Hino37_Refrão), context.getString(R.string.Hino37_Estrofes),"Casamento",context.getString(R.string.cifra_37)),
            DataHino("38", "DEUS VOS GUARDE", context.getString(R.string.Hino38_Estrofe1), context.getString(R.string.Hino38_Refrão), context.getString(R.string.Hino38_Estrofes),"Casamento",context.getString(R.string.cifra_38)),
            DataHino("39", "QUAL O ADORNO DESTA VIDA", context.getString(R.string.Hino39_Estrofe1), context.getString(R.string.Hino39_Refrão), context.getString(R.string.Hino39_Estrofes),"Casamento",context.getString(R.string.cifra_39)),
            DataHino("40", "SE AS ÁGUAS DO MAR DA VIDA", context.getString(R.string.Hino40_Estrofe1), context.getString(R.string.Hino40_Refrão), context.getString(R.string.Hino40_Estrofes),"Casamento",context.getString(R.string.cifra_40)),
            DataHino("41", "TUDO É BELO EM DERREDOR", context.getString(R.string.Hino41_Estrofe1), context.getString(R.string.Hino41_Refrão), context.getString(R.string.Hino41_Estrofes),"Casamento",context.getString(R.string.cifra_41)),
            DataHino("42", "UNIÃO VITAL", context.getString(R.string.Hino42_Estrofe1), context.getString(R.string.Hino42_Refrão), context.getString(R.string.Hino42_Estrofes),"Casamento",context.getString(R.string.cifra_42)),
            DataHino("43", "A FORMOSA JERUSALÉM", context.getString(R.string.Hino43_Estrofe1), context.getString(R.string.Hino43_Refrão), context.getString(R.string.Hino43_Estrofes),"Funeral",context.getString(R.string.cifra_43)),
            DataHino("44", "A MINHA CASA NÃO TEM A BELEZA", context.getString(R.string.Hino44_Estrofe1), context.getString(R.string.Hino44_Refrão), context.getString(R.string.Hino44_Estrofes),"Funeral",context.getString(R.string.cifra_44)),
            DataHino("45", "A BELA CIDADE", context.getString(R.string.Hino45_Estrofe1), context.getString(R.string.Hino45_Refrão), context.getString(R.string.Hino45_Estrofes),"Funeral",context.getString(R.string.cifra_45)),
            DataHino("46", "AO PASSAR O JORDÃO", context.getString(R.string.Hino46_Estrofe1), context.getString(R.string.Hino46_Refrão), context.getString(R.string.Hino46_Estrofes),"Funeral",context.getString(R.string.cifra_46)),
            DataHino("47", "A CIDADE CELESTE", context.getString(R.string.Hino47_Estrofe1), context.getString(R.string.Hino47_Refrão), context.getString(R.string.Hino47_Estrofes),"Funeral",context.getString(R.string.cifra_47)),
            DataHino("48", "CÉU DE LUZ", context.getString(R.string.Hino48_Estrofe1), context.getString(R.string.Hino48_Refrão), context.getString(R.string.Hino48_Estrofes),"Funeral",context.getString(R.string.cifra_48)),
            DataHino("49", "EU CONFIO FIRMEMENTE", context.getString(R.string.Hino49_Estrofe1), context.getString(R.string.Hino49_Refrão), context.getString(R.string.Hino49_Estrofes),"Funeral",context.getString(R.string.cifra_49)),
            DataHino("50", "FINDA A LIDA TERREAL", context.getString(R.string.Hino50_Estrofe1), context.getString(R.string.Hino50_Refrão), context.getString(R.string.Hino50_Estrofes),"Funeral",context.getString(R.string.cifra_50)),
            DataHino("51", "GLÓRIA PRA MIM", context.getString(R.string.Hino51_Estrofe1), context.getString(R.string.Hino51_Refrão), context.getString(R.string.Hino51_Estrofes),"Funeral",context.getString(R.string.cifra_51)),
            DataHino("52", "HÁ PAZ E ALEGRIA", context.getString(R.string.Hino52_Estrofe1), context.getString(R.string.Hino52_Refrão), context.getString(R.string.Hino52_Estrofes),"Funeral",context.getString(R.string.cifra_52)),
            DataHino("53", "HÁ UMA TERRA ALÉM DO RIO", context.getString(R.string.Hino53_Estrofe1), context.getString(R.string.Hino53_Refrão), context.getString(R.string.Hino53_Estrofes),"Funeral",context.getString(R.string.cifra_53)),
            DataHino("54", "LÁ NO CÉU", context.getString(R.string.Hino54_Estrofe1), context.getString(R.string.Hino54_Refrão), context.getString(R.string.Hino54_Estrofes),"Funeral",context.getString(R.string.cifra_54)),
            DataHino("55", "LUGAR DE DELÍCIAS", context.getString(R.string.Hino55_Estrofe1), context.getString(R.string.Hino55_Refrão), context.getString(R.string.Hino55_Estrofes),"Funeral",context.getString(R.string.cifra_55)),
            DataHino("56", "MAIS PERTO", context.getString(R.string.Hino56_Estrofe1), context.getString(R.string.Hino56_Refrão), context.getString(R.string.Hino56_Estrofes),"Funeral",context.getString(R.string.cifra_56)),
            DataHino("57", "NÓS RECEBEREMOS LÁ", context.getString(R.string.Hino57_Estrofe1), context.getString(R.string.Hino57_Refrão), context.getString(R.string.Hino57_Estrofes),"Funeral",context.getString(R.string.cifra_57)),
            DataHino("58", "NO CÉU HÁ MUITAS COISAS", context.getString(R.string.Hino58_Estrofe1), context.getString(R.string.Hino58_Refrão), context.getString(R.string.Hino58_Estrofes),"Funeral",context.getString(R.string.cifra_58)),
            DataHino("59", "NA MANSÃO DO SALVADOR", context.getString(R.string.Hino59_Estrofe1), context.getString(R.string.Hino59_Refrão), context.getString(R.string.Hino59_Estrofes),"Funeral",context.getString(R.string.cifra_59)),
            DataHino("60", "NO CÉU NÃO ENTRA PECADO", context.getString(R.string.Hino60_Estrofe1), context.getString(R.string.Hino60_Refrão), context.getString(R.string.Hino60_Estrofes),"Funeral",context.getString(R.string.cifra_60)),
            DataHino("61", "OH! QUE SAUDOSA LEMBRANÇA", context.getString(R.string.Hino61_Estrofe1), context.getString(R.string.Hino61_Refrão), context.getString(R.string.Hino61_Estrofes),"Funeral",context.getString(R.string.cifra_61)),
            DataHino("62", "O PEREGRINO NA TERRA", context.getString(R.string.Hino62_Estrofe1), context.getString(R.string.Hino62_Refrão), context.getString(R.string.Hino62_Estrofes),"Funeral",context.getString(R.string.cifra_62)),
            DataHino("63", "PÁTRIA CELESTIAL", context.getString(R.string.Hino63_Estrofe1), context.getString(R.string.Hino63_Refrão), context.getString(R.string.Hino63_Estrofes),"Funeral",context.getString(R.string.cifra_63)),
            DataHino("64", "QUERIDO LAR", context.getString(R.string.Hino64_Estrofe1), context.getString(R.string.Hino64_Refrão), context.getString(R.string.Hino64_Estrofes),"Funeral",context.getString(R.string.cifra_64)),
            DataHino("65", "SEMPRE FIRME", context.getString(R.string.Hino65_Estrofe1), context.getString(R.string.Hino65_Refrão), context.getString(R.string.Hino65_Estrofes),"Funeral",context.getString(R.string.cifra_65)),
            DataHino("66", "SIÃO, CIDADE TÃO LINDA", context.getString(R.string.Hino66_Estrofe1), context.getString(R.string.Hino66_Refrão), context.getString(R.string.Hino66_Estrofes),"Funeral",context.getString(R.string.cifra_66)),
            DataHino("67", "TERRA FELIZ", context.getString(R.string.Hino67_Estrofe1), context.getString(R.string.Hino67_Refrão), context.getString(R.string.Hino67_Estrofes),"Funeral",context.getString(R.string.cifra_67)),
            DataHino("68", "TUDO FELIZ", context.getString(R.string.Hino68_Estrofe1), context.getString(R.string.Hino68_Refrão), context.getString(R.string.Hino68_Estrofes),"Funeral",context.getString(R.string.cifra_68)),
            DataHino("69", "TERRA DE DEUS", context.getString(R.string.Hino69_Estrofe1), context.getString(R.string.Hino69_Refrão), context.getString(R.string.Hino69_Estrofes),"Funeral",context.getString(R.string.cifra_69)),
            DataHino("70", "VOU Ó PÁTRIA", context.getString(R.string.Hino70_Estrofe1), context.getString(R.string.Hino70_Refrão), context.getString(R.string.Hino70_Estrofes),"Funeral",context.getString(R.string.cifra_70)),
            DataHino("71", "ADORAÇÃO", context.getString(R.string.Hino71_Estrofe1), context.getString(R.string.Hino71_Refrão), context.getString(R.string.Hino71_Estrofes),"Deus Pai",context.getString(R.string.cifra_71)),
            DataHino("72", "ALÉM DO NOSSO ENTENDIMENTO", context.getString(R.string.Hino72_Estrofe1), context.getString(R.string.Hino72_Refrão), context.getString(R.string.Hino72_Estrofes),"Deus Pai",context.getString(R.string.cifra_72)),
            DataHino("73", "A DEUS DEMOS GLÓRIA", context.getString(R.string.Hino73_Estrofe1), context.getString(R.string.Hino73_Refrão), context.getString(R.string.Hino73_Estrofes),"Deus Pai",context.getString(R.string.cifra_73)),
            DataHino("74", "CASTELO FORTE", context.getString(R.string.Hino74_Estrofe1), context.getString(R.string.Hino74_Refrão), context.getString(R.string.Hino74_Estrofes),"Deus Pai",context.getString(R.string.cifra_74)),
            DataHino("75", "DEUS ENVIOU", context.getString(R.string.Hino75_Estrofe1), context.getString(R.string.Hino75_Refrão), context.getString(R.string.Hino75_Estrofes),"Deus Pai",context.getString(R.string.cifra_75)),
            DataHino("76", "DEUS VELARÁ POR TI", context.getString(R.string.Hino76_Estrofe1), context.getString(R.string.Hino76_Refrão), context.getString(R.string.Hino76_Estrofes),"Deus Pai",context.getString(R.string.cifra_76)),
            DataHino("77", "DEUS VIVO", context.getString(R.string.Hino77_Estrofe1), context.getString(R.string.Hino77_Refrão), context.getString(R.string.Hino77_Estrofes),"Deus Pai",context.getString(R.string.cifra_77)),
            DataHino("78", "DEUS CUIDARÁ DE TI", context.getString(R.string.Hino78_Estrofe1), context.getString(R.string.Hino78_Refrão), context.getString(R.string.Hino78_Estrofes),"Deus Pai",context.getString(R.string.cifra_78)),
            DataHino("79", "DESLUMBRANTE", context.getString(R.string.Hino79_Estrofe1), context.getString(R.string.Hino79_Refrão), context.getString(R.string.Hino79_Estrofes),"Deus Pai",context.getString(R.string.cifra_79)),
            DataHino("80", "FALA, FALA, SENHOR", context.getString(R.string.Hino80_Estrofe1), context.getString(R.string.Hino80_Refrão), context.getString(R.string.Hino80_Estrofes),"Deus Pai",context.getString(R.string.cifra_80)),
            DataHino("81", "FIGUEIRA", context.getString(R.string.Hino81_Estrofe1), context.getString(R.string.Hino81_Refrão), context.getString(R.string.Hino81_Estrofes),"Deus Pai",context.getString(R.string.cifra_81)),
            DataHino("82", "GRATA NOVA", context.getString(R.string.Hino82_Estrofe1), context.getString(R.string.Hino82_Refrão), context.getString(R.string.Hino82_Estrofes),"Deus Pai",context.getString(R.string.cifra_82)),
            DataHino("83", "LOUVOR", context.getString(R.string.Hino83_Estrofe1), context.getString(R.string.Hino83_Refrão), context.getString(R.string.Hino83_Estrofes),"Diversos",context.getString(R.string.cifra_83)),
            DataHino("84", "LOUVAMOS-TE, Ó DEUS", context.getString(R.string.Hino84_Estrofe1), context.getString(R.string.Hino84_Refrão), context.getString(R.string.Hino84_Estrofes),"Deus Pai",context.getString(R.string.cifra_84)),
            DataHino("85", "MARAVILHAS DIVINAS", context.getString(R.string.Hino85_Estrofe1), context.getString(R.string.Hino85_Refrão), context.getString(R.string.Hino85_Estrofes),"Deus Pai",context.getString(R.string.cifra_85)),
            DataHino("86", "NINGUÉM SE ESCONDE", context.getString(R.string.Hino86_Estrofe1), context.getString(R.string.Hino86_Refrão), context.getString(R.string.Hino86_Estrofes),"Deus Pai",context.getString(R.string.cifra_86)),
            DataHino("87", "O GRANDE EU SOU", context.getString(R.string.Hino87_Estrofe1), context.getString(R.string.Hino87_Refrão), context.getString(R.string.Hino87_Estrofes),"Deus Pai",context.getString(R.string.cifra_87)),
            DataHino("88", "O SENHOR DA CEIFA CHAMA", context.getString(R.string.Hino88_Estrofe1), context.getString(R.string.Hino88_Refrão), context.getString(R.string.Hino88_Estrofes),"Deus Pai",context.getString(R.string.cifra_88)),
            DataHino("89", "PLANO DE DEUS", context.getString(R.string.Hino89_Estrofe1), context.getString(R.string.Hino89_Refrão), context.getString(R.string.Hino89_Estrofes),"Deus Pai",context.getString(R.string.cifra_89)),
            DataHino("90", "SENHOR MEU DEUS", context.getString(R.string.Hino90_Estrofe1), context.getString(R.string.Hino90_Refrão), context.getString(R.string.Hino90_Estrofes),"Deus Pai",context.getString(R.string.cifra_90)),
            DataHino("91", "SALMO 51", context.getString(R.string.Hino91_Estrofe1), context.getString(R.string.Hino91_Refrão), context.getString(R.string.Hino91_Estrofes),"Deus Pai",context.getString(R.string.cifra_91)),
            DataHino("92", "SANTO", context.getString(R.string.Hino92_Estrofe1), context.getString(R.string.Hino92_Refrão), context.getString(R.string.Hino92_Estrofes),"Deus Pai",context.getString(R.string.cifra_92)),
            DataHino("93", "GLÓRIA AO SALVADOR", context.getString(R.string.Hino93_Estrofe1), context.getString(R.string.Hino93_Refrão), context.getString(R.string.Hino93_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_93)),
            DataHino("94", "INABALÁVEL", context.getString(R.string.Hino94_Estrofe1), context.getString(R.string.Hino94_Refrão), context.getString(R.string.Hino94_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_94)),
            DataHino("95", "LOUVAI A JESUS", context.getString(R.string.Hino95_Estrofe1), context.getString(R.string.Hino95_Refrão), context.getString(R.string.Hino95_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_95)),
            DataHino("96", "PLENA PAZ", context.getString(R.string.Hino96_Estrofe1), context.getString(R.string.Hino96_Refrão), context.getString(R.string.Hino96_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_96)),
            DataHino("97", "SAUDAI JESUS", context.getString(R.string.Hino97_Estrofe1), context.getString(R.string.Hino97_Refrão), context.getString(R.string.Hino97_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_97)),
            DataHino("98", "VEM, CELESTE REDENTOR", context.getString(R.string.Hino98_Estrofe1), context.getString(R.string.Hino98_Refrão), context.getString(R.string.Hino98_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_98)),
            DataHino("99", "VIVA CRISTO", context.getString(R.string.Hino99_Estrofe1), context.getString(R.string.Hino99_Refrão), context.getString(R.string.Hino99_Estrofes),"Deus Filho-Louvores",context.getString(R.string.cifra_99)),
            DataHino("100", "MAL SUPÕE AQUELA GENTE", context.getString(R.string.Hino100_Estrofe1), context.getString(R.string.Hino100_Refrão), context.getString(R.string.Hino100_Estrofes),"Deus Filho-Nascimento",context.getString(R.string.cifra_100)),
            DataHino("101", "NÃO HAVIA LUGAR", context.getString(R.string.Hino101_Estrofe1), context.getString(R.string.Hino101_Refrão), context.getString(R.string.Hino101_Estrofes),"Deus Filho-Nascimento",context.getString(R.string.cifra_101)),
            DataHino("102", "NOITE DE PAZ", context.getString(R.string.Hino102_Estrofe1), context.getString(R.string.Hino102_Refrão), context.getString(R.string.Hino102_Estrofes),"Deus Filho-Nascimento",context.getString(R.string.cifra_102)),
            DataHino("103", "OH VINDE FIÉIS", context.getString(R.string.Hino103_Estrofe1), context.getString(R.string.Hino103_Refrão), context.getString(R.string.Hino103_Estrofes),"Deus Filho-Nascimento",context.getString(R.string.cifra_103)),
            DataHino("104", "O PRIMEIRO NATAL", context.getString(R.string.Hino104_Estrofe1), context.getString(R.string.Hino104_Refrão), context.getString(R.string.Hino104_Estrofes),"Deus Filho-Nascimento",context.getString(R.string.cifra_104)),
            DataHino("105", "TUDO É PAZ", context.getString(R.string.Hino105_Estrofe1), context.getString(R.string.Hino105_Refrão), context.getString(R.string.Hino105_Estrofes),"Deus Filho-Nascimento",context.getString(R.string.cifra_105)),
            DataHino("106", "A MENSAGEM DA CRUZ", context.getString(R.string.Hino106_Estrofe1), context.getString(R.string.Hino106_Refrão), context.getString(R.string.Hino106_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_106)),
            DataHino("107", "CENÁRIO DE DOR", context.getString(R.string.Hino107_Estrofe1), context.getString(R.string.Hino107_Refrão), context.getString(R.string.Hino107_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_107)),
            DataHino("108", "ELE SOFREU POR MIM", context.getString(R.string.Hino108_Estrofe1), context.getString(R.string.Hino108_Refrão), context.getString(R.string.Hino108_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_108)),
            DataHino("109", "JESUS NAZARENO", context.getString(R.string.Hino109_Estrofe1), context.getString(R.string.Hino109_Refrão), context.getString(R.string.Hino109_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_109)),
            DataHino("110", "MADEIRO LAVRADO", context.getString(R.string.Hino110_Estrofe1), context.getString(R.string.Hino110_Refrão), context.getString(R.string.Hino110_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_110)),
            DataHino("111", "BREVE NOTÍCIA", context.getString(R.string.Hino111_Estrofe1), context.getString(R.string.Hino111_Refrão), context.getString(R.string.Hino111_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_111)),
            DataHino("112", "PRENDERAM CRISTO", context.getString(R.string.Hino112_Estrofe1), context.getString(R.string.Hino112_Refrão), context.getString(R.string.Hino112_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_112)),
            DataHino("113", "SE ISTO NÃO FOR AMOR", context.getString(R.string.Hino113_Estrofe1), context.getString(R.string.Hino113_Refrão), context.getString(R.string.Hino113_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_113)),
            DataHino("114", "PODER DO SANGUE", context.getString(R.string.Hino114_Estrofe1), context.getString(R.string.Hino114_Refrão), context.getString(R.string.Hino114_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_114)),
            DataHino("115", "MEU REDENTOR", context.getString(R.string.Hino115_Estrofe1), context.getString(R.string.Hino115_Refrão), context.getString(R.string.Hino115_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_115)),
            DataHino("116", "MEU JESUS! MEU JESUS!", context.getString(R.string.Hino116_Estrofe1), context.getString(R.string.Hino116_Refrão), context.getString(R.string.Hino116_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_116)),
            DataHino("117", "O PRECIOSO SANGUE", context.getString(R.string.Hino117_Estrofe1), context.getString(R.string.Hino117_Refrão), context.getString(R.string.Hino117_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_117)),
            DataHino("118", "PELO SANGUE", context.getString(R.string.Hino118_Estrofe1), context.getString(R.string.Hino118_Refrão), context.getString(R.string.Hino118_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_118)),
            DataHino("119", "QUAL O PREÇO DO PERDÃO", context.getString(R.string.Hino119_Estrofe1), context.getString(R.string.Hino119_Refrão), context.getString(R.string.Hino119_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_119)),
            DataHino("120", "SALVO ESTÁS LIMPO ESTÁS", context.getString(R.string.Hino120_Estrofe1), context.getString(R.string.Hino120_Refrão), context.getString(R.string.Hino120_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_120)),
            DataHino("121", "SOB O TEU SANGUE", context.getString(R.string.Hino121_Estrofe1), context.getString(R.string.Hino121_Refrão), context.getString(R.string.Hino121_Estrofes),"Deus Filho-Seu sangue",context.getString(R.string.cifra_121)),
            DataHino("122", "ETERNA ROCHA", context.getString(R.string.Hino122_Estrofe1), context.getString(R.string.Hino122_Refrão), context.getString(R.string.Hino122_Estrofes),"Deus Filho-Sua morte",context.getString(R.string.cifra_122)),
            DataHino("123", "ESCRAVA RESGATADA", context.getString(R.string.Hino123_Estrofe1), context.getString(R.string.Hino123_Refrão), context.getString(R.string.Hino123_Estrofes),"Deus Filho-Sua morte",context.getString(R.string.cifra_123)),
            DataHino("124", "ROCHA ETERNA", context.getString(R.string.Hino124_Estrofe1), context.getString(R.string.Hino124_Refrão), context.getString(R.string.Hino124_Estrofes),"Deus Filho-Sua morte",context.getString(R.string.cifra_124)),
            DataHino("125", "SUBSTITUIÇÃO", context.getString(R.string.Hino125_Estrofe1), context.getString(R.string.Hino125_Refrão), context.getString(R.string.Hino125_Estrofes),"Deus Filho-Sua morte",context.getString(R.string.cifra_125)),
            DataHino("126", "RESSUSCITOU", context.getString(R.string.Hino126_Estrofe1), context.getString(R.string.Hino126_Refrão), context.getString(R.string.Hino126_Estrofes),"Deus Filho-Sua ressurreição",context.getString(R.string.cifra_126)),
            DataHino("127", "RESSURREIÇÃO", context.getString(R.string.Hino127_Estrofe1), context.getString(R.string.Hino127_Refrão), context.getString(R.string.Hino127_Estrofes),"Deus Filho-Sua ressurreição",context.getString(R.string.cifra_127)),
            DataHino("128", "RESSURGIU", context.getString(R.string.Hino128_Estrofe1), context.getString(R.string.Hino128_Refrão), context.getString(R.string.Hino128_Estrofes),"Deus Filho-Sua ressurreição",context.getString(R.string.cifra_128)),
            DataHino("129", "A VOZ DE JESUS", context.getString(R.string.Hino129_Estrofe1), context.getString(R.string.Hino129_Refrão), context.getString(R.string.Hino129_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_129)),
            DataHino("130", "CRISTO É PEDRA FINA", context.getString(R.string.Hino130_Estrofe1), context.getString(R.string.Hino130_Refrão), context.getString(R.string.Hino130_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_130)),
            DataHino("131", "CONTA PRA JESUS", context.getString(R.string.Hino131_Estrofe1), context.getString(R.string.Hino131_Refrão), context.getString(R.string.Hino131_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_131)),
            DataHino("132", "CRER E OBSERVAR", context.getString(R.string.Hino132_Estrofe1), context.getString(R.string.Hino132_Refrão), context.getString(R.string.Hino132_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_132)),
            DataHino("133", "COM JESUS", context.getString(R.string.Hino133_Estrofe1), context.getString(R.string.Hino133_Refrão), context.getString(R.string.Hino133_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_133)),
            DataHino("134", "ERAM CEM OVELHAS", context.getString(R.string.Hino134_Estrofe1), context.getString(R.string.Hino134_Refrão), context.getString(R.string.Hino134_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_134)),
            DataHino("135", "CRISTO PRA MIM", context.getString(R.string.Hino135_Estrofe1), context.getString(R.string.Hino135_Refrão), context.getString(R.string.Hino135_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_135)),
            DataHino("136", "DEUS TOMARÁ CONTA DE TI", context.getString(R.string.Hino136_Estrofe1), context.getString(R.string.Hino136_Refrão), context.getString(R.string.Hino136_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_136)),
            DataHino("137", "DOIS DISCÍPULOS NO CAMINHO", context.getString(R.string.Hino137_Estrofe1), context.getString(R.string.Hino137_Refrão), context.getString(R.string.Hino137_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_137)),
            DataHino("138", "EM JESUS", context.getString(R.string.Hino138_Estrofe1), context.getString(R.string.Hino138_Refrão), context.getString(R.string.Hino138_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_138)),
            DataHino("139", "FALA, JESUS QUERIDO", context.getString(R.string.Hino139_Estrofe1), context.getString(R.string.Hino139_Refrão), context.getString(R.string.Hino139_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_139)),
            DataHino("140", "FIRMEZA", context.getString(R.string.Hino140_Estrofe1), context.getString(R.string.Hino140_Refrão), context.getString(R.string.Hino140_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_140)),
            DataHino("141", "JESUS, O BOM AMIGO", context.getString(R.string.Hino141_Estrofe1), context.getString(R.string.Hino141_Refrão), context.getString(R.string.Hino141_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_141)),
            DataHino("142", "JESUS, O BOM PASTOR", context.getString(R.string.Hino142_Estrofe1), context.getString(R.string.Hino142_Refrão), context.getString(R.string.Hino142_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_142)),
            DataHino("143", "MUI TRISTE EU ANDAVA", context.getString(R.string.Hino143_Estrofe1), context.getString(R.string.Hino143_Refrão), context.getString(R.string.Hino143_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_143)),
            DataHino("144", "MEU SENHOR, SOU TEU", context.getString(R.string.Hino144_Estrofe1), context.getString(R.string.Hino144_Refrão), context.getString(R.string.Hino144_Estrofes),"Deus Filho-Sua morte",context.getString(R.string.cifra_144)),
            DataHino("145", "NÃO TEMAS", context.getString(R.string.Hino145_Estrofe1), context.getString(R.string.Hino145_Refrão), context.getString(R.string.Hino145_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_145)),
            DataHino("146", "NÃO SOU MEU", context.getString(R.string.Hino146_Estrofe1), context.getString(R.string.Hino146_Refrão), context.getString(R.string.Hino146_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_146)),
            DataHino("147", "NÃO POSSO EXPLICAR", context.getString(R.string.Hino147_Estrofe1), context.getString(R.string.Hino147_Refrão), context.getString(R.string.Hino147_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_147)),
            DataHino("148", "OH! JESUS ME AMA", context.getString(R.string.Hino148_Estrofe1), context.getString(R.string.Hino148_Refrão), context.getString(R.string.Hino148_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_148)),
            DataHino("149", "ONDE QUER QUE SEJA", context.getString(R.string.Hino149_Estrofe1), context.getString(R.string.Hino149_Refrão), context.getString(R.string.Hino149_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_149)),
            DataHino("150", "OH! MEU JESUS", context.getString(R.string.Hino150_Estrofe1), context.getString(R.string.Hino150_Refrão), context.getString(R.string.Hino150_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_150)),
            DataHino("151", "O PILOTO", context.getString(R.string.Hino151_Estrofe1), context.getString(R.string.Hino151_Refrão), context.getString(R.string.Hino151_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_151)),
            DataHino("152", "O AMOR INESGOTÁVEL", context.getString(R.string.Hino152_Estrofe1), context.getString(R.string.Hino152_Refrão), context.getString(R.string.Hino152_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_152)),
            DataHino("153", "O BONDOSO AMIGO", context.getString(R.string.Hino153_Estrofe1), context.getString(R.string.Hino153_Refrão), context.getString(R.string.Hino153_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_153)),
            DataHino("154", "PELO VALE ESCURO", context.getString(R.string.Hino154_Estrofe1), context.getString(R.string.Hino154_Refrão), context.getString(R.string.Hino154_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_154)),
            DataHino("155", "PENSANDO EM JESUS", context.getString(R.string.Hino155_Estrofe1), context.getString(R.string.Hino155_Refrão), context.getString(R.string.Hino155_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_155)),
            DataHino("156", "PARA ONDE FÔR, IREI", context.getString(R.string.Hino156_Estrofe1), context.getString(R.string.Hino156_Refrão), context.getString(R.string.Hino156_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_156)),
            DataHino("157", "QUERO O SALVADOR COMIGO", context.getString(R.string.Hino157_Estrofe1), context.getString(R.string.Hino157_Refrão), context.getString(R.string.Hino157_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_157)),
            DataHino("158", "QUEM TEM JESUS TEM TUDO", context.getString(R.string.Hino158_Estrofe1), context.getString(R.string.Hino158_Refrão), context.getString(R.string.Hino158_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_158)),
            DataHino("159", "QUERO ANDAR", context.getString(R.string.Hino159_Estrofe1), context.getString(R.string.Hino159_Refrão), context.getString(R.string.Hino159_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_159)),
            DataHino("160", "REFÚGIO VERDADEIRO", context.getString(R.string.Hino160_Estrofe1), context.getString(R.string.Hino160_Refrão), context.getString(R.string.Hino160_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_160)),
            DataHino("161", "ROCHEDO FORTE É O SENHOR", context.getString(R.string.Hino161_Estrofe1), context.getString(R.string.Hino161_Refrão), context.getString(R.string.Hino161_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_161)),
            DataHino("162", "SEGURA NA MÃO DE DEUS", context.getString(R.string.Hino162_Estrofe1), context.getString(R.string.Hino162_Refrão), context.getString(R.string.Hino162_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_162)),
            DataHino("163", "SOU FELIZ", context.getString(R.string.Hino163_Estrofe1), context.getString(R.string.Hino163_Refrão), context.getString(R.string.Hino163_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_163)),
            DataHino("164", "SE CRISTO COMIGO VAI", context.getString(R.string.Hino164_Estrofe1), context.getString(R.string.Hino164_Refrão), context.getString(R.string.Hino164_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_164)),
            DataHino("165", "TUDO ENTREGAREI", context.getString(R.string.Hino165_Estrofe1), context.getString(R.string.Hino165_Refrão), context.getString(R.string.Hino165_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_165)),
            DataHino("166", "UM DIA JESUS ACHOU-ME", context.getString(R.string.Hino166_Estrofe1), context.getString(R.string.Hino166_Refrão), context.getString(R.string.Hino166_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_166)),
            DataHino("167", "UMA FLOR GLORIOSA", context.getString(R.string.Hino167_Estrofe1), context.getString(R.string.Hino167_Refrão), context.getString(R.string.Hino167_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_167)),
            DataHino("168", "AO CÉU EU JÁ VOU", context.getString(R.string.Hino168_Estrofe1), context.getString(R.string.Hino168_Refrão), context.getString(R.string.Hino168_Estrofes),"Testemunho",context.getString(R.string.cifra_168)),
            DataHino("169", "AO ESTRUGIR A TROMBETA", context.getString(R.string.Hino169_Estrofe1), context.getString(R.string.Hino169_Refrão), context.getString(R.string.Hino169_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_169)),
            DataHino("170", "BREVE JESUS VIRÁ", context.getString(R.string.Hino170_Estrofe1), context.getString(R.string.Hino170_Refrão), context.getString(R.string.Hino170_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_170)),
            DataHino("171", "BREVE VEREI! O BOM JESUS", context.getString(R.string.Hino171_Estrofe1), context.getString(R.string.Hino171_Refrão), context.getString(R.string.Hino171_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_171)),
            DataHino("172", "BREVEMENTE PARTIREI", context.getString(R.string.Hino172_Estrofe1), context.getString(R.string.Hino172_Refrão), context.getString(R.string.Hino172_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_172)),
            DataHino("173", "CRISTO VOLTA", context.getString(R.string.Hino173_Estrofe1), context.getString(R.string.Hino173_Refrão), context.getString(R.string.Hino173_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_173)),
            DataHino("174", "CRISTO VOLTARÁ", context.getString(R.string.Hino174_Estrofe1), context.getString(R.string.Hino174_Refrão), context.getString(R.string.Hino174_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_174)),
            DataHino("175", "CRISTO VEM ME BUSCAR", context.getString(R.string.Hino175_Estrofe1), context.getString(R.string.Hino175_Refrão), context.getString(R.string.Hino175_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_175)),
            DataHino("176", "CRISTO VIRÁ", context.getString(R.string.Hino176_Estrofe1), context.getString(R.string.Hino176_Refrão), context.getString(R.string.Hino176_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_176)),
            DataHino("177", "CRISTO, EM BREVE, VEM", context.getString(R.string.Hino177_Estrofe1), context.getString(R.string.Hino177_Refrão), context.getString(R.string.Hino177_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_177)),
            DataHino("178", "ESTÁ CHEGANDO A HORA", context.getString(R.string.Hino178_Estrofe1), context.getString(R.string.Hino178_Refrão), context.getString(R.string.Hino178_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_178)),
            DataHino("179", "FACE A FACE", context.getString(R.string.Hino179_Estrofe1), context.getString(R.string.Hino179_Refrão), context.getString(R.string.Hino179_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_179)),
            DataHino("180", "FACE A FACE", context.getString(R.string.Hino180_Estrofe1), context.getString(R.string.Hino180_Refrão), context.getString(R.string.Hino180_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_180)),
            DataHino("181", "JESUS VOLTARÁ", context.getString(R.string.Hino181_Estrofe1), context.getString(R.string.Hino181_Refrão), context.getString(R.string.Hino181_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_181)),
            DataHino("182", "LEVANTAI OS VOSSOS OLHOS", context.getString(R.string.Hino182_Estrofe1), context.getString(R.string.Hino182_Refrão), context.getString(R.string.Hino182_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_182)),
            DataHino("183", "MARANATA", context.getString(R.string.Hino183_Estrofe1), context.getString(R.string.Hino183_Refrão), context.getString(R.string.Hino183_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_183)),
            DataHino("184", "MANHÃ DO JUIZO", context.getString(R.string.Hino184_Estrofe1), context.getString(R.string.Hino184_Refrão), context.getString(R.string.Hino184_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_184)),
            DataHino("185", "CRISTO CURA, SIM!", context.getString(R.string.Hino185_Estrofe1), context.getString(R.string.Hino185_Refrão), context.getString(R.string.Hino185_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_185)),
            DataHino("186", "NOSSA ESPERANÇA", context.getString(R.string.Hino186_Estrofe1), context.getString(R.string.Hino186_Refrão), context.getString(R.string.Hino186_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_186)),
            DataHino("187", "O DIA DO TRIUNFO DE JESUS", context.getString(R.string.Hino187_Estrofe1), context.getString(R.string.Hino187_Refrão), context.getString(R.string.Hino187_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_187)),
            DataHino("188", "O FESTIM DE GLÓRIA", context.getString(R.string.Hino188_Estrofe1), context.getString(R.string.Hino188_Refrão), context.getString(R.string.Hino188_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_188)),
            DataHino("189", "O REI ESTÁ VOLTANDO", context.getString(R.string.Hino189_Estrofe1), context.getString(R.string.Hino189_Refrão), context.getString(R.string.Hino189_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_189)),
            DataHino("190", "QUÃO GLORIOSO SERÁ O AMANHÃ", context.getString(R.string.Hino190_Estrofe1), context.getString(R.string.Hino190_Refrão), context.getString(R.string.Hino190_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_190)),
            DataHino("191", "DESEJO DA ALMA", context.getString(R.string.Hino191_Estrofe1), context.getString(R.string.Hino191_Refrão), context.getString(R.string.Hino191_Estrofes),"Deus Espírito Santo",context.getString(R.string.cifra_191)),
            DataHino("192", "O DOM CELESTE", context.getString(R.string.Hino192_Estrofe1), context.getString(R.string.Hino192_Refrão), context.getString(R.string.Hino192_Estrofes),"Deus Espírito Santo",context.getString(R.string.cifra_192)),
            DataHino("193", "O BOM CONSOLADOR", context.getString(R.string.Hino193_Estrofe1), context.getString(R.string.Hino193_Refrão), context.getString(R.string.Hino193_Estrofes),"Deus Espírito Santo",context.getString(R.string.cifra_193)),
            DataHino("194", "A MÃO DO ARADO", context.getString(R.string.Hino194_Estrofe1), context.getString(R.string.Hino194_Refrão), context.getString(R.string.Hino194_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_194)),
            DataHino("195", "A LUZ DO CÉU", context.getString(R.string.Hino195_Estrofe1), context.getString(R.string.Hino195_Refrão), context.getString(R.string.Hino195_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_195)),
            DataHino("196", "EU ERA TRISTE", context.getString(R.string.Hino196_Estrofe1), context.getString(R.string.Hino196_Refrão), context.getString(R.string.Hino196_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_196)),
            DataHino("197", "FIRME NAS PROMESSAS", context.getString(R.string.Hino197_Estrofe1), context.getString(R.string.Hino197_Refrão), context.getString(R.string.Hino197_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_197)),
            DataHino("198", "A DECISÃO", context.getString(R.string.Hino198_Estrofe1), context.getString(R.string.Hino198_Refrão), context.getString(R.string.Hino198_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_198)),
            DataHino("199", "CONVERSÃO", context.getString(R.string.Hino199_Estrofe1), context.getString(R.string.Hino199_Refrão), context.getString(R.string.Hino199_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_199)),
            DataHino("200", "DE VALOR EM VALOR", context.getString(R.string.Hino200_Estrofe1), context.getString(R.string.Hino200_Refrão), context.getString(R.string.Hino200_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_200)),
            DataHino("201", "ESTOU SEGURO", context.getString(R.string.Hino201_Estrofe1), context.getString(R.string.Hino201_Refrão), context.getString(R.string.Hino201_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_201)),
            DataHino("202", "HOJE SOU FELIZ", context.getString(R.string.Hino202_Estrofe1), context.getString(R.string.Hino202_Refrão), context.getString(R.string.Hino202_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_202)),
            DataHino("203", "JESUS, MEU SALVADOR", context.getString(R.string.Hino203_Estrofe1), context.getString(R.string.Hino203_Refrão), context.getString(R.string.Hino203_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_203)),
            DataHino("204", "JUNTO A TI", context.getString(R.string.Hino204_Estrofe1), context.getString(R.string.Hino204_Refrão), context.getString(R.string.Hino204_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_204)),
            DataHino("205", "JESUS, MEU ETERNO REDENTOR", context.getString(R.string.Hino205_Estrofe1), context.getString(R.string.Hino205_Refrão), context.getString(R.string.Hino205_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_205)),
            DataHino("206", "LIVRE ESTOU", context.getString(R.string.Hino206_Estrofe1), context.getString(R.string.Hino206_Refrão), context.getString(R.string.Hino206_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_206)),
            DataHino("207", "LIVRO DA VIDA", context.getString(R.string.Hino207_Estrofe1), context.getString(R.string.Hino207_Refrão), context.getString(R.string.Hino207_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_207)),
            DataHino("208", "HORA BENDITA DE ORAÇÃO", context.getString(R.string.Hino208_Estrofe1), context.getString(R.string.Hino208_Refrão), context.getString(R.string.Hino208_Estrofes),"Oração",context.getString(R.string.cifra_208)),
            DataHino("209", "NASCER DE NOVO", context.getString(R.string.Hino209_Estrofe1), context.getString(R.string.Hino209_Refrão), context.getString(R.string.Hino209_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_209)),
            DataHino("210", "OS BEM AVENTURADOS", context.getString(R.string.Hino210_Estrofe1), context.getString(R.string.Hino210_Refrão), context.getString(R.string.Hino210_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_210)),
            DataHino("211", "RESOLUÇÃO", context.getString(R.string.Hino211_Estrofe1), context.getString(R.string.Hino211_Refrão), context.getString(R.string.Hino211_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_211)),
            DataHino("212", "SENHOR QUE SÃO AQUELES", context.getString(R.string.Hino212_Estrofe1), context.getString(R.string.Hino212_Refrão), context.getString(R.string.Hino212_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_212)),
            DataHino("213", "SERVIR A JESUS", context.getString(R.string.Hino213_Estrofe1), context.getString(R.string.Hino213_Refrão), context.getString(R.string.Hino213_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_213)),
            DataHino("214", "SEGURANÇA", context.getString(R.string.Hino214_Estrofe1), context.getString(R.string.Hino214_Refrão), context.getString(R.string.Hino214_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_214)),
            DataHino("215", "UM VASO DE BÊNÇÃO", context.getString(R.string.Hino215_Estrofe1), context.getString(R.string.Hino215_Refrão), context.getString(R.string.Hino215_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_215)),
            DataHino("216", "UM PECADOR REMIDO", context.getString(R.string.Hino216_Estrofe1), context.getString(R.string.Hino216_Refrão), context.getString(R.string.Hino216_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_216)),
            DataHino("217", "VAMOS PARA O CÉU", context.getString(R.string.Hino217_Estrofe1), context.getString(R.string.Hino217_Refrão), context.getString(R.string.Hino217_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_217)),
            DataHino("218", "VEM, INFLAMA", context.getString(R.string.Hino218_Estrofe1), context.getString(R.string.Hino218_Refrão), context.getString(R.string.Hino218_Estrofes),"Batismo nas águas",context.getString(R.string.cifra_218)),
            DataHino("219", "A RIQUEZA DIVINAL", context.getString(R.string.Hino219_Estrofe1), context.getString(R.string.Hino219_Refrão), context.getString(R.string.Hino219_Estrofes),"Cura Divina",context.getString(R.string.cifra_219)),
            DataHino("220", "É ASSIM QUE VAI SER", context.getString(R.string.Hino220_Estrofe1), context.getString(R.string.Hino220_Refrão), context.getString(R.string.Hino220_Estrofes),"Cura Divina",context.getString(R.string.cifra_220)),
            DataHino("221", "JESUS TE QUER CURAR", context.getString(R.string.Hino221_Estrofe1), context.getString(R.string.Hino221_Refrão), context.getString(R.string.Hino221_Estrofes),"Cura Divina",context.getString(R.string.cifra_221)),
            DataHino("222", "MÃOS ENSANGÜENTADAS", context.getString(R.string.Hino222_Estrofe1), context.getString(R.string.Hino222_Refrão), context.getString(R.string.Hino222_Estrofes),"Cura Divina",context.getString(R.string.cifra_222)),
            DataHino("223", "OS ENFERMOS SÃO CURADOS", context.getString(R.string.Hino223_Estrofe1), context.getString(R.string.Hino223_Refrão), context.getString(R.string.Hino223_Estrofes),"Cura Divina",context.getString(R.string.cifra_223)),
            DataHino("224", "AO PÉ DA CRUZ", context.getString(R.string.Hino224_Estrofe1), context.getString(R.string.Hino224_Refrão), context.getString(R.string.Hino224_Estrofes),"Ceia do Senhor",context.getString(R.string.cifra_224)),
            DataHino("225", "ALVO MAIS QUE A NEVE", context.getString(R.string.Hino225_Estrofe1), context.getString(R.string.Hino225_Refrão), context.getString(R.string.Hino225_Estrofes),"Ceia do Senhor",context.getString(R.string.cifra_225)),
            DataHino("226", "Ó JESUS, Ó VERA PÁSCOA", context.getString(R.string.Hino226_Estrofe1), context.getString(R.string.Hino226_Refrão), context.getString(R.string.Hino226_Estrofes),"Ceia do Senhor",context.getString(R.string.cifra_226)),
            DataHino("227", "OLHAI P'RA O CORDEIRO DE DEUS", context.getString(R.string.Hino227_Estrofe1), context.getString(R.string.Hino227_Refrão), context.getString(R.string.Hino227_Estrofes),"Ceia do Senhor",context.getString(R.string.cifra_227)),
            DataHino("228", "O PÃO DA VIDA", context.getString(R.string.Hino228_Estrofe1), context.getString(R.string.Hino228_Refrão), context.getString(R.string.Hino228_Estrofes),"Ceia do Senhor",context.getString(R.string.cifra_228)),
            DataHino("229", "VEM CEAR", context.getString(R.string.Hino229_Estrofe1), context.getString(R.string.Hino229_Refrão), context.getString(R.string.Hino229_Estrofes),"Ceia do Senhor",context.getString(R.string.cifra_229)),
            DataHino("230", "SAUDAÇÃO", context.getString(R.string.Hino230_Estrofe1), context.getString(R.string.Hino230_Refrão), context.getString(R.string.Hino230_Estrofes),"Saudações",context.getString(R.string.cifra_230)),
            DataHino("231", "SOIS BEM-VINDOS", context.getString(R.string.Hino231_Estrofe1), context.getString(R.string.Hino231_Refrão), context.getString(R.string.Hino231_Estrofes),"Saudações",context.getString(R.string.cifra_231)),
            DataHino("232", "A FACE ADORADA DE JESUS", context.getString(R.string.Hino232_Estrofe1), context.getString(R.string.Hino232_Refrão), context.getString(R.string.Hino232_Estrofes),"Vida futura",context.getString(R.string.cifra_232)),
            DataHino("233", "AVANTE EU VOU", context.getString(R.string.Hino233_Estrofe1), context.getString(R.string.Hino233_Refrão), context.getString(R.string.Hino233_Estrofes),"Vida futura",context.getString(R.string.cifra_233)),
            DataHino("234", "ARREBATADO", context.getString(R.string.Hino234_Estrofe1), context.getString(R.string.Hino234_Refrão), context.getString(R.string.Hino234_Estrofes),"Vida futura",context.getString(R.string.cifra_234)),
            DataHino("235", "ALÉM DO CÉU AZUL", context.getString(R.string.Hino235_Estrofe1), context.getString(R.string.Hino235_Refrão), context.getString(R.string.Hino235_Estrofes),"Vida futura",context.getString(R.string.cifra_235)),
            DataHino("236", "ACORDAI! ACORDAI!", context.getString(R.string.Hino236_Estrofe1), context.getString(R.string.Hino236_Refrão), context.getString(R.string.Hino236_Estrofes),"Vida futura",context.getString(R.string.cifra_236)),
            DataHino("237", "BREVE VEM O DIA", context.getString(R.string.Hino237_Estrofe1), context.getString(R.string.Hino237_Refrão), context.getString(R.string.Hino237_Estrofes),"Vida futura",context.getString(R.string.cifra_237)),
            DataHino("238", "CANAÃ", context.getString(R.string.Hino238_Estrofe1), context.getString(R.string.Hino238_Refrão), context.getString(R.string.Hino238_Estrofes),"Vida futura",context.getString(R.string.cifra_238)),
            DataHino("239", "CAMPEÕES DA LUZ", context.getString(R.string.Hino239_Estrofe1), context.getString(R.string.Hino239_Refrão), context.getString(R.string.Hino239_Estrofes),"Vida futura",context.getString(R.string.cifra_239)),
            DataHino("240", "DESPERTAR PARA O TRABALHO", context.getString(R.string.Hino240_Estrofe1), context.getString(R.string.Hino240_Refrão), context.getString(R.string.Hino240_Estrofes),"Vida futura",context.getString(R.string.cifra_240)),
            DataHino("241", "DESEJAMOS IR LÁ", context.getString(R.string.Hino241_Estrofe1), context.getString(R.string.Hino241_Refrão), context.getString(R.string.Hino241_Estrofes),"Vida futura",context.getString(R.string.cifra_241)),
            DataHino("242", "É MEU O CÉU", context.getString(R.string.Hino242_Estrofe1), context.getString(R.string.Hino242_Refrão), context.getString(R.string.Hino242_Estrofes),"Vida futura",context.getString(R.string.cifra_242)),
            DataHino("243", "ETERNIDADE", context.getString(R.string.Hino243_Estrofe1), context.getString(R.string.Hino243_Refrão), context.getString(R.string.Hino243_Estrofes),"Vida futura",context.getString(R.string.cifra_243)),
            DataHino("244", "FONTE DE AMOR", context.getString(R.string.Hino244_Estrofe1), context.getString(R.string.Hino244_Refrão), context.getString(R.string.Hino244_Estrofes),"Vida futura",context.getString(R.string.cifra_244)),
            DataHino("245", "MUITO ALÉM DO SOL", context.getString(R.string.Hino245_Estrofe1), context.getString(R.string.Hino245_Refrão), context.getString(R.string.Hino245_Estrofes),"Vida futura",context.getString(R.string.cifra_245)),
            DataHino("246", "MINHA COROA", context.getString(R.string.Hino246_Estrofe1), context.getString(R.string.Hino246_Refrão), context.getString(R.string.Hino246_Estrofes),"Vida futura",context.getString(R.string.cifra_246)),
            DataHino("247", "NAVEGANDO P'RA TERRA CELESTE", context.getString(R.string.Hino247_Estrofe1), context.getString(R.string.Hino247_Refrão), context.getString(R.string.Hino247_Estrofes),"Vida futura",context.getString(R.string.cifra_247)),
            DataHino("248", "NA JERUSALEM DE DEUS", context.getString(R.string.Hino248_Estrofe1), context.getString(R.string.Hino248_Refrão), context.getString(R.string.Hino248_Estrofes),"Diversos",context.getString(R.string.cifra_248)),
            DataHino("249", "O EXILADO", context.getString(R.string.Hino249_Estrofe1), context.getString(R.string.Hino249_Refrão), context.getString(R.string.Hino249_Estrofes),"Vida futura",context.getString(R.string.cifra_249)),
            DataHino("250", "O CAMINHO DA CRUZ", context.getString(R.string.Hino250_Estrofe1), context.getString(R.string.Hino250_Refrão), context.getString(R.string.Hino250_Estrofes),"Vida futura",context.getString(R.string.cifra_250)),
            DataHino("251", "AMOR FRATERNAL", context.getString(R.string.Hino251_Estrofe1), context.getString(R.string.Hino251_Refrão), context.getString(R.string.Hino251_Estrofes),"Culto-Abertura",context.getString(R.string.cifra_251)),
            DataHino("252", "QUANDO O POVO SALVO ENTRAR", context.getString(R.string.Hino252_Estrofe1), context.getString(R.string.Hino252_Refrão), context.getString(R.string.Hino252_Estrofes),"Vida futura",context.getString(R.string.cifra_252)),
            DataHino("253", "SOU UM SOLDADO", context.getString(R.string.Hino253_Estrofe1), context.getString(R.string.Hino253_Refrão), context.getString(R.string.Hino253_Estrofes),"Vida futura",context.getString(R.string.cifra_253)),
            DataHino("254", "SE EU TIVESSE, NA ALVORADA", context.getString(R.string.Hino254_Estrofe1), context.getString(R.string.Hino254_Refrão), context.getString(R.string.Hino254_Estrofes),"Vida futura",context.getString(R.string.cifra_254)),
            DataHino("255", "SOU FORASTEIRO AQUI", context.getString(R.string.Hino255_Estrofe1), context.getString(R.string.Hino255_Refrão), context.getString(R.string.Hino255_Estrofes),"Vida futura",context.getString(R.string.cifra_255)),
            DataHino("256", "TENHO SAUDADES DE JESUS", context.getString(R.string.Hino256_Estrofe1), context.getString(R.string.Hino256_Refrão), context.getString(R.string.Hino256_Estrofes),"Vida futura",context.getString(R.string.cifra_256)),
            DataHino("257", "ATRIBULADO CORAÇÃO", context.getString(R.string.Hino257_Estrofe1), context.getString(R.string.Hino257_Refrão), context.getString(R.string.Hino257_Estrofes),"Apelo",context.getString(R.string.cifra_257)),
            DataHino("258", "AO FINDAR O LABOR DESTA VIDA", context.getString(R.string.Hino258_Estrofe1), context.getString(R.string.Hino258_Refrão), context.getString(R.string.Hino258_Estrofes),"Apelo",context.getString(R.string.cifra_258)),
            DataHino("259", "FIDELIDADE", context.getString(R.string.Hino259_Estrofe1), context.getString(R.string.Hino259_Refrão), context.getString(R.string.Hino259_Estrofes),"Apelo",context.getString(R.string.cifra_259)),
            DataHino("260", "ABANDONA ESTE MUNDO DE HORROR", context.getString(R.string.Hino260_Estrofe1), context.getString(R.string.Hino260_Refrão), context.getString(R.string.Hino260_Estrofes),"Apelo",context.getString(R.string.cifra_260)),
            DataHino("261", "AO LAR PATERNAL", context.getString(R.string.Hino261_Estrofe1), context.getString(R.string.Hino261_Refrão), context.getString(R.string.Hino261_Estrofes),"Apelo",context.getString(R.string.cifra_261)),
            DataHino("262", "CANSADO E OPRIMIDO", context.getString(R.string.Hino262_Estrofe1), context.getString(R.string.Hino262_Refrão), context.getString(R.string.Hino262_Estrofes),"Apelo",context.getString(R.string.cifra_262)),
            DataHino("263", "CRISTO VAI PASSAR", context.getString(R.string.Hino263_Estrofe1), context.getString(R.string.Hino263_Refrão), context.getString(R.string.Hino263_Estrofes),"Apelo",context.getString(R.string.cifra_263)),
            DataHino("264", "CHORA AGORA", context.getString(R.string.Hino264_Estrofe1), context.getString(R.string.Hino264_Refrão), context.getString(R.string.Hino264_Estrofes),"Apelo",context.getString(R.string.cifra_264)),
            DataHino("265", "CRISTO TE CHAMA", context.getString(R.string.Hino265_Estrofe1), context.getString(R.string.Hino265_Refrão), context.getString(R.string.Hino265_Estrofes),"Apelo",context.getString(R.string.cifra_265)),
            DataHino("266", "CRISTO SALVA", context.getString(R.string.Hino266_Estrofe1), context.getString(R.string.Hino266_Refrão), context.getString(R.string.Hino266_Estrofes),"Apelo",context.getString(R.string.cifra_266)),
            DataHino("267", "DEIXA ENTRAR O REI DA GLÓRIA", context.getString(R.string.Hino267_Estrofe1), context.getString(R.string.Hino267_Refrão), context.getString(R.string.Hino267_Estrofes),"Apelo",context.getString(R.string.cifra_267)),
            DataHino("268", "A COLHEITA FINDOU", context.getString(R.string.Hino268_Estrofe1), context.getString(R.string.Hino268_Refrão), context.getString(R.string.Hino268_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_268)),
            DataHino("269", "BENDITOS LAÇOS", context.getString(R.string.Hino269_Estrofe1), context.getString(R.string.Hino269_Refrão), context.getString(R.string.Hino269_Estrofes),"Culto-Encerramento",context.getString(R.string.cifra_269)),
            DataHino("270", "MANSO E SUAVE", context.getString(R.string.Hino270_Estrofe1), context.getString(R.string.Hino270_Refrão), context.getString(R.string.Hino270_Estrofes),"Apelo",context.getString(R.string.cifra_270)),
            DataHino("271", "NÃO VOS DEMOREIS", context.getString(R.string.Hino271_Estrofe1), context.getString(R.string.Hino271_Refrão), context.getString(R.string.Hino271_Estrofes),"Apelo",context.getString(R.string.cifra_271)),
            DataHino("272", "QUERES O TEU VIL PECADO VENCER", context.getString(R.string.Hino272_Estrofe1), context.getString(R.string.Hino272_Refrão), context.getString(R.string.Hino272_Estrofes),"Apelo",context.getString(R.string.cifra_272)),
            DataHino("273", "RÉGIO HÓSPEDE", context.getString(R.string.Hino273_Estrofe1), context.getString(R.string.Hino273_Refrão), context.getString(R.string.Hino273_Estrofes),"Diversos",context.getString(R.string.cifra_273)),
            DataHino("274", "SEGUE-ME", context.getString(R.string.Hino274_Estrofe1), context.getString(R.string.Hino274_Refrão), context.getString(R.string.Hino274_Estrofes),"Apelo",context.getString(R.string.cifra_274)),
            DataHino("275", "TAL QUAL ESTOU", context.getString(R.string.Hino275_Estrofe1), context.getString(R.string.Hino275_Refrão), context.getString(R.string.Hino275_Estrofes),"Apelo",context.getString(R.string.cifra_275)),
            DataHino("276", "VINDE, PECADORES", context.getString(R.string.Hino276_Estrofe1), context.getString(R.string.Hino276_Refrão), context.getString(R.string.Hino276_Estrofes),"Apelo",context.getString(R.string.cifra_276)),
            DataHino("277", "VEM Ó PRÓDIGO", context.getString(R.string.Hino277_Estrofe1), context.getString(R.string.Hino277_Refrão), context.getString(R.string.Hino277_Estrofes),"Apelo",context.getString(R.string.cifra_277)),
            DataHino("278", "VEM A CRISTO, MESMO AGORA", context.getString(R.string.Hino278_Estrofe1), context.getString(R.string.Hino278_Refrão), context.getString(R.string.Hino278_Estrofes),"Apelo",context.getString(R.string.cifra_28)),
            DataHino("279", "VEM AO PASSO DAR", context.getString(R.string.Hino279_Estrofe1), context.getString(R.string.Hino279_Refrão), context.getString(R.string.Hino279_Estrofes),"Apelo",context.getString(R.string.cifra_279)),
            DataHino("280", "VEM A DEUS", context.getString(R.string.Hino280_Estrofe1), context.getString(R.string.Hino280_Refrão), context.getString(R.string.Hino280_Estrofes),"Apelo",context.getString(R.string.cifra_280)),
            DataHino("281", "VEM, FILHO PERDIDO", context.getString(R.string.Hino281_Estrofe1), context.getString(R.string.Hino281_Refrão), context.getString(R.string.Hino281_Estrofes),"Apelo",context.getString(R.string.cifra_281)),
            DataHino("282", "VEM JÁ, O PECADOR", context.getString(R.string.Hino282_Estrofe1), context.getString(R.string.Hino282_Refrão), context.getString(R.string.Hino282_Estrofes),"Apelo",context.getString(R.string.cifra_282)),
            DataHino("283", "ALELUIA", context.getString(R.string.Hino283_Estrofe1), context.getString(R.string.Hino283_Refrão), context.getString(R.string.Hino283_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_283)),
            DataHino("284", "ALMA CANSADA", context.getString(R.string.Hino284_Estrofe1), context.getString(R.string.Hino284_Refrão), context.getString(R.string.Hino284_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_284)),
            DataHino("285", "BRILHA NO VIVER", context.getString(R.string.Hino285_Estrofe1), context.getString(R.string.Hino285_Refrão), context.getString(R.string.Hino285_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_285)),
            DataHino("286", "DEUS AMOU ESTE MUNDO", context.getString(R.string.Hino286_Estrofe1), context.getString(R.string.Hino286_Refrão), context.getString(R.string.Hino286_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_286)),
            DataHino("287", "DAI-NOS LUZ", context.getString(R.string.Hino287_Estrofe1), context.getString(R.string.Hino287_Refrão), context.getString(R.string.Hino287_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_287)),
            DataHino("288", "DEIXA PENETRAR A LUZ", context.getString(R.string.Hino288_Estrofe1), context.getString(R.string.Hino288_Refrão), context.getString(R.string.Hino288_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_288)),
            DataHino("289", "É FRANCA A PORTA DIVINAL", context.getString(R.string.Hino289_Estrofe1), context.getString(R.string.Hino289_Refrão), context.getString(R.string.Hino289_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_289)),
            DataHino("290", "EIS OS MILHÕES", context.getString(R.string.Hino290_Estrofe1), context.getString(R.string.Hino290_Refrão), context.getString(R.string.Hino290_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_290)),
            DataHino("291", "LEVA TU CONTIGO O NOME", context.getString(R.string.Hino291_Estrofe1), context.getString(R.string.Hino291_Refrão), context.getString(R.string.Hino291_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_291)),
            DataHino("292", "O SOM DO EVANGELHO", context.getString(R.string.Hino292_Estrofe1), context.getString(R.string.Hino292_Refrão), context.getString(R.string.Hino292_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_292)),
            DataHino("293", "O EVANGELHO DA SALVAÇÃO", context.getString(R.string.Hino293_Estrofe1), context.getString(R.string.Hino293_Refrão), context.getString(R.string.Hino293_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_293)),
            DataHino("294", "O NOVO NASCIMENTO", context.getString(R.string.Hino294_Estrofe1), context.getString(R.string.Hino294_Refrão), context.getString(R.string.Hino294_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_294)),
            DataHino("295", "PESCADOR", context.getString(R.string.Hino295_Estrofe1), context.getString(R.string.Hino295_Refrão), context.getString(R.string.Hino295_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_295)),
            DataHino("296", "PRECISAMOS DE JESUS", context.getString(R.string.Hino296_Estrofe1), context.getString(R.string.Hino296_Refrão), context.getString(R.string.Hino296_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_296)),
            DataHino("297", "SE NO MUNDO TE SENTES CANSADO", context.getString(R.string.Hino297_Estrofe1), context.getString(R.string.Hino297_Refrão), context.getString(R.string.Hino297_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_297)),
            DataHino("298", "TUA ALMA ESTÁ FERIDA", context.getString(R.string.Hino298_Estrofe1), context.getString(R.string.Hino298_Refrão), context.getString(R.string.Hino298_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_298)),
            DataHino("299", "TRABALHADORES DO EVANGELHO", context.getString(R.string.Hino299_Estrofe1), context.getString(R.string.Hino299_Refrão), context.getString(R.string.Hino299_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_299)),
            DataHino("300", "VEM, VEM A MIM", context.getString(R.string.Hino300_Estrofe1), context.getString(R.string.Hino300_Refrão), context.getString(R.string.Hino300_Estrofes),"Apelo",context.getString(R.string.cifra_300)),
            DataHino("301", "O SENHOR SALVA A TODO PECADOR", context.getString(R.string.Hino301_Estrofe1), context.getString(R.string.Hino301_Refrão), context.getString(R.string.Hino301_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_301)),
            DataHino("302", "AS SANTAS ESCRITURAS", context.getString(R.string.Hino302_Estrofe1), context.getString(R.string.Hino302_Refrão), context.getString(R.string.Hino302_Estrofes),"Bíblia",context.getString(R.string.cifra_302)),
            DataHino("303", "A PALAVRA DE DEUS É UM TESOURO", context.getString(R.string.Hino303_Estrofe1), context.getString(R.string.Hino303_Refrão), context.getString(R.string.Hino303_Estrofes),"Bíblia",context.getString(R.string.cifra_303)),
            DataHino("304", "A SANTA BÍBLIA", context.getString(R.string.Hino304_Estrofe1), context.getString(R.string.Hino304_Refrão), context.getString(R.string.Hino304_Estrofes),"Bíblia",context.getString(R.string.cifra_304)),
            DataHino("305", "O PÃO DA VIDA", context.getString(R.string.Hino305_Estrofe1), context.getString(R.string.Hino305_Refrão), context.getString(R.string.Hino305_Estrofes),"Bíblia",context.getString(R.string.cifra_305)),
            DataHino("306", "A ALMA ABATIDA", context.getString(R.string.Hino306_Estrofe1), context.getString(R.string.Hino306_Refrão), context.getString(R.string.Hino306_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_306)),
            DataHino("307", "ALGEMADO POR UM PESO", context.getString(R.string.Hino307_Estrofe1), context.getString(R.string.Hino307_Refrão), context.getString(R.string.Hino307_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_307)),
            DataHino("308", "A VIDA NO MUNDO", context.getString(R.string.Hino308_Estrofe1), context.getString(R.string.Hino308_Refrão), context.getString(R.string.Hino308_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_308)),
            DataHino("309", "BRILHO CELESTE", context.getString(R.string.Hino309_Estrofe1), context.getString(R.string.Hino309_Refrão), context.getString(R.string.Hino309_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_309)),
            DataHino("310", "A SEMENTE NO FRESCOR", context.getString(R.string.Hino310_Estrofe1), context.getString(R.string.Hino310_Refrão), context.getString(R.string.Hino310_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_310)),
            DataHino("311", "CRISTO VALERÁ", context.getString(R.string.Hino311_Estrofe1), context.getString(R.string.Hino311_Refrão), context.getString(R.string.Hino311_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_311)),
            DataHino("312", "DESCANSA, Ó ALMA", context.getString(R.string.Hino312_Estrofe1), context.getString(R.string.Hino312_Refrão), context.getString(R.string.Hino312_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_312)),
            DataHino("313", "FICA CONOSCO SENHOR", context.getString(R.string.Hino313_Estrofe1), context.getString(R.string.Hino313_Refrão), context.getString(R.string.Hino313_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_313)),
            DataHino("314", "GUIA-ME SEMPRE, MEU SENHOR", context.getString(R.string.Hino314_Estrofe1), context.getString(R.string.Hino314_Refrão), context.getString(R.string.Hino314_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_314)),
            DataHino("315", "ISRAEL SAIU DO EGITO", context.getString(R.string.Hino315_Estrofe1), context.getString(R.string.Hino315_Refrão), context.getString(R.string.Hino315_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_315)),
            DataHino("316", "NÃO SE PODE MATAR UM CRENTE", context.getString(R.string.Hino316_Estrofe1), context.getString(R.string.Hino316_Refrão), context.getString(R.string.Hino316_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_316)),
            DataHino("317", "NÃO CONSINTAS", context.getString(R.string.Hino317_Estrofe1), context.getString(R.string.Hino317_Refrão), context.getString(R.string.Hino317_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_317)),
            DataHino("318", "SOSSEGAI", context.getString(R.string.Hino318_Estrofe1), context.getString(R.string.Hino318_Refrão), context.getString(R.string.Hino318_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_318)),
            DataHino("319", "SUBO O MORRO", context.getString(R.string.Hino319_Estrofe1), context.getString(R.string.Hino319_Refrão), context.getString(R.string.Hino319_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_319)),
            DataHino("320", "SOBRE AS ONDAS DO MAR", context.getString(R.string.Hino320_Estrofe1), context.getString(R.string.Hino320_Refrão), context.getString(R.string.Hino320_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_320)),
            DataHino("321", "UM POBRE CEGO", context.getString(R.string.Hino321_Estrofe1), context.getString(R.string.Hino321_Refrão), context.getString(R.string.Hino321_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_321)),
            DataHino("322", "VOU ANDANDO", context.getString(R.string.Hino322_Estrofe1), context.getString(R.string.Hino322_Refrão), context.getString(R.string.Hino322_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_322)),
            DataHino("323", "GRAÇAS DOU POR ESTA VIDA", context.getString(R.string.Hino323_Estrofe1), context.getString(R.string.Hino323_Refrão), context.getString(R.string.Hino323_Estrofes),"Aniversário",context.getString(R.string.cifra_323)),
            DataHino("324", "UM ANO MAIS DE VIDA", context.getString(R.string.Hino324_Estrofe1), context.getString(R.string.Hino324_Refrão), context.getString(R.string.Hino324_Estrofes),"Ano Novo",context.getString(R.string.cifra_324)),
            DataHino("325", "MÃE QUERIDA", context.getString(R.string.Hino325_Estrofe1), context.getString(R.string.Hino325_Refrão), context.getString(R.string.Hino325_Estrofes),"Dia das Mães",context.getString(R.string.cifra_325)),
            DataHino("326", "AVANTE, MOCIDADE", context.getString(R.string.Hino326_Estrofe1), context.getString(R.string.Hino326_Refrão), context.getString(R.string.Hino326_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_326)),
            DataHino("327", "AVANTE! AVANTE! Ó CRENTES", context.getString(R.string.Hino327_Estrofe1), context.getString(R.string.Hino327_Refrão), context.getString(R.string.Hino327_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_327)),
            DataHino("328", "AS ALMAS CUSTAM LÁGRIMAS", context.getString(R.string.Hino328_Estrofe1), context.getString(R.string.Hino328_Refrão), context.getString(R.string.Hino328_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_328)),
            DataHino("329", "ALERTA, JOVENS", context.getString(R.string.Hino329_Estrofe1), context.getString(R.string.Hino329_Refrão), context.getString(R.string.Hino329_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_329)),
            DataHino("330", "CAMPEÕES DA PELEJA SAGRADA", context.getString(R.string.Hino330_Estrofe1), context.getString(R.string.Hino330_Refrão), context.getString(R.string.Hino330_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_330)),
            DataHino("331", "MEU BRASIL", context.getString(R.string.Hino331_Estrofe1), context.getString(R.string.Hino331_Refrão), context.getString(R.string.Hino331_Estrofes),"Diversos",context.getString(R.string.cifra_331)),
            DataHino("332", "CEIFANDO", context.getString(R.string.Hino332_Estrofe1), context.getString(R.string.Hino332_Refrão), context.getString(R.string.Hino332_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_332)),
            DataHino("333", "MEU SALVADOR", context.getString(R.string.Hino333_Estrofe1), context.getString(R.string.Hino333_Refrão), context.getString(R.string.Hino333_Estrofes),"A mensagem do evangelho",context.getString(R.string.cifra_333)),
            DataHino("334", "DESPERTA MOCIDADE", context.getString(R.string.Hino334_Estrofe1), context.getString(R.string.Hino334_Refrão), context.getString(R.string.Hino334_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_334)),
            DataHino("335", "É TEMPO, É TEMPO", context.getString(R.string.Hino335_Estrofe1), context.getString(R.string.Hino335_Refrão), context.getString(R.string.Hino335_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_335)),
            DataHino("336", "É O TEMPO DE SEGAR", context.getString(R.string.Hino336_Estrofe1), context.getString(R.string.Hino336_Refrão), context.getString(R.string.Hino336_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_336)),
            DataHino("337", "FELICIDADE NO SERVIÇO", context.getString(R.string.Hino337_Estrofe1), context.getString(R.string.Hino337_Refrão), context.getString(R.string.Hino337_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_337)),
            DataHino("338", "IRMÃOS AMADOS", context.getString(R.string.Hino338_Estrofe1), context.getString(R.string.Hino338_Refrão), context.getString(R.string.Hino338_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_338)),
            DataHino("339", "AVIVA-NOS SENHOR", context.getString(R.string.Hino339_Estrofe1), context.getString(R.string.Hino339_Refrão), context.getString(R.string.Hino339_Estrofes),"Diversos",context.getString(R.string.cifra_339)),
            DataHino("340", "JUVENTUDE", context.getString(R.string.Hino340_Estrofe1), context.getString(R.string.Hino340_Refrão), context.getString(R.string.Hino340_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_340)),
            DataHino("341", "JOVENS LUTADORES", context.getString(R.string.Hino341_Estrofe1), context.getString(R.string.Hino341_Refrão), context.getString(R.string.Hino341_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_341)),
            DataHino("342", "NEM SEMPRE SERÁ", context.getString(R.string.Hino342_Estrofe1), context.getString(R.string.Hino342_Refrão), context.getString(R.string.Hino342_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_342)),
            DataHino("343", "OBREIRO SANTO", context.getString(R.string.Hino343_Estrofe1), context.getString(R.string.Hino343_Refrão), context.getString(R.string.Hino343_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_343)),
            DataHino("344", "O ESTANDARTE", context.getString(R.string.Hino344_Estrofe1), context.getString(R.string.Hino344_Refrão), context.getString(R.string.Hino344_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_344)),
            DataHino("345", "OH! ONDE OS OBREIROS", context.getString(R.string.Hino345_Estrofe1), context.getString(R.string.Hino345_Refrão), context.getString(R.string.Hino345_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_345)),
            DataHino("346", "OS GUERREIROS", context.getString(R.string.Hino346_Estrofe1), context.getString(R.string.Hino346_Refrão), context.getString(R.string.Hino346_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_346)),
            DataHino("347", "PELEJAR POR JESUS", context.getString(R.string.Hino347_Estrofe1), context.getString(R.string.Hino347_Refrão), context.getString(R.string.Hino347_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_347)),
            DataHino("348", "SÊ VALENTE", context.getString(R.string.Hino348_Estrofe1), context.getString(R.string.Hino348_Refrão), context.getString(R.string.Hino348_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_348)),
            DataHino("349", "TRABALHAI ORAI", context.getString(R.string.Hino349_Estrofe1), context.getString(R.string.Hino349_Refrão), context.getString(R.string.Hino349_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_349)),
            DataHino("350", "UM PENDÃO REAL", context.getString(R.string.Hino350_Estrofe1), context.getString(R.string.Hino350_Refrão), context.getString(R.string.Hino350_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_350)),
            DataHino("351", "VAMOS NÓS TRABALHAR", context.getString(R.string.Hino351_Estrofe1), context.getString(R.string.Hino351_Refrão), context.getString(R.string.Hino351_Estrofes),"Deus Pai",context.getString(R.string.cifra_351)),
            DataHino("352", "VAMOS A ESCOLA", context.getString(R.string.Hino352_Estrofe1), context.getString(R.string.Hino352_Refrão), context.getString(R.string.Hino352_Estrofes),"Escola Dominical",context.getString(R.string.cifra_352)),
            DataHino("353", "MAIS UM TEMPLO", context.getString(R.string.Hino353_Estrofe1), context.getString(R.string.Hino353_Refrão), context.getString(R.string.Hino353_Estrofes),"Inauguração de Templo",context.getString(R.string.cifra_353)),
            DataHino("354", "AS FIRMES PROMESSAS", context.getString(R.string.Hino354_Estrofe1), context.getString(R.string.Hino354_Refrão), context.getString(R.string.Hino354_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_354)),
            DataHino("355", "A FÉ CONTEMPLADA", context.getString(R.string.Hino355_Estrofe1), context.getString(R.string.Hino355_Refrão), context.getString(R.string.Hino355_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_355)),
            DataHino("356", "BEM-AVENTURADO", context.getString(R.string.Hino356_Estrofe1), context.getString(R.string.Hino356_Refrão), context.getString(R.string.Hino356_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_356)),
            DataHino("357", "CONFIA EM DEUS", context.getString(R.string.Hino357_Estrofe1), context.getString(R.string.Hino357_Refrão), context.getString(R.string.Hino357_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_357)),
            DataHino("358", "CANTA, Ó CRENTE", context.getString(R.string.Hino358_Estrofe1), context.getString(R.string.Hino358_Refrão), context.getString(R.string.Hino358_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_358)),
            DataHino("359", "EU CREIO SIM", context.getString(R.string.Hino359_Estrofe1), context.getString(R.string.Hino359_Refrão), context.getString(R.string.Hino359_Estrofes),"Diversos",context.getString(R.string.cifra_359)),
            DataHino("360", "ESTOU SEGUINDO A JESUS CRISTO", context.getString(R.string.Hino360_Estrofe1), context.getString(R.string.Hino360_Refrão), context.getString(R.string.Hino360_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_360)),
            DataHino("361", "GUARDA O CONTACTO", context.getString(R.string.Hino361_Estrofe1), context.getString(R.string.Hino361_Refrão), context.getString(R.string.Hino361_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_361)),
            DataHino("362", "DESEJO INFANTIL", context.getString(R.string.Hino362_Estrofe1), context.getString(R.string.Hino362_Refrão), context.getString(R.string.Hino362_Estrofes),"Crianças",context.getString(R.string.cifra_362)),
            DataHino("363", "HINO DE AMOR", context.getString(R.string.Hino363_Estrofe1), context.getString(R.string.Hino363_Refrão), context.getString(R.string.Hino363_Estrofes),"Crianças",context.getString(R.string.cifra_363)),
            DataHino("364", "LOUVAI-O, LOUVAI-O", context.getString(R.string.Hino364_Estrofe1), context.getString(R.string.Hino364_Refrão), context.getString(R.string.Hino364_Estrofes),"Crianças",context.getString(R.string.cifra_364)),
            DataHino("365", "VAI BUSCAR", context.getString(R.string.Hino365_Estrofe1), context.getString(R.string.Hino365_Refrão), context.getString(R.string.Hino365_Estrofes),"Crianças",context.getString(R.string.cifra_365)),
            DataHino("366", "VINDE MENINOS", context.getString(R.string.Hino366_Estrofe1), context.getString(R.string.Hino366_Refrão), context.getString(R.string.Hino366_Estrofes),"Crianças",context.getString(R.string.cifra_366)),
            DataHino("367", "A PAZ DO CÉU", context.getString(R.string.Hino367_Estrofe1), context.getString(R.string.Hino367_Refrão), context.getString(R.string.Hino367_Estrofes),"Testemunho",context.getString(R.string.cifra_367)),
            DataHino("368", "COM CRISTO É CÉU", context.getString(R.string.Hino368_Estrofe1), context.getString(R.string.Hino368_Refrão), context.getString(R.string.Hino368_Estrofes),"Testemunho",context.getString(R.string.cifra_368)),
            DataHino("369", "CANTA MEU POVO", context.getString(R.string.Hino369_Estrofe1), context.getString(R.string.Hino369_Refrão), context.getString(R.string.Hino369_Estrofes),"Testemunho",context.getString(R.string.cifra_369)),
            DataHino("370", "FILHO PRÓDIGO", context.getString(R.string.Hino370_Estrofe1), context.getString(R.string.Hino370_Refrão), context.getString(R.string.Hino370_Estrofes),"Testemunho",context.getString(R.string.cifra_370)),
            DataHino("371", "JESUS É MELHOR", context.getString(R.string.Hino371_Estrofe1), context.getString(R.string.Hino371_Refrão), context.getString(R.string.Hino371_Estrofes),"Testemunho",context.getString(R.string.cifra_371)),
            DataHino("372", "NO CÉU EU VEJO, ESPLENDENTE", context.getString(R.string.Hino372_Estrofe1), context.getString(R.string.Hino372_Refrão), context.getString(R.string.Hino372_Estrofes),"Testemunho",context.getString(R.string.cifra_372)),
            DataHino("373", "NA BÍBLIA ESTÁ ESCRITO", context.getString(R.string.Hino373_Estrofe1), context.getString(R.string.Hino373_Refrão), context.getString(R.string.Hino373_Estrofes),"Testemunho",context.getString(R.string.cifra_373)),
            DataHino("374", "NÃO SEI PORQUE", context.getString(R.string.Hino374_Estrofe1), context.getString(R.string.Hino374_Refrão), context.getString(R.string.Hino374_Estrofes),"Testemunho",context.getString(R.string.cifra_374)),
            DataHino("375", "QUE MUDANÇA", context.getString(R.string.Hino375_Estrofe1), context.getString(R.string.Hino375_Refrão), context.getString(R.string.Hino375_Estrofes),"Testemunho",context.getString(R.string.cifra_375)),
            DataHino("376", "ROSA VERMELHA", context.getString(R.string.Hino376_Estrofe1), context.getString(R.string.Hino376_Refrão), context.getString(R.string.Hino376_Estrofes),"Testemunho",context.getString(R.string.cifra_376)),
            DataHino("377", "TENHO LUZ NO CORAÇÃO", context.getString(R.string.Hino377_Estrofe1), context.getString(R.string.Hino377_Refrão), context.getString(R.string.Hino377_Estrofes),"Testemunho",context.getString(R.string.cifra_377)),
            DataHino("378", "VIVI TÃO LONGE DO SENHOR", context.getString(R.string.Hino378_Estrofe1), context.getString(R.string.Hino378_Refrão), context.getString(R.string.Hino378_Estrofes),"Testemunho",context.getString(R.string.cifra_378)),
            DataHino("379", "VOU CONTAR-VOS", context.getString(R.string.Hino379_Estrofe1), context.getString(R.string.Hino379_Refrão), context.getString(R.string.Hino379_Estrofes),"Deus Filho-Amigo",context.getString(R.string.cifra_379)),
            DataHino("380", "AS TREVAS JÁ PASSARAM", context.getString(R.string.Hino380_Estrofe1), context.getString(R.string.Hino380_Refrão), context.getString(R.string.Hino380_Estrofes),"Testemunho",context.getString(R.string.cifra_380)),
            DataHino("381", "AMOR DE VENCE", context.getString(R.string.Hino381_Estrofe1), context.getString(R.string.Hino381_Refrão), context.getString(R.string.Hino381_Estrofes),"Diversos",context.getString(R.string.cifra_381)),
            DataHino("382", "A FONTE TRANSBORDANTE", context.getString(R.string.Hino382_Estrofe1), context.getString(R.string.Hino382_Refrão), context.getString(R.string.Hino382_Estrofes),"Diversos",context.getString(R.string.cifra_382)),
            DataHino("383", "BANQUETE DE BELSAZAR", context.getString(R.string.Hino383_Estrofe1), context.getString(R.string.Hino383_Refrão), context.getString(R.string.Hino383_Estrofes),"Diversos",context.getString(R.string.cifra_383)),
            DataHino("384", "CÔRO SANTO", context.getString(R.string.Hino384_Estrofe1), context.getString(R.string.Hino384_Refrão), context.getString(R.string.Hino384_Estrofes),"Diversos",context.getString(R.string.cifra_384)),
            DataHino("385", "CARREIRA CRISTÃ", context.getString(R.string.Hino385_Estrofe1), context.getString(R.string.Hino385_Refrão), context.getString(R.string.Hino385_Estrofes),"Diversos",context.getString(R.string.cifra_385)),
            DataHino("386", "CANTAI", context.getString(R.string.Hino386_Estrofe1), context.getString(R.string.Hino386_Refrão), context.getString(R.string.Hino386_Estrofes),"Diversos",context.getString(R.string.cifra_386)),
            DataHino("387", "FINDA-SE ESSE DIA", context.getString(R.string.Hino387_Estrofe1), context.getString(R.string.Hino387_Refrão), context.getString(R.string.Hino387_Estrofes),"Diversos",context.getString(R.string.cifra_387)),
            DataHino("388", "HÁ UM CANTO NOVO", context.getString(R.string.Hino388_Estrofe1), context.getString(R.string.Hino388_Refrão), context.getString(R.string.Hino388_Estrofes),"Diversos",context.getString(R.string.cifra_388)),
            DataHino("389", "HÁ MOMENTOS", context.getString(R.string.Hino389_Estrofe1), context.getString(R.string.Hino389_Refrão), context.getString(R.string.Hino389_Estrofes),"Diversos",context.getString(R.string.cifra_389)),
            DataHino("390", "HINO NACIONAL BRASILEIRO", context.getString(R.string.Hino390_Estrofe1), context.getString(R.string.Hino390_Refrão), context.getString(R.string.Hino390_Estrofes),"Diversos",context.getString(R.string.cifra_390)),
            DataHino("391", "NIVEA LUZ", context.getString(R.string.Hino391_Estrofe1), context.getString(R.string.Hino391_Refrão), context.getString(R.string.Hino391_Estrofes),"Diversos",context.getString(R.string.cifra_391)),
            DataHino("392", "NÃO MURMURES, CANTA", context.getString(R.string.Hino392_Estrofe1), context.getString(R.string.Hino392_Refrão), context.getString(R.string.Hino392_Estrofes),"Diversos",context.getString(R.string.cifra_392)),
            DataHino("393", "OBRA SANTA DO ESPÍRITO", context.getString(R.string.Hino393_Estrofe1), context.getString(R.string.Hino393_Refrão), context.getString(R.string.Hino393_Estrofes),"Diversos",context.getString(R.string.cifra_393)),
            DataHino("394", "REVELA A NÓS, SENHOR", context.getString(R.string.Hino394_Estrofe1), context.getString(R.string.Hino394_Refrão), context.getString(R.string.Hino394_Estrofes),"Diversos",context.getString(R.string.cifra_394)),
            DataHino("395", "SE DA VIDA AS VAGAS", context.getString(R.string.Hino395_Estrofe1), context.getString(R.string.Hino395_Refrão), context.getString(R.string.Hino395_Estrofes),"Diversos",context.getString(R.string.cifra_395)),
            DataHino("396", "UMA CENTELHA SÓ", context.getString(R.string.Hino396_Estrofe1), context.getString(R.string.Hino396_Refrão), context.getString(R.string.Hino396_Estrofes),"Diversos",context.getString(R.string.cifra_396)),
            DataHino("397", "UM POVO FORTE", context.getString(R.string.Hino397_Estrofe1), context.getString(R.string.Hino397_Refrão), context.getString(R.string.Hino397_Estrofes),"Diversos",context.getString(R.string.cifra_397)),
            DataHino("398", "VAMOS Ó IGREJA", context.getString(R.string.Hino398_Estrofe1), context.getString(R.string.Hino398_Refrão), context.getString(R.string.Hino398_Estrofes),"Diversos",context.getString(R.string.cifra_398)),
            DataHino("399", "VASOS TRANSBORDANTES", context.getString(R.string.Hino399_Estrofe1), context.getString(R.string.Hino399_Refrão), context.getString(R.string.Hino399_Estrofes),"Diversos",context.getString(R.string.cifra_399)),
            DataHino("400", "CONTA-ME", context.getString(R.string.Hino400_Estrofe1), context.getString(R.string.Hino400_Refrão), context.getString(R.string.Hino400_Estrofes),"Diversos",context.getString(R.string.cifra_400)),
            DataHino("401", "HÁ SEMPRE ALGUÉM", context.getString(R.string.Hino401_Estrofe1), context.getString(R.string.Hino401_Refrão), context.getString(R.string.Hino401_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_401)),
            DataHino("402", "A TUA PALAVRA É SEMENTE", context.getString(R.string.Hino402_Estrofe1), context.getString(R.string.Hino402_Refrão), context.getString(R.string.Hino402_Estrofes),"Bíblia",context.getString(R.string.cifra_402)),
            DataHino("403", "VIGIAR E ORAR", context.getString(R.string.Hino403_Estrofe1), context.getString(R.string.Hino403_Refrão), context.getString(R.string.Hino403_Estrofes),"Oração",context.getString(R.string.cifra_403)),
            DataHino("404", "CHUVAS DE BÊNÇÃOS", context.getString(R.string.Hino404_Estrofe1), context.getString(R.string.Hino404_Refrão), context.getString(R.string.Hino404_Estrofes),"Diversos",context.getString(R.string.cifra_404)),
            DataHino("405", "PARA SALVAR-TE", context.getString(R.string.Hino405_Estrofe1), context.getString(R.string.Hino405_Refrão), context.getString(R.string.Hino405_Estrofes),"Deus Filho-Seu sofrimento",context.getString(R.string.cifra_405)),
            DataHino("406", "SALMO 137", context.getString(R.string.Hino406_Estrofe1), context.getString(R.string.Hino406_Refrão), context.getString(R.string.Hino406_Estrofes),"Diversos",context.getString(R.string.cifra_406)),
            DataHino("407", "OLHA PRA CIMA", context.getString(R.string.Hino407_Estrofe1), context.getString(R.string.Hino407_Refrão), context.getString(R.string.Hino407_Estrofes),"Diversos",context.getString(R.string.cifra_407)),
            DataHino("408", "A BÍBLIA SAGRADA", context.getString(R.string.Hino408_Estrofe1), context.getString(R.string.Hino408_Refrão), context.getString(R.string.Hino408_Estrofes),"Bíblia",context.getString(R.string.cifra_408)),
            DataHino("409", "A VINDA DO SENHOR", context.getString(R.string.Hino409_Estrofe1), context.getString(R.string.Hino409_Refrão), context.getString(R.string.Hino409_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_409)),
            DataHino("410", "PROMESSAS DE JESUS", context.getString(R.string.Hino410_Estrofe1), context.getString(R.string.Hino410_Refrão), context.getString(R.string.Hino410_Estrofes),"Diversos",context.getString(R.string.cifra_410)),
            DataHino("411", "CIDADE DE REFÚGIO", context.getString(R.string.Hino411_Estrofe1), context.getString(R.string.Hino411_Refrão), context.getString(R.string.Hino411_Estrofes),"Diversos",context.getString(R.string.cifra_411)),
            DataHino("412", "A MINHA ALMA ESTAVA LONGE", context.getString(R.string.Hino412_Estrofe1), context.getString(R.string.Hino412_Refrão), context.getString(R.string.Hino412_Estrofes),"Diversos",context.getString(R.string.cifra_412)),
            DataHino("413", "VENCENDO VEM JESUS", context.getString(R.string.Hino413_Estrofe1), context.getString(R.string.Hino413_Refrão), context.getString(R.string.Hino413_Estrofes),"Deus Filho-Sua Segunda Vinda",context.getString(R.string.cifra_413)),
            DataHino("414", "PAI DE AMOR", context.getString(R.string.Hino414_Estrofe1), context.getString(R.string.Hino414_Refrão), context.getString(R.string.Hino414_Estrofes),"Diversos",context.getString(R.string.cifra_414)),
            DataHino("415", "CHUVAS DE GRAÇA", context.getString(R.string.Hino415_Estrofe1), context.getString(R.string.Hino415_Refrão), context.getString(R.string.Hino415_Estrofes),"Diversos",context.getString(R.string.cifra_415)),
            DataHino("416", "TUDO EM CRISTO", context.getString(R.string.Hino416_Estrofe1), context.getString(R.string.Hino416_Refrão), context.getString(R.string.Hino416_Estrofes),"Trabalho para Deus",context.getString(R.string.cifra_416)),
            DataHino("417", "PRECE DE CASAMENTO", context.getString(R.string.Hino417_Estrofe1), context.getString(R.string.Hino417_Refrão), context.getString(R.string.Hino417_Estrofes),"Casamento",context.getString(R.string.cifra_417)),
            DataHino("418", "SEGURANÇA", context.getString(R.string.Hino418_Estrofe1), context.getString(R.string.Hino418_Refrão), context.getString(R.string.Hino418_Estrofes),"Proteção e Ajuda",context.getString(R.string.cifra_418)),
            DataHino("419", "ESTOU MARCHANDO", context.getString(R.string.Hino419_Estrofe1), context.getString(R.string.Hino419_Refrão), context.getString(R.string.Hino419_Estrofes),"Diversos",context.getString(R.string.cifra_419)),
            DataHino("420", "CLAMOR DE DEUS", context.getString(R.string.Hino420_Estrofe1), context.getString(R.string.Hino420_Refrão), context.getString(R.string.Hino420_Estrofes),"Deus Pai",context.getString(R.string.cifra_420)),
            DataHino("421", "EU CREIO ASSIM", context.getString(R.string.Hino421_Estrofe1), context.getString(R.string.Hino421_Refrão), context.getString(R.string.Hino421_Estrofes),"Confiança em Deus",context.getString(R.string.cifra_421)),
            DataHino("422", "NAS MÃOS DO OLEIRO", context.getString(R.string.Hino422_Estrofe1), context.getString(R.string.Hino422_Refrão), context.getString(R.string.Hino422_Estrofes),"Diversos",context.getString(R.string.cifra_422)),
            DataHino("423", "VALOR DE UMA ALMA", context.getString(R.string.Hino423_Estrofe1), context.getString(R.string.Hino423_Refrão), context.getString(R.string.Hino423_Estrofes),"Diversos",context.getString(R.string.cifra_423)),
            DataHino("424", "CRISTO CAMINHAVA", context.getString(R.string.Hino424_Estrofe1), context.getString(R.string.Hino424_Refrão), context.getString(R.string.Hino424_Estrofes),"Diversos",context.getString(R.string.cifra_424)),
            DataHino("425", "JESUS CRISTO TE ESTENDE A MÃO", context.getString(R.string.Hino425_Estrofe1), context.getString(R.string.Hino425_Refrão), context.getString(R.string.Hino425_Estrofes),"Diversos",context.getString(R.string.cifra_425)),
            DataHino("426", "VENHA AS ÁGUAS", context.getString(R.string.Hino426_Estrofe1), context.getString(R.string.Hino426_Refrão), context.getString(R.string.Hino426_Estrofes),"Diversos",context.getString(R.string.cifra_426)),
            DataHino("427", "OVELHA PERDIDA", context.getString(R.string.Hino427_Estrofe1), context.getString(R.string.Hino427_Refrão), context.getString(R.string.Hino427_Estrofes),"Diversos",context.getString(R.string.cifra_427)),
            DataHino("428","LIVRO BENDITO", context.getString(R.string.Hino428_Estrofe1),context.getString(R.string.Hino428_Refrão),context.getString(R.string.Hino427_Estrofes),"Diversos",context.getString(R.string.cifra_428))
            )
    }
}

class HinosAdapter(private val hinos: List<DataHino>,
                   private val onClick: (DataHino) -> Unit) :
    RecyclerView.Adapter<HinosAdapter.HinoViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HinoViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.hino_item, parent, false)
        return HinoViewHolder(view)
    }

    override fun onBindViewHolder(holder: HinoViewHolder, position: Int) {
        holder.bind(hinos[position], onClick)
    }

    override fun getItemCount(): Int = hinos.size

    class HinoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val hinoCodigo: TextView = itemView.findViewById(R.id.hino_codigo)
        private val hinoNome: TextView = itemView.findViewById(R.id.hino_nome)
        private val hinoTipo: TextView = itemView.findViewById(R.id.hino_tipo)

        fun bind(hino: DataHino, onClick: (DataHino) -> Unit) {
            hinoCodigo.text = hino.codigo
            hinoNome.text = hino.nome
            hinoTipo.text = hino.tipo
            itemView.setOnClickListener { onClick(hino) }
        }
    }
}